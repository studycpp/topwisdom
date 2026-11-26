package xuganquan.app.topwisdom.FGames

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.view.View
import android.widget.Button
import android.widget.ImageView.ScaleType
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.*
import java.io.ByteArrayInputStream

fun GameFragment.id_china_tea(){
    mLayout.visibility=View.INVISIBLE

    val C_NowGameId="id_china_tea"

    //准备资源
    for (i in 0..5){
        val  imageStream = ByteArrayInputStream(MyConfig.theNowRecord.data.dataBOLBs[i])
        val  bitmap= Drawable.createFromStream(imageStream,i.toString())
        mImages.add(bitmap)
    }

    class TheGame {
        //left, top,  right , bottom  -1 mean no need
        val mViewMargins = arrayOf(
            //button
            arrayOf(50, 0, 0, 0),
            arrayOf(500, 0, 0, 0),
            arrayOf(50, 380, 0, 0),
            arrayOf(500,  380, 0, 0),
            arrayOf(50, 760, 0, 0),
            arrayOf(500, 760, 0, 0),


            ///tea
            arrayOf(600, 1200, 0, 0),
            arrayOf(500, 1210, 0, 0),
            arrayOf(300, 1230, 0, 0),
            arrayOf(40, 1220, 0, 0),
            arrayOf(100, 1220, 0, 0),
            arrayOf(200, 1210, 0, 0)



        )

        //width height FIT_XY
        val mViewSizes = arrayOf(
            arrayOf(350, 350)
        )

        fun compareResult(): Boolean {
            var ret = true
            for (i in 0 .. 5){
                if(i!=buttonStatus[i]){
                    ret=false
                    break
                }
            }
            return ret
        }


        //提示按钮
        val C_InfoString=MyConfig.theNowRecord.data.infos[MyConst.C_Record_Index_inner].split("&")
        val buttonList:MutableList<Button> = mutableListOf()
        val buttonStatus:MutableList<Int> = mutableListOf()
        fun buildButton(){
            for (i in 0..5){
                val infoButton = Button(mLayout.context).apply {
                    visibility = View.INVISIBLE
                    id = mNewID++
                    layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                        startToStart = mID
                        topToTop = mID
                        //endToEnd = mID
                        //bottomToBottom = mID

                        leftMargin = mViewMargins[i][0]
                        topMargin = mViewMargins[i][1]
                        //rightMargin = mViewMargins[0][2]
                        //bottomMargin=mViewMargins[0][3]

                        setBackgroundResource(R.color.white)
                        setTextColor(Color.BLUE)
                        text = C_InfoString[i]
                        setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_UNIFORM)
                        textAlignment = View.TEXT_ALIGNMENT_CENTER
                        width = mViewSizes[0][0]
                        height = mViewSizes[0][1]
                        z=0f
                    }
                    mLayout.addView(this)
                    visibility = View.VISIBLE

                    setOnClickListener {
                        disableAllMove()
                        if(-1!=buttonStatus[i]){
                            setBackgroundResource(R.color.white)
                            val org=buttonStatus[i]
                            teaList[org].left=mViewMargins[org][0]
                            teaList[org].top=mViewMargins[org][1]
                            teaList[org].scaleX=1f
                            teaList[org].scaleY=1f
                            teaList[org].visibility = View.VISIBLE
                            teaList[org].enableMove=true
                            buttonStatus[i]=-1
                        }
                        enableNecessaryMove()
                    }
                }
                buttonList.add(infoButton)
                buttonStatus.add(-1)
            }

        }
        fun disableAllMove(){
            for(v in buttonList)
                v.isEnabled=false
            for(v in teaList)
                v.isEnabled=false
        }
        fun enableNecessaryMove(){
            for(i in 0 until buttonStatus.size)
                if (-1==buttonStatus[i])
                    buttonList[i].isEnabled=false
                else
                    buttonList[i].isEnabled=true

            for(v in teaList)
                v.isEnabled=true
        }

        ///tea
        val teaList:MutableList<XGQImageView> = mutableListOf()
        fun buildTeaView(){
            for (i in 0..5){
                val teaView = XGQImageView(mLayout.context).apply {
                    visibility = View.INVISIBLE
                    id = mNewID++
                    layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                        startToStart = mID
                        topToTop = mID
                        //endToEnd = mID
                        //bottomToBottom = mID

                        leftMargin = mViewMargins[i+6][0]
                        topMargin = mViewMargins[i+6][1]
                        //rightMargin = mViewMargins[0][2]
                        //bottomMargin=mViewMargins[0][3]

                        scaleType=ScaleType.FIT_XY
                        width = mViewSizes[0][0]
                        height = mViewSizes[0][1]
                        z=50f


                    }
                    setImageDrawable(mImages[i])
                    enableMove = true
                    enableScale = true
                    mLayout.addView(this)
                    visibility = View.VISIBLE

                    setOnClickListener {
                        var j=0
                        for(bv in buttonList){
                            if ( (it.left in bv.left-10..bv.right+10)&&
                                (it.top in bv.top-10..bv.bottom+10)  ) {
                                animate1(i,j)
                                break
                            }
                            j++
                        }

                    }

                }
                teaList.add(teaView)
            }

        }



        fun animate1(src:Int,Des:Int) {
            disableAllMove()
            val tx = ObjectAnimator.ofInt(teaList[src], "left", teaList[src].left, buttonList[Des].left)
            val ty = ObjectAnimator.ofInt(teaList[src], "top", teaList[src].top, buttonList[Des].top)
            val set = AnimatorSet()
            set.setDuration(500L)
            set.playTogether(tx, ty)
            set.addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    if (MyConfig.currentGameId != C_NowGameId)
                        return
                    teaList[src].visibility = View.INVISIBLE
                    buttonList[Des].background=mImages[src]
                    //把原来图片显示出来
                    if(-1!=buttonStatus[Des]){
                        val org=buttonStatus[Des]
                        teaList[org].left=mViewMargins[org][0]
                        teaList[org].top=mViewMargins[org][1]
                        teaList[org].scaleX=1f
                        teaList[org].scaleY=1f
                        teaList[org].visibility = View.VISIBLE
                    }
                    buttonStatus[Des]=src
                    if(compareResult()) {
                            NotifyResult(true)
                    }
                    enableNecessaryMove()
                }
            })
            set.start()
        }



    }
////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    theGame.buildButton()
    theGame.buildTeaView()
    mLayout.visibility=View.VISIBLE

}

