package xuganquan.app.topwisdom.FGames

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.GameFragment
import xuganquan.app.topwisdom.MyConfig
import xuganquan.app.topwisdom.MyConst
import java.io.ByteArrayInputStream


fun GameFragment.id_click_coins(){
    mLayout.visibility=View.INVISIBLE

    val C_NowGameId="id_click_coins"

    //准备资源
    for (i in 0..0){
        val  imageStream = ByteArrayInputStream(MyConfig.theNowRecord.data.dataBOLBs[i])
        val  bitmap= Drawable.createFromStream(imageStream,i.toString())
        mImages.add(bitmap)
    }

    class TheGame {
        //left, top,  right , bottom  -1 mean no need
        val mViewMargins = arrayOf(
            //infobutton
            arrayOf(0, 0, 0, 0),
            ///coins
            arrayOf(90, 250, 0, 0),
            arrayOf(400, 450, 0, 0),
            arrayOf(622, 300, 0, 0),
            arrayOf(200, 550, 0, 0),
            arrayOf(100, 850, 0, 0),
            arrayOf(660, 700, 0, 0)
        )

        //width height FIT_XY
        val mViewSizes = arrayOf(
            //infobutton
            arrayOf(mWidth, 220),
            //////coins
            arrayOf(280, 280),
            arrayOf(260, 260),
            arrayOf(160, 160),
            arrayOf(260, 260),
            arrayOf(200, 200),
            arrayOf(220, 220)
        )

        val C_result_right = intArrayOf(100, 50, 1, 20, 5, 10)
        var result_now: MutableList<Int> = mutableListOf()

        fun compareResult(): Boolean {
            var ret = true
            if (C_result_right.size == result_now.size) {
                for (i in 0 until C_result_right.size) {
                    if (C_result_right[i] != result_now[i])
                        ret = false
                }
            } else
                ret = false
            return ret
        }

        //提示按钮
        var buttonState: Int = 0
        val C_InfoString = MyConfig.theNowRecord.data.infos[MyConst.C_Record_Index_inner]//" 100, 50, 1, 20, 5, 10 "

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

                text = C_InfoString
                setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_UNIFORM)

                width = mViewSizes[0][0]
                height = mViewSizes[0][1]

            }
            mLayout.addView(this)
            visibility = View.VISIBLE

            setOnClickListener{
                if (0 == buttonState) {
                    buttonState = 1
                    text = "?"
                } else {
                    buttonState = 0
                    text = C_InfoString
                    for (view in btnList)
                        mLayout.removeView(view)
                    buildLayout()
                }
            }
        }


        ////////////////////////////////////////////////////////////////////
        fun animate1(view: View) {
            view.apply {
                animate()
                    .rotation(360F)
                    .scaleX(0f)
                    .scaleY(0f)
                    .setDuration(500L)
                    .setListener(object : AnimatorListenerAdapter() {
                        override fun onAnimationEnd(animation: Animator) {
                            if (C_NowGameId!=MyConfig.currentGameId) {
                                return
                            }
                            visibility = View.INVISIBLE
                            if (compareResult()) {
                                    NotifyResult(true)
                            }

                        }
                    })

            }
        }

        //金币
        val btnList: MutableList<Button> = mutableListOf()

        fun buildLayout() {

            result_now.clear()
            btnList.clear()
            for (i in 0..5) {
                val btn = Button(mLayout.context).apply {
                    visibility = View.INVISIBLE
                    id = mNewID++
                    layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                        startToStart = mID
                        topToTop = mID
                        //endToEnd = mID
                        //bottomToBottom = mID

                        leftMargin = mViewMargins[i + 1][0]
                        topMargin = mViewMargins[i + 1][1]
                        // rightMargin =0
                        //bottomMargin=400
                        setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_UNIFORM)

                        width = mViewSizes[i + 1][0]
                        height = mViewSizes[i + 1][1]

                    }
                    setTextColor(Color.YELLOW)
                    text = C_result_right[i].toString()
                    background = mImages[0]
                    mLayout.addView(this)
                    visibility = View.VISIBLE

                    setOnClickListener {
                        buttonState = 1
                        infoButton.text = "?"
                        result_now.add(C_result_right[i])
                        animate1(this)

                    }
                }
                btnList.add(btn)
            }
        }
    }

////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    theGame.buildLayout()
    mLayout.visibility=View.VISIBLE


}

