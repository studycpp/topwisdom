package xuganquan.app.topwisdom.FGames

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.AppCompatImageView
import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.*
import java.io.ByteArrayInputStream


fun GameFragment.id_steal_case() {
    mLayout.visibility = View.INVISIBLE

    val C_NowGameId="id_steal_case"

    //准备资源

    for (i in 0..10) {
        val imageStream = ByteArrayInputStream(MyConfig.theNowRecord.data.dataBOLBs[i])
        val bitmap = Drawable.createFromStream(imageStream, i.toString())
        mImages.add(bitmap)
    }




    val C_buttonCaption=MyConfig.theNowRecord.data.infos[MyConst.C_Record_Index_inner].split("&")
    val C_infoAll=MyConfig.theNowRecord.data.infos[MyConst.C_Record_Index_extra].split("&")
    val DRJAllRecord=C_infoAll[8].split("@")
    val FEMSAllRecord=C_infoAll[9].split("@")

    //left, top,  right , bottom  -1 mean no need
    val mViewMargins = arrayOf(
        arrayOf(0, 0, 0, 0),             //主要
        arrayOf(0, 0, 0, 0),             //狄仁杰
        arrayOf(mWidth-150, 0, 0, 0),   //福尔摩斯
        arrayOf(0, 800, 250, 0),          //输入框
        arrayOf(50, 950, 0, 0),      //选择按钮队列
        arrayOf(0, 800, 0, 0)      //提交
    )
    //width height FIT_XY
    val mainWidth=mWidth
    val mainHeight=800
    val mainScale= floatArrayOf(638.0f/mainWidth,492.0f/mainHeight)

    val mViewSizes = arrayOf(
        arrayOf(mWidth, mainHeight),     //主要
        arrayOf(150, 220),  //狄仁杰
        arrayOf(150, 220),  //福尔摩斯
        arrayOf(0, 150),    //输入框
        arrayOf(0, 0),  //选择按钮队列
        arrayOf(250, 150)  //提交
    )



    //物品中心点
    val mPositions=arrayOf(
        floatArrayOf(289f, 356f),    //馆长办公室
        floatArrayOf(510f, 213f),    //监控中心
        floatArrayOf(373f, 131f),    //厕所
        floatArrayOf(284f, 66f),      //中方宿舍
        floatArrayOf(88f, 200f),     //美方宿舍
        floatArrayOf(141f, 291f),     //维修室
        floatArrayOf(290f, 202f)     //金缕玉衣

    )


    class TheGame {

        var DRJNowRecord:MutableList<String> = mutableListOf()


        var FEMSNowRecord:MutableList<String> = mutableListOf()

        var picIndex=0
        var eventStatus= intArrayOf(0,0,0,0,0,0,0,0,0,0,0)
        var thePixelInPic = floatArrayOf(1f, 1f)
        var theEventPoint = floatArrayOf(1f, 1f)
        var resultList:MutableList<Int> = mutableListOf()

        fun animate1() {
            drjView.visibility=View.VISIBLE
            femsView.visibility=View.VISIBLE
            var alpha1 = ObjectAnimator.ofFloat(drjView, "alpha", 0.0f, 1f)
            var alpha2 = ObjectAnimator.ofFloat(femsView, "alpha", 0.1f, 1f)
            val set = AnimatorSet()
            set.playTogether(alpha1,  alpha2)
            set.setDuration(1000L)
            set.start()
        }

        fun animate2(newIndex:Int) {
            mainView.isEnabled=false
            var alpha1 = ObjectAnimator.ofFloat(mainView, "alpha", 1f, 0.5f)
            alpha1.addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    mainView.setImageDrawable(mImages[newIndex])
                }
            })
            var alpha2 = ObjectAnimator.ofFloat(mainView, "alpha", 0.5f, 1f)
            alpha2.addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    mainView.isEnabled=true
                }
            })
            val set = AnimatorSet()
            set.play(alpha1).before(alpha2)
            set.setDuration(300L)
            set.start()
        }

        fun changeInfo(){
            if(0==eventStatus[picIndex]){
                eventStatus[picIndex]=1
                when(picIndex){
                    3->{//结构图  参观者
                        mTipMessage(C_infoAll[1])
                        DRJNowRecord.add(DRJAllRecord[5])
                        mTipMessage(DRJAllRecord[5])

                    }
                    4->{//馆长
                        mTipMessage(C_infoAll[5])
                        DRJNowRecord.add(DRJAllRecord[3])
                        DRJNowRecord.add(DRJAllRecord[4])
                        mTipMessage(DRJAllRecord[3]+DRJAllRecord[4])
                        FEMSNowRecord.add(FEMSAllRecord[5])
                        mTipMessage(FEMSAllRecord[5])
                    }
                    5->{//监控室
                        mTipMessage(C_infoAll[2])
                        DRJNowRecord.add(DRJAllRecord[2])
                        mTipMessage(DRJAllRecord[2])

                        FEMSNowRecord.add(FEMSAllRecord[1])
                        mTipMessage(FEMSAllRecord[1])

                    }
                    6->{//厕所
                        FEMSNowRecord.add(FEMSAllRecord[2])
                        mTipMessage(FEMSAllRecord[2])


                    }
                    7->{//中方宿舍
                        mTipMessage(C_infoAll[3]+C_infoAll[4])
                        DRJNowRecord.add(DRJAllRecord[0])
                        DRJNowRecord.add(DRJAllRecord[1])
                        mTipMessage(DRJAllRecord[0]+DRJAllRecord[1])

                    }
                    8->{//美方宿舍
                        mTipMessage(C_infoAll[6]+C_infoAll[7])
                        FEMSNowRecord.add(FEMSAllRecord[4])
                        mTipMessage(FEMSAllRecord[4])
                    }
                    9->{//维修室
                        FEMSNowRecord.add(FEMSAllRecord[3])
                        mTipMessage(FEMSAllRecord[3])
                    }
                    10->{//金缕玉衣
                        FEMSNowRecord.add(FEMSAllRecord[0])
                        mTipMessage(FEMSAllRecord[0])
                    }
                }
            }

        }

        fun changeScene(){
            when(picIndex){
                0->{//门口
                    animate1()
                    picIndex=3
                    animate2(picIndex)///jiegoutu
                }
                //1,2 狄仁杰和福尔摩斯
                3->{//结构图
                      for(i in 0 until  mPositions.size){
                          if (
                              (thePixelInPic[0] in (mPositions[i][0]-25f) ..(mPositions[i][0]+25f))&&
                              (thePixelInPic[1] in (mPositions[i][1]-15f) ..(mPositions[i][1]+15f))
                          ){
                              picIndex=i+4
                              animate2(picIndex)
                              break
                          }

                      }
                }
                4,5,6,7,8,9,10->{ //办公室
                    if (
                            (theEventPoint[0] in (mWidth/2-80f) ..(mWidth/2+80f))&&
                            (theEventPoint[1] in 0f ..80f)
                    ){
                        picIndex=3
                        animate2(picIndex)
                    }

                }

            }



        }



        inner class myDrawImageView(context: Context?) : AppCompatImageView(context!!) {
            override fun performClick(): Boolean {
                return super.performClick()
            }

            override fun onTouchEvent(event: MotionEvent?): Boolean {
                if (event!!.action==MotionEvent.ACTION_DOWN) {
                    theEventPoint[0]=event.x
                    theEventPoint[1]=event.y

                    thePixelInPic[0]=(event.x*mainScale[0])
                    thePixelInPic[1]=(event.y*mainScale[1])
                }

                return super.onTouchEvent(event)
            }
        }

        val mainView = myDrawImageView(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                startToStart = mID
                topToTop = mID
                //endToEnd = mID
                //bottomToBottom = mID

                leftMargin = mViewMargins[0][0]
                topMargin = mViewMargins[0][1]
                //rightMargin = mViewMargins[0][2]
                // bottomMargin=mViewMargins[1][3]



                scaleType = ImageView.ScaleType.FIT_XY
                width = mViewSizes[0][0]
                height = mViewSizes[0][1]


            }
            setImageDrawable(mImages[0])
            picIndex = 0
            mLayout.addView(this)
            visibility = View.VISIBLE
            isClickable = true
            setOnClickListener{
                changeScene()
                changeInfo()

            }
        }


        val drjView=ImageView(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                startToStart = mID
                topToTop = mID
                //endToEnd = mID
                //bottomToBottom = mID

                leftMargin = mViewMargins[1][0]
                topMargin = mViewMargins[1][1]
                //rightMargin =mViewMargins[0][2]
                // bottomMargin=mViewMargins[1][3]

                scaleType = ImageView.ScaleType.FIT_XY
                width = mViewSizes[1][0]
                height = mViewSizes[1][1]

            }
            setImageDrawable(mImages[1])
            mLayout.addView(this)
            visibility = View.INVISIBLE

            setOnClickListener {
                var allStr=""
                for(str in DRJNowRecord)
                    allStr+=str+"\n"

                mTipMessage(allStr)
            }
        }

        val femsView=ImageView(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                startToStart = mID
                topToTop = mID
                //endToEnd = mID
                //bottomToBottom = mID

                leftMargin = mViewMargins[2][0]
                topMargin = mViewMargins[2][1]
                //rightMargin =mViewMargins[0][2]
                // bottomMargin=mViewMargins[1][3]

                scaleType = ImageView.ScaleType.FIT_XY
                width = mViewSizes[2][0]
                height = mViewSizes[2][1]

            }
            setImageDrawable(mImages[2])
            mLayout.addView(this)
            visibility = View.INVISIBLE

            setOnClickListener {
                var allStr=""
                for(str in FEMSNowRecord)
                    allStr+=str+"\n"

                mTipMessage(allStr)
            }
        }


        val textView = TextView(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                startToStart = mID
                topToTop = mID
                endToEnd = mID
                //bottomToBottom = mID

                leftMargin = mViewMargins[3][0]
                topMargin =mViewMargins[3][1]
                rightMargin =mViewMargins[3][2]
                // bottomMargin=mViewMargins[3][3]

                setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_UNIFORM)
                setTextColor(Color.RED)
                text="?"
                width = mViewSizes[3][0]
                height = mViewSizes[3][1]

            }
            mLayout.addView(this)
            visibility = View.VISIBLE
            setOnClickListener {
                text=""
                resultList.clear()
            }
        }

        val selectButton = MyInputSelectView(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                startToStart = mID
                topToTop = mID
                //endToEnd = mID
                //bottomToBottom = mID

                leftMargin = mViewMargins[4][0]
                topMargin = mViewMargins[4][1]
                //rightMargin =mViewMargins[4][2]
                // bottomMargin=mViewMargins[4][3]

                //width = mViewSizes[4][0]
                //height = mViewSizes[4][1]

                buildSelectUI(C_buttonCaption)
                visibility = View.VISIBLE

                setOnMyInputSelectListener() {
                    if(it!=8) {
                        if(!(it in resultList)) {
                            resultList.add(it)
                            var str: String = textView.text.toString()
                            str = str + C_buttonCaption[it - 1] + ";"
                            textView.text = str
                        }
                    }else{
                        textView.text =""
                        resultList.clear()
                    }
                }
            }
            mLayout.addView(this)

        }

        val confirmButton = Button(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

               //startToStart = mID
                topToTop = mID
                endToEnd = mID
                //bottomToBottom = mID

                //leftMargin = mViewMargins[5][0]
                topMargin = mViewMargins[5][1]
                rightMargin = mViewMargins[5][2]
                //bottomMargin=mViewMargins[5][3]

                setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_UNIFORM)
                text=getString(R.string.str_post)

                width = mViewSizes[5][0]
                height = mViewSizes[5][1]

                setBackgroundResource(R.drawable.style_button)

            }
            mLayout.addView(this)
            visibility = View.VISIBLE

            setOnClickListener {
                if( ( 2==resultList.size)&&
                    ( 3 in resultList)  &&    ///中方保安董卓
                    ( 6 in resultList)        ///美国安保技术人员A爱泼斯坦
                )
                    NotifyResult(true)
                else
                    NotifyResult(false)
            }
        }
    }

////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    mTipMessage(C_infoAll[0])
    mLayout.visibility=View.VISIBLE


}

