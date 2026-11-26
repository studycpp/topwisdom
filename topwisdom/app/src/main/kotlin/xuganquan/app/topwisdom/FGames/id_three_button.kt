package xuganquan.app.topwisdom.FGames

import android.graphics.drawable.Drawable
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.*
import java.io.ByteArrayInputStream


fun GameFragment.id_three_button(){
    mLayout.visibility=View.INVISIBLE

    val C_NowGameId="id_three_button"

    //准备资源
    for (i in 0..2){
        val  imageStream = ByteArrayInputStream(MyConfig.theNowRecord.data.dataBOLBs[i])
        val  bitmap= Drawable.createFromStream(imageStream,i.toString())
        mImages.add(bitmap)
    }

    val C_result_number=intArrayOf(10,18,9)

    class TheGame {
        //left, top,  right , bottom  -1 mean no need
        val mViewMargins=arrayOf(

            //红色
            arrayOf(150,100,0,0),
            arrayOf(400,10,0,0),

            //blue
            arrayOf(150,450,0,0),
            arrayOf(400,360,0,0),

            //yellow
            arrayOf(150,800,0,0),
            arrayOf(400,700,0,0),

            //确认
            arrayOf(100,1100,0,0)
        )
        //width height FIT_XY
        val mViewSizes=arrayOf(
            arrayOf(100,100),
            arrayOf(300,300),
            arrayOf(500,200)
        )
        var clickNumber= intArrayOf(0,0,0)
        var badNumber= intArrayOf(0,0,0)

        fun compareResult():Boolean{
            var ret=true
            for (i in 0 until C_result_number.size){
                if(C_result_number[i]!=clickNumber[i]){
                    ret=false
                    break
                }

            }
            return ret
        }

        fun buildLayout(){
            for(i in 0..2){
                val j=i shl 1
                val numberView = TextView(mLayout.context).apply {
                    visibility = View.INVISIBLE
                    id = mNewID++
                    layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                        startToStart = mID
                        topToTop = mID
                        //endToEnd = mID
                        //bottomToBottom = mID

                        leftMargin = mViewMargins[j][0]
                        topMargin = mViewMargins[j][1]
                        //rightMargin = mViewMargins[0][2]
                        //bottomMargin=mViewMargins[0][3]

                        setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_UNIFORM)
                        text="0"
                        width = mViewSizes[0][0]
                        height = mViewSizes[0][1]

                    }
                    mLayout.addView(this)
                    visibility = View.VISIBLE
                    setOnClickListener{
                        clickNumber[i]=0
                        badNumber[i]=0
                        text="0"
                    }
                }

                val buttonView = ImageButton(mLayout.context).apply {
                    visibility = View.INVISIBLE
                    id = mNewID++
                    layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                        startToStart = mID
                        topToTop = mID
                        //endToEnd = mID
                        //bottomToBottom = mID

                        leftMargin = mViewMargins[j+1][0]
                        topMargin = mViewMargins[j+1][1]
                        //rightMargin = mViewMargins[0][2]
                        //bottomMargin=mViewMargins[0][3]

                        scaleType = ImageView.ScaleType.FIT_XY
                        width = mViewSizes[1][0]
                        height = mViewSizes[1][1]


                    }
                    setImageDrawable(mImages[i])
                    mLayout.addView(this)
                    visibility = View.VISIBLE

                    setOnClickListener {
                        clickNumber[i]++
                        badNumber[i]++
                        if (1!=i) {
                            numberView.text = clickNumber[i].toString()
                        }else{
                            if(clickNumber[i]==9){
                                badNumber[i]+=2
                            }
                            if(clickNumber[i]==18){
                                badNumber[i]-=1
                            }
                            numberView.text = badNumber[i].toString()
                        }
                    }
                }
            }

            val confirmButton = Button(mLayout.context).apply {
                visibility = View.INVISIBLE
                id = mNewID++
                layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                    startToStart = mID
                    topToTop = mID
                    //endToEnd = mID
                    //bottomToBottom = mID

                    leftMargin = mViewMargins[6][0]
                    topMargin = mViewMargins[6][1]
                    //rightMargin = mViewMargins[0][2]
                    //bottomMargin=mViewMargins[0][3]

                    setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_UNIFORM)
                    text=MyConfig.theNowRecord.data.infos[MyConst.C_Record_Index_inner]

                    width = mViewSizes[2][0]
                    height = mViewSizes[2][1]

                    setBackgroundResource(R.drawable.style_button)


                }
                mLayout.addView(this)
                visibility = View.VISIBLE

                setOnClickListener {
                        NotifyResult(compareResult())
                }
            }
        }



    }

////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    theGame.buildLayout()
    mLayout.visibility=View.VISIBLE
}

