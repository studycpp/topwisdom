package xuganquan.app.topwisdom.FGames

import android.graphics.drawable.Drawable
import android.view.View
import android.widget.ImageView

import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.*
import java.io.ByteArrayInputStream


fun GameFragment.id_unlock_pattern() {
    mLayout.visibility = View.INVISIBLE

    val C_NowGameId="id_unlock_pattern"

    //准备资源
    for (i in 0..0) {
        val imageStream = ByteArrayInputStream(MyConfig.theNowRecord.data.dataBOLBs[i])
        val bitmap = Drawable.createFromStream(imageStream, i.toString())
        mImages.add(bitmap)
    }

    class TheGame {
        //left, top,  right , bottom  -1 mean no need
        val mViewMargins = arrayOf(
            ///
            arrayOf(200, 100, 0, 0),
            arrayOf(150, 900, 0, 0)
        )

        //width height FIT_XY
        val mViewSizes = arrayOf(
            arrayOf(600, 600),
            arrayOf(600, 200)
        )


        ///
        val view1 = XGQImageView(mLayout.context).apply {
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
            enableMove = true
            enableScale = false
            visibility = View.VISIBLE
            setOnClickListener(null)
        }


        val inputView1 = MyInputNumberView(mLayout.context).apply {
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

            }

            var result_ret_count = 0
            mLayout.addView(this)
            visibility = View.VISIBLE
            setOnMyInputListener{
                if (it == "8")
                    NotifyResult(true)
                else {
                    mAlertError()
                    result_ret_count++
                    if (result_ret_count > 3)
                        NotifyResult(false)

                }
            }
        }
    }

////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    mLayout.visibility=View.VISIBLE


}

