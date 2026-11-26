package xuganquan.app.topwisdom.FGames

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.graphics.drawable.Drawable
import android.view.View
import android.widget.ImageView

import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.GameFragment
import xuganquan.app.topwisdom.MyConfig
import xuganquan.app.topwisdom.XGQImageView
import java.io.ByteArrayInputStream


fun GameFragment.id_doge(){
    mLayout.visibility=View.INVISIBLE

    val C_NowGameId="id_doge"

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
            arrayOf(300, 400, 0, 0),  //
        )

        //width height FIT_XY
        val mViewSizes = arrayOf(
            arrayOf(300, 500),
        )


        ///
        val doge1View = XGQImageView(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                startToStart = mID
                topToTop = mID
                //endToEnd = mID
                //bottomToBottom = mID

                leftMargin = mViewMargins[0][0]
                topMargin = mViewMargins[0][1]
                //rightMargin =mViewMargins[0][2]
                // bottomMargin=mViewMargins[0][3]

                scaleType = ImageView.ScaleType.FIT_XY
                width = mViewSizes[0][0]
                height = mViewSizes[0][1]

            }
            setImageDrawable(mImages[0])
            mLayout.addView(this)
            enableMove = false
            enableScale = true
            visibility = View.VISIBLE
            setOnClickListener {
                if ((it.scaleX > 1.3f) && (it.scaleY > 1.3f)) {  //不是高宽
                    isEnabled=false
                    animate1(it)
                }
            }
        }

        fun animate2(view: View) {
            view.apply {
                scaleX = 5f
                scaleY = 5f
                animate()
                    .alpha(1f)
                    .scaleX(2.5f)
                    .scaleY(2.5f)
                    .setDuration(2000L)
                    .setListener(null)
                    .setListener(object : AnimatorListenerAdapter() {
                        override fun onAnimationEnd(animation: Animator) {
                            if (C_NowGameId!=MyConfig.currentGameId) {
                                return
                            }

                            NotifyResult(true)
                        }
                    })
            }
        }

        fun animate1(view: View) {
            view.apply {
                animate()
                    .alpha(0.5f)
                    .scaleX(5f)
                    .scaleY(5f)
                    .setDuration(2000L)
                    .setListener(object : AnimatorListenerAdapter() {
                        override fun onAnimationEnd(animation: Animator) {
                            doge1View.setImageDrawable(mImages[1])
                            animate2(view)

                        }
                    })

            }
        }

    }

////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    mLayout.visibility=View.VISIBLE



}

