package xuganquan.app.topwisdom.FGames

import android.animation.*
import android.graphics.drawable.Drawable
import android.hardware.Sensor
import android.os.CountDownTimer
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.*
import java.io.ByteArrayInputStream



fun GameFragment.id_fun_cat() {
    mLayout.visibility = View.INVISIBLE

    val C_NowGameId="id_fun_cat"

    //准备资源
    for (i in 0..2) {
        val imageStream = ByteArrayInputStream(MyConfig.theNowRecord.data.dataBOLBs[i])
        val bitmap = Drawable.createFromStream(imageStream, i.toString())
        mImages.add(bitmap)
    }
    class TheGame {
        //left, top,  right , bottom  -1 mean no need
        val mViewMargins = arrayOf(
            //infobutton
            arrayOf(0, 0, 0, 0),
            ////
            arrayOf(140, 600, 0, 0),  //
            arrayOf(140, 600, 0, 0),  //
            arrayOf(600, 200, 0, 0),
        )

        //width height FIT_XY
        val mViewSizes = arrayOf(
            //infobutton
            arrayOf(mWidth, 150),
            ////////
            arrayOf(750, 500),
            arrayOf(750, 500),
            arrayOf(240, 240)
        )

        val C_InfoString = MyConfig.theNowRecord.data.infos[MyConst.C_Record_Index_inner].split("&")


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
                //bottomMargin=400 mViewMargins[0][3]

                text = C_InfoString[0]
                setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_UNIFORM)

                width = mViewSizes[0][0]
                height = mViewSizes[0][1]

            }
            mLayout.addView(this)
            visibility = View.VISIBLE
        }

        val catViewList: MutableList<XGQImageView> = mutableListOf()
        fun buildLayout() {
            for (i in 0..2) {
                val catView = XGQImageView(mLayout.context).apply {
                    visibility = View.INVISIBLE
                    id = mNewID++
                    layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                        startToStart = mID
                        topToTop = mID
                        //endToEnd = mID
                        //bottomToBottom = mID

                        leftMargin = mViewMargins[i + 1][0]
                        topMargin = mViewMargins[i + 1][1]
                        //rightMargin =mViewMargins[1][2]
                        // bottomMargin=mViewMargins[1][3]

                        scaleType = ImageView.ScaleType.FIT_XY
                        width = mViewSizes[i + 1][0]
                        height = mViewSizes[i + 1][1]

                        enableMove=false
                        enableScale=false
                    }
                    setImageDrawable(mImages[i])
                    mLayout.addView(this)
                    //visibility = View.VISIBLE
                }
                catViewList.add(catView)
            }
            catViewList[0].isClickable = true  //catViewList[0].setOnClickListener(null)

            catViewList[0].visibility = View.VISIBLE
            catViewList[1].visibility = View.INVISIBLE
            catViewList[2].visibility = View.INVISIBLE

            catViewList[0].setOnTouchListener{
                    v, event ->
                v.performClick()
                //Log.println(Log.INFO,"aaa",event.action.toString())
                if ((event.action and MotionEvent.ACTION_MASK) == MotionEvent.ACTION_MOVE) {
                    HoverCount++
                    if (HoverCount > 150) {
                        infoButton.text = C_InfoString[1]
                        catViewList[0].isEnabled = false
                        catViewList[1].visibility = View.VISIBLE
                        catViewList[2].visibility = View.VISIBLE
                        animate1()
                        animate2()
                    }
                }
                true
            }

        }

        val sensor = SensorManagerHelper(MyApplication.appContext, Sensor.TYPE_ACCELEROMETER)
        fun waitRotateVector() {
            sensor.start()
            if (sensor.isNotlimited) {
                sensor.setOnListener {
                    sensor.stop()
                    myTimer.cancel()
                    if (MyConfig.currentGameId == C_NowGameId)
                            NotifyResult(true)
                }
            } else{
                    NotifyResult(true)
            }


        }

        fun animate2() {
            var rotation3 = ObjectAnimator.ofFloat(catViewList[2], "rotation", 0f, -45f)
            rotation3.setDuration(500L)
            rotation3.repeatCount = ValueAnimator.INFINITE
            rotation3.repeatMode = ValueAnimator.REVERSE
            rotation3.setStartDelay(2000);
            rotation3.start()
            waitRotateVector()
        }

        fun animate1() {
            var alpha1 = ObjectAnimator.ofFloat(catViewList[0], "alpha", 1f, 0.1f)
            var scaleX1 = ObjectAnimator.ofFloat(catViewList[0], "scaleX", 1f, 0.1f)
            var scaleY1 = ObjectAnimator.ofFloat(catViewList[0], "scaleY", 1f, 0.1f)

            var alpha2 = ObjectAnimator.ofFloat(catViewList[1], "alpha", 0.1f, 1f)
            var scaleX2 = ObjectAnimator.ofFloat(catViewList[1], "scaleX", 0.1f, 1f)
            var scaleY2 = ObjectAnimator.ofFloat(catViewList[1], "scaleY", 0.1f, 1f)


            val set = AnimatorSet()
            set.playTogether(alpha1, scaleX1, scaleY1, alpha2, scaleX2, scaleY2)
            set.setDuration(3000L)
            set.start()

        }


        var HoverCount = 0


        //防止振动传感器无法获得信息
        val myTimer=object : CountDownTimer(180000, 1000) {
            //1000ms运行一次onTick里面的方法
            override fun onFinish() {
                if (C_NowGameId!=MyConfig.currentGameId) {
                    cancel()
                    return
                }
                NotifyResult(true)
            }

            override fun onTick(millisUntilFinished: Long) {
                if (C_NowGameId!=MyConfig.currentGameId) {
                    cancel()
                    return
                }
            }

        }
    }
////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    theGame.buildLayout()
    theGame.myTimer.start()
    mLayout.visibility=View.VISIBLE

}

