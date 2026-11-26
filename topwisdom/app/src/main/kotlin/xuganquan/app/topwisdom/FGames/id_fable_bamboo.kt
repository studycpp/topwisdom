package xuganquan.app.topwisdom.FGames

import android.graphics.drawable.Drawable
import android.view.View
import android.widget.ImageView

import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.*
import java.io.ByteArrayInputStream


fun GameFragment.id_fable_bamboo() {
    mLayout.visibility = View.INVISIBLE

    val C_NowGameId="id_fable_bamboo"


    //准备资源
    for (i in 0..0) {
        val imageStream = ByteArrayInputStream(MyConfig.theNowRecord.data.dataBOLBs[i])
        val bitmap = Drawable.createFromStream(imageStream, i.toString())
        mImages.add(bitmap)
    }

    class TheGame {
        //left, top,  right , bottom  -1 mean no need
        val mViewMargins = arrayOf(
            arrayOf(100, 50, 0, 0),
            arrayOf(100, 800, 0, 0),
        )

        //width height FIT_XY
        val mViewSizes = arrayOf(
            arrayOf(800, 700),
            arrayOf(600, 400)
        )

        ///
        val manView = ImageView(mLayout.context).apply {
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


        val inputView1 = MyInputSelectView(mLayout.context).apply {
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

                //width = mViewSizes[1][0]
                //height = mViewSizes[1][1]

                val strList = MyConfig.theNowRecord.data.infos[MyConst.C_Record_Index_inner].split("&")
                buildSelectUI(strList)
                visibility = View.VISIBLE

                setOnMyInputSelectListener() {
                    if (it == 1)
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
    mLayout.visibility=View.VISIBLE

}

