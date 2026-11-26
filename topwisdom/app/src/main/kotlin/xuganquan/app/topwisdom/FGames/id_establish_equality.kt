package xuganquan.app.topwisdom.FGames

import android.graphics.drawable.Drawable
import android.hardware.Sensor
import android.view.View
import android.widget.ImageView

import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.*
import java.io.ByteArrayInputStream


fun GameFragment.id_establish_equality() {
    mLayout.visibility = View.INVISIBLE

    val C_NowGameId="id_establish_equality"

    //准备资源
    for (i in 0..4) {
        val imageStream = ByteArrayInputStream(MyConfig.theNowRecord.data.dataBOLBs[i])
        val bitmap = Drawable.createFromStream(imageStream, i.toString())
        mImages.add(bitmap)
    }

    //left, top,  right , bottom  -1 mean no need
    val mViewMargins = arrayOf(
        arrayOf(50, 50, 0, 0),
        arrayOf(20,600,0,0),
        arrayOf(400,600,0,0),
        arrayOf(20,900,0,0),
        arrayOf(400,900,0,0)
    )
    //width height FIT_XY
    val mViewSizes = arrayOf(
        arrayOf(950, 450),
        arrayOf(180, 180)
    )


    class TheGame {
        ///
        fun buildLayout() {
            val equalityView = ImageView(mLayout.context).apply {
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

                    scaleType = ImageView.ScaleType.FIT_XY
                    width = mViewSizes[0][0]
                    height = mViewSizes[0][1]

                }
                setImageDrawable(mImages[0])
                mLayout.addView(this)
                visibility = View.VISIBLE
            }

            for (i in 1..4){
                val elementView = XGQImageView(mLayout.context).apply {
                    visibility = View.INVISIBLE
                    id = mNewID++
                    layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                        startToStart = mID
                        topToTop = mID
                        //endToEnd = mID
                        //bottomToBottom = mID

                        leftMargin = mViewMargins[i][0]
                        topMargin = mViewMargins[i][1]
                        //rightMargin =mViewMargins[1][2]
                        // bottomMargin=mViewMargins[1][3]

                       // scaleType = ImageView.ScaleType.FIT_XY
                        width = mViewSizes[1][0]
                        height = mViewSizes[1][1]

                    }
                    setImageDrawable(mImages[i])
                    enableMove=true
                    enableScale=false
                    mLayout.addView(this)
                    visibility = View.VISIBLE
                    setOnClickListener(null)
                }
            }
        }

        val sensor = SensorManagerHelper(MyApplication.appContext, Sensor.TYPE_GRAVITY)
        fun listenScreenRotate(){
            sensor.start()
            if (sensor.isNotlimited) {
                sensor.setOnListener() {
                    sensor.stop()
                    if (C_NowGameId==MyConfig.currentGameId) {
                        NotifyResult(true)
                    }
                }
            } else
                NotifyResult(true)
        }

    }

////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    theGame.buildLayout()
    theGame.listenScreenRotate()

    mLayout.visibility=View.VISIBLE


}

