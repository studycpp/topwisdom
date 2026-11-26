package xuganquan.app.topwisdom.FGames

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.graphics.drawable.Drawable
import android.os.CountDownTimer
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.*
import java.io.ByteArrayInputStream

fun GameFragment.id_menu(){
    mLayout.visibility=View.INVISIBLE

    val C_NowGameId="id_menu"

    //准备资源
    for (i in 0..4){
        val  imageStream = ByteArrayInputStream(MyConfig.theNowRecord.data.dataBOLBs[i])
        val  bitmap= Drawable.createFromStream(imageStream,i.toString())
        mImages.add(bitmap)
    }

    class TheGame {
        //left, top,  right , bottom  -1 mean no need
        val mViewMargins = arrayOf(
            //infobutton
            arrayOf(0, 0, 0, 0),
            ///cook
            arrayOf(mWidth / 4, 950, 0, 0),//pot
            arrayOf(550, 260, 0, 0),  //水
            arrayOf(320, 550, 0, 0),  //黄瓜
            arrayOf(350, 700, 0, 0),  //胡萝卜
            arrayOf(150, 350, 0, 0),  //西红柿
        )

        //width height FIT_XY
        val mViewSizes = arrayOf(
            //infobutton
            arrayOf(mWidth, 220),
            //////cook
            arrayOf(500, 300),   //pot 0
            arrayOf(350, 400),   //水  1
            arrayOf(600, 150),   //黄瓜 2
            arrayOf(250, 200),   //胡萝卜 3
            arrayOf(200, 230),   //西红柿 4
        )

        val C_result_right = intArrayOf(1, 2, 3, 4)
        val C_result_add = intArrayOf(1, 2, 3, 4)
        var result_now: MutableList<Int> = mutableListOf()

        fun compareResult(): Boolean {
            var ret = true
            if (C_result_right.size == result_now.size) {
                for (i in 0 until C_result_right.size) {
                    if (C_result_right[i] != result_now[i]) {
                        ret = false
                        break
                    }
                }
            } else
                ret = false

            return ret
        }


        //提示按钮
        val C_InfoString =MyConfig.theNowRecord.data.infos[MyConst.C_Record_Index_inner]  //"水  黄瓜  胡萝卜 西红柿"
        val infoButton = Button(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                startToStart = mID
                topToTop = mID
                endToEnd = mID
                //bottomToBottom = mID

                leftMargin = mViewMargins[0][0]
                topMargin = mViewMargins[0][1]
                rightMargin = mViewMargins[0][2]
                //bottomMargin=mViewMargins[0][3]

                text = C_InfoString
                setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_UNIFORM)
                textAlignment = View.TEXT_ALIGNMENT_CENTER
                width = mViewSizes[0][0]
                height = mViewSizes[0][1]
            }
            mLayout.addView(this)
            visibility = View.VISIBLE
        }

        ///锅
        val potView = XGQImageView(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                startToStart = mID
                topToTop = mID
                //endToEnd = mID
                //bottomToBottom = mID

                leftMargin = mViewMargins[1][0]
                topMargin = mViewMargins[1][1]
                //rightMargin =mViewMargins[1][2]
                // bottomMargin=mViewMargins[1][3]

                scaleType = ImageView.ScaleType.FIT_XY
                width = mViewSizes[1][0]
                height = mViewSizes[1][1]

            }
            setImageDrawable(mImages[0])
            mLayout.addView(this)
            enableMove = true
            enableScale = false
            visibility = View.VISIBLE
            setOnClickListener(null)  //设置事件才可以移动
        }

        fun animate1(view: View) {
            val scalex = ObjectAnimator.ofFloat(view, "scaleX", 1f, 0.2f)
            val scaley = ObjectAnimator.ofFloat(view, "scaleY", 1f, 0.2f)
            val set = AnimatorSet()
            set.setDuration(1000L)
            set.playTogether(scalex, scaley)
            set.addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    if (C_NowGameId!=MyConfig.currentGameId) {
                        return
                    }
                    view.visibility = View.INVISIBLE
                    if (C_result_right.size <= result_now.size) {
                        myTimer.cancel()
                        if (compareResult()){
                            NotifyResult(true)
                        }
                        else{
                            NotifyResult(false)
                        }
                    }
                }
            })
            set.start()
        }

        val viewList: MutableList<XGQImageView> = mutableListOf()
        fun buildLayout() {
            result_now.clear()
            viewList.clear()
            for (i in 0..3) {
                val viewN = XGQImageView(mLayout.context).apply {
                    visibility = View.INVISIBLE
                    id = mNewID++
                    layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                        startToStart = mID
                        topToTop = mID
                        //endToEnd = mID
                        //bottomToBottom = mID

                        leftMargin = mViewMargins[i + 2][0]
                        topMargin = mViewMargins[i + 2][1]
                        // rightMargin =0
                        //bottomMargin=400

                        scaleType = ImageView.ScaleType.FIT_XY
                        width = mViewSizes[i + 2][0]
                        height = mViewSizes[i + 2][1]
                    }
                    setImageDrawable(mImages[i + 1])
                    mLayout.addView(this)
                    enableMove = true
                    enableScale = false
                    visibility = View.VISIBLE
                }

                viewList.add(viewN)


                viewN.setOnClickListener { v ->
                    if ((v.left in potView.left - 100..potView.left + potView.width + 100) &&
                        (v.top in potView.top - 100..potView.top + potView.height + 100)
                    ) {
                        v.isEnabled = false
                        result_now.add(C_result_add[i])
                        animate1(v)

                    }
                }


            }

        }

        val myTimer=object : CountDownTimer(10000, 1000) {
            //1000ms运行一次onTick里面的方法
            override fun onFinish() {
                this.cancel()
                infoButton.visibility = View.INVISIBLE

            }

            override fun onTick(millisUntilFinished: Long) {
                if(MyConfig.currentGameId!="id_menu"){
                    cancel()
                    return
                }
                val str=C_InfoString+"\n"+(millisUntilFinished / 1000).toString()
                infoButton.text = str
            }

        }
    }
////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    theGame.buildLayout()
    theGame.myTimer.start()
    mLayout.visibility=View.VISIBLE

}

