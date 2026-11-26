package xuganquan.app.topwisdom.FGames

import android.animation.*
import android.graphics.drawable.Drawable
import android.os.CountDownTimer
import android.view.View
import android.view.animation.LinearInterpolator
import android.widget.Button
import android.widget.ImageView

import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.animation.addListener
import xuganquan.app.topwisdom.GameFragment
import xuganquan.app.topwisdom.MyConfig
import java.io.ByteArrayInputStream



fun GameFragment.id_catch_fish(){
    mLayout.visibility=View.INVISIBLE

    val C_NowGameId="id_catch_fish"
    //准备资源
    for (i in 0..1){
        val  imageStream = ByteArrayInputStream(MyConfig.theNowRecord.data.dataBOLBs[i])
        val  bitmap= Drawable.createFromStream(imageStream,i.toString())
        mImages.add(bitmap)
    }
    class TheGame {
        //left, top,  right , bottom  -1 mean no need
        val mViewMargins = arrayOf(
            ///
            arrayOf(0, 0, 0, 0),  //
            arrayOf(50, 50, 50, 50)
        )

        //width height FIT_XY
        val mViewSizes = arrayOf(
            arrayOf(mWidth, mHeight),
            arrayOf(200, 200)
        )


        var result_click = 0


        val backView = ImageView(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                startToStart = mID
                topToTop = mID
                endToEnd = mID
                bottomToBottom = mID

                leftMargin = mViewMargins[0][0]
                topMargin = mViewMargins[0][1]
                rightMargin = mViewMargins[0][2]
                bottomMargin = mViewMargins[0][3]

                scaleType = ImageView.ScaleType.FIT_XY
                // width = mViewSizes[0][0]
                //height = mViewSizes[0][1]

            }
            setImageDrawable(mImages[0])
            mLayout.addView(this)
            visibility = View.VISIBLE
        }

        var tempX = 10f
        var tempY = 10f
        val fishView = Button(mLayout.context).apply {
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
                //bottomMargin=mViewMargins[1][3]

                //scaleType= ImageView.ScaleType.FIT_XY
                width = mViewSizes[1][0]
                height = mViewSizes[1][1]

            }
            background = mImages[1]
            mLayout.addView(this)
            visibility = View.VISIBLE

            setOnClickListener {
                result_click++
                text = result_click.toString()
                /*
                if (result_click >= 7){
                    myTimer.cancel()
                    if (MyConfig.currentGameId == C_NowGameId)
                        NotifyResult(true)
                }
                */
            }

        }

        fun animate1() {

            var scaleX1 = ObjectAnimator.ofFloat(backView, "scaleX", 1.0f, 1.2f)
            scaleX1.repeatCount = ValueAnimator.INFINITE
            scaleX1.repeatMode = ValueAnimator.REVERSE
            scaleX1.setDuration(10000)
            var scaleY1 = ObjectAnimator.ofFloat(backView, "scaleY", 1.0f, 1.1f)
            scaleY1.repeatCount = ValueAnimator.INFINITE
            scaleY1.repeatMode = ValueAnimator.REVERSE
            scaleY1.setDuration(10000)
            val set = AnimatorSet()
            set.playTogether(scaleX1, scaleY1)
            set.start()

        }

        fun animate2() {
            var trans1 = ObjectAnimator.ofFloat(fishView, "x", fishView.x, tempX)
            var trans2 = ObjectAnimator.ofFloat(fishView, "y", fishView.y, tempY)

            val set = AnimatorSet()
            set.playTogether(trans1, trans2)
            set.interpolator = LinearInterpolator()
            set.setDuration(800L)
            set.start()

            set.addListener(
                onEnd = {
                    if (C_NowGameId!=MyConfig.currentGameId) {
                        myTimer.cancel()
                    }else {
                        if (result_click >= 7){
                            myTimer.cancel()
                            NotifyResult(true)
                        }
                    }
                }
            )

        }


        val myTimer=object : CountDownTimer(60 * 1000, 1000) {
            //1000ms运行一次onTick里面的方法
            override fun onFinish() {
                cancel()
                if (C_NowGameId!=MyConfig.currentGameId) {
                    return
                }
                if (result_click < 7)
                    NotifyResult(false)
            }

            override fun onTick(millisUntilFinished: Long) {
                if (MyConfig.currentGameId != C_NowGameId){  ///!=
                    cancel()
                    return
                }
                tempX = (200..mWidth - 200).random().toFloat()
                tempY = (200..mHeight - 200).random().toFloat()
                animate2()
            }

        }

    }
////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    theGame.myTimer.start()
    theGame.animate1()
    mLayout.visibility=View.VISIBLE



}

