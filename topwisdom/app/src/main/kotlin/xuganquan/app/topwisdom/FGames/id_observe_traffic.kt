package xuganquan.app.topwisdom.FGames

import android.graphics.drawable.Drawable
import android.view.View
import android.widget.ImageView

import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.*
import java.io.ByteArrayInputStream


fun GameFragment.id_observe_traffic() {
    mLayout.visibility = View.INVISIBLE

    val C_NowGameId="id_observe_traffic"

    //准备资源
    for (i in 0..3) {
        val imageStream = ByteArrayInputStream(MyConfig.theNowRecord.data.dataBOLBs[i])
        val bitmap = Drawable.createFromStream(imageStream, i.toString())
        mImages.add(bitmap)
    }

    //left, top,  right , bottom  -1 mean no need
    val mViewMargins = arrayOf(
        arrayOf(10, 0, 0, 0),
        arrayOf(mWidth/2+10, 0, 0, 0),
        arrayOf(10, 320, 0, 0),
        arrayOf(mWidth/2+10, 320, 0, 0),
        arrayOf(120, 700, 0, 0)
    )
    //width height FIT_XY
    val mViewSizes = arrayOf(
        arrayOf(mWidth/2-20, 300),
        arrayOf(600, 400)
    )


    class TheGame {
        ///
        fun buildLayout() {
            for (i in 0..3){
                val trafficView = ImageView(mLayout.context).apply {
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

                        scaleType = ImageView.ScaleType.FIT_XY
                        width = mViewSizes[0][0]
                        height = mViewSizes[0][1]

                    }
                    setImageDrawable(mImages[i])
                    mLayout.addView(this)
                    visibility = View.VISIBLE
                }
            }
        }

        val inputView1 = MyInputSelectView(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                startToStart = mID
                topToTop = mID
                //endToEnd = mID
                //bottomToBottom = mID

                leftMargin = mViewMargins[4][0]
                topMargin = mViewMargins[4][1]
                //rightMargin =mViewMargins[1][2]
                // bottomMargin=mViewMargins[1][3]

                //width = mViewSizes[1][0]
                //height = mViewSizes[1][1]

                val strList = MyConfig.theNowRecord.data.infos[MyConst.C_Record_Index_inner].split("&")
                buildSelectUI(strList)
                visibility = View.VISIBLE

                setOnMyInputSelectListener() {
                    if (it == 2)
                        NotifyResult(true)
                    else
                        NotifyResult(false)
                }
            }
            mLayout.addView(this)

        }
    }

////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    theGame.buildLayout()
    mLayout.visibility=View.VISIBLE


}

