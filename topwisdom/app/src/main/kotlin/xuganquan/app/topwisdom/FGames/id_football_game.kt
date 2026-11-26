package xuganquan.app.topwisdom.FGames

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.MotionEvent
import android.view.View
import android.widget.ImageView
import androidx.appcompat.widget.AppCompatImageView
import androidx.constraintlayout.widget.ConstraintLayout
import pl.droidsonroids.gif.GifDrawable
import xuganquan.app.topwisdom.*
import java.lang.Thread.sleep


fun GameFragment.id_football_game(){
    mLayout.visibility=View.INVISIBLE

    val C_NowGameId="id_football_game"

    //准备资源
        //val  imageStream = ByteArrayInputStream(MyConfig.theNowRecord.data.dataBOLBs[i])
         val mgif= GifDrawable(MyConfig.theNowRecord.data.dataBOLBs[0])
        //val  bitmap= Drawable.createFromStream(imageStream,i.toString())
        //mImages.add(bitmap)

    class TheGame {

        val mainWidth=mWidth
        val mainHeight=mWidth * 2 / 3
        val mainScale= floatArrayOf(700.0f/mainWidth,391.0f/mainHeight)

        //left, top,  right , bottom  -1 mean no need
        val mViewMargins = arrayOf(
            arrayOf(0, 0, 0, 0),  //
        )

        //width height FIT_XY
        val mViewSizes = arrayOf(
            arrayOf(mainWidth, mainHeight),
        )

        inner class myDrawImageView(context: Context) : androidx.appcompat.widget.AppCompatImageView(context) {
            private var enabledDraw=false
            private var drawx=0f
            private var drawy=0f
            var paint = Paint()
            fun setMyDrawPrepare(en:Boolean,x:Float,y:Float){
                enabledDraw=en
                drawx=x
                drawy=y
            }
            override fun onDraw(canvas: Canvas) {
                super.onDraw(canvas)
                if(enabledDraw){
                    //园
                    paint.style=Paint.Style.STROKE
                    paint.color=Color.RED
                    paint.strokeWidth=50F
                    canvas.drawCircle(drawx, drawy, 100f, paint)
                    //比分 背景
                    paint.color=Color.GREEN
                    paint.strokeWidth=50F
                    canvas.drawLine(drawx-50f, drawy, drawx+50f,drawy, paint)
                    //比分
                    paint.setColor(Color.BLACK)
                    paint.setStrokeWidth(4F)
                    paint.textSize=35f
                    paint.textAlign= Paint.Align.CENTER
                    canvas.drawText("1:0",drawx, drawy,paint)
                }
            }
        }

        ///
        var waitForPass=true
        val footballView = myDrawImageView(mLayout.context).apply {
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
                // bottomMargin=mViewMargins[0][3]

                scaleType = ImageView.ScaleType.FIT_XY
                width = mViewSizes[0][0]
                height = mViewSizes[0][1]

            }
            setImageDrawable(mgif)
            mLayout.addView(this)
            visibility = View.VISIBLE
            isClickable=true
            setOnTouchListener(
                 object : View.OnTouchListener{
                     @SuppressLint("ClickableViewAccessibility")
                     override fun onTouch(v: View?, event: MotionEvent?): Boolean {
                         if (event!!.action==MotionEvent.ACTION_DOWN) {
                             val xinpic = mainScale[0]*event.x
                             val yinpic = mainScale[1]*event.y

                             if((xinpic in 123.0f-10f..123.0f+10f)&&(yinpic in 46.0-10f..46.0+10f))  {  //123.0 ,  46.0f
                                 if(waitForPass) {
                                     waitForPass = false
                                     setMyDrawPrepare(true, event.x, event.y)
                                     Thread {
                                         sleep(2000)
                                         if (C_NowGameId==MyConfig.currentGameId) {
                                             NotifyResult(true)
                                         }
                                     }.start()
                                 }
                             }

                         }
                         return true
                     }

            })

        }


    }
////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    mLayout.visibility=View.VISIBLE



}

