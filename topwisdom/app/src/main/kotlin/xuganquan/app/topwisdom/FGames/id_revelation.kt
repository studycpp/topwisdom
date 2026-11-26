package xuganquan.app.topwisdom.FGames

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.*
import java.io.BufferedReader
import java.io.InputStream
import java.io.InputStreamReader
import java.lang.Thread.sleep
import java.net.HttpURLConnection
import java.net.URL


fun GameFragment.id_revelation() {
    mLayout.visibility = View.INVISIBLE

    val C_NowGameId="id_revelation"
    val baseUri="""https://gitee.com/studycpp/topwisdom/raw/master/id_revelation.txt"""
    var videoUri="""https://www.bilibili.com/video/BV1y54y1F7FN/?share_source=copy_web&vd_source=388b70451dc0998ac8f1b0059b951b8d"""
    var isReady=false

    var tryNewCount=0

    //准备资源
    val C_infos=MyConfig.theNowRecord.data.infos[MyConst.C_Record_Index_inner].split("&")

    class TheGame {
        //left, top,  right , bottom  -1 mean no need
        val mViewMargins = arrayOf(
            arrayOf(200, 200, 0, 0),
        )
        //width height FIT_XY
        val mViewSizes = arrayOf(
            arrayOf(700, 500),
        )
        val view1 = Button(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                startToStart = mID
                topToTop = mID
                //endToEnd = mID
                //bottomToBottom = mID

                leftMargin = mViewMargins[0][0]
                topMargin = mViewMargins[0][1]
                //rightMargin =mViewMargins[1][2]
                // bottomMargin=mViewMargins[1][3]

                setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_UNIFORM)
                setBackgroundResource(R.drawable.style_button2)
                setTextColor(Color.WHITE)
                text=C_infos[1]

                width = mViewSizes[0][0]
                height = mViewSizes[0][1]

            }
            mLayout.addView(this)
            visibility = View.VISIBLE

            isEnabled=false

            setOnClickListener {
                if(isReady){
                    NotifyResult(true)
                    Thread{
                        val bundle= Bundle()
                        bundle.putString(C_NowGameId,videoUri)
                        val intent=Intent(activity, LastActivity::class.java)
                        intent.putExtra(C_NowGameId,bundle)
                        startActivity(intent)
                    }.start()

                }


            }

        }


        fun loadMyUrl():String{
            var ret="null"
            try {
                val url= URL(baseUri)
                val urlConn: HttpURLConnection = url.openConnection() as HttpURLConnection
                urlConn.connectTimeout = 5 * 1000
                urlConn.setRequestProperty("Charset", "UTF-8")
                urlConn.setRequestMethod("GET")
                if(urlConn.responseCode==HttpURLConnection.HTTP_OK){
                    val nis: InputStream = urlConn.getInputStream()
                    //将字节流转换为字符流
                    val isr = InputStreamReader(nis,Charsets.UTF_8)
                    val br = BufferedReader(isr)
                    ret= br.readLine()
                    //关流
                    br.close()
                }

                urlConn.disconnect()
            }catch (_:Exception){
            }
            return  ret
        }



        fun setUi(index:Int){
            view1.text=C_infos[index]
            when (index){
                2->{
                    view1.setTextColor(Color.WHITE)
                    view1.isEnabled=true
                }
                else->{
                    view1.setTextColor(Color.BLACK)
                    view1.isEnabled=false
                }

            }
        }

        val aThread=Thread{
            while(C_NowGameId==MyConfig.currentGameId){
                if(isReady==false) {
                    if (1 == NetUtil.whichNetwork(MyApplication.appContext)) {
                        if (tryNewCount < 3) {
                                val vuri = loadMyUrl()  //有等待时间
                                if(C_NowGameId==MyConfig.currentGameId){
                                        if (vuri.length > 10) {
                                            isReady = true
                                            videoUri = vuri
                                            view1.post({ setUi(2) })
                                        } else {
                                            tryNewCount++
                                            view1.post({ setUi(1) })
                                            sleep(5000L)
                                        }
                                }
                        }else {
                            isReady = true
                            view1.post({ setUi(2) })
                        }

                    } else {
                        view1.post({ setUi(0) })
                        sleep(2000L)
                    }
                }//isread
            }//while end

        }.start()



}



////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    mLayout.visibility=View.VISIBLE


}

