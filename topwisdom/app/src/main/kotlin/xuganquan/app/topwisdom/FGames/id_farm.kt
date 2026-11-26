package xuganquan.app.topwisdom.FGames

import android.animation.*
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.os.CountDownTimer
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.*
import java.io.ByteArrayInputStream

fun GameFragment.id_farm(){
    mLayout.visibility=View.INVISIBLE

    val C_NowGameId="id_farm"

    //准备资源
    for (i in 0..7){
        val  imageStream = ByteArrayInputStream(MyConfig.theNowRecord.data.dataBOLBs[i])
        val  bitmap= Drawable.createFromStream(imageStream,i.toString())
        mImages.add(bitmap)
    }

    class TheGame {

        //产品
        val C_BasePlusNumber= arrayOf(1000,100,5,1)
        val C_BaseDecPerUintMoney  = arrayOf(500,500,5000,150000)

        val C_productsPerUintMoney=arrayOf(1,8,5000)
        val C_productsAddNumber=arrayOf(5,10,1)//产品增加速度
        val C_productsAddRatio=arrayOf(5,10,25)  //产品增加速度

        var productsAddRatioNow=arrayOf(0,0,0)//产品增加速度

        //产品数量
        var baseNumber=arrayOf(1000,500,10,1)
        var productsNumber=arrayOf(0,0,0,0)
        var productsMoney=arrayOf(0,0,0,0)
        //现金
        var moneyNumber=100000





        //left, top,  right , bottom  -1 mean no need
        val mViewMargins = arrayOf(
            //infobutton
            arrayOf(0, 0, 0, 0),

            ///谷物 和产品
            arrayOf(0,   300, 0, 0),
            arrayOf(300, 300, 0, 0),

            //鸡 和产品
            arrayOf(0,   600, 0, 0),
            arrayOf(300, 600, 0, 0),

            //羊和产品
            arrayOf(0, 900, 0, 0),
            arrayOf(300, 900, 0, 0),

            //农业器械
            arrayOf(0, 1200, 0, 0)
        )

        //width height FIT_XY
        val mViewSizes = arrayOf(
            //infobutton
            arrayOf(mWidth, 200),

            ///谷物 和产品
            arrayOf(280,   280),
            arrayOf(200,   200),

            //鸡 和产品
            arrayOf(280,   280),
            arrayOf(200,   200),

            //羊和产品
            arrayOf(280,   280),
            arrayOf(200,   200),

            //农业器械
            arrayOf(400,   280)
        )

        //背景
        //提示按钮
        val backView = ImageView(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                startToStart = mID
                topToTop = mID
                endToEnd = mID
                bottomToBottom = mID

                leftMargin = 0//mViewMargins[0][0]
                topMargin = 0//mViewMargins[0][1]
                rightMargin = 0//mViewMargins[0][2]
                bottomMargin=0//mViewMargins[0][3]

                scaleType = ImageView.ScaleType.FIT_XY
                alpha=0.4f
               // width = mViewSizes[0][0]
                //height = mViewSizes[0][1]
            }
            setImageDrawable(mImages[0])
            mLayout.addView(this)
            visibility = View.VISIBLE
        }

        //提示按钮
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
                //bottomMargin=mViewMargins[0][3]

                text = C_InfoString
                setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_UNIFORM)
                textAlignment = View.TEXT_ALIGNMENT_CENTER
                width = mViewSizes[0][0]
                height = mViewSizes[0][1]
            }
            mLayout.addView(this)
            visibility = View.VISIBLE
        }

        ///谷物 鸡  羊 器械
        var C_InfoString =MyConfig.theNowRecord.data.infos[MyConst.C_Record_Index_inner]
        val viewList: MutableList<Button> = mutableListOf()
        fun  buildLayout(){
            for (i in 1..7) {
                val v = Button(mLayout.context).apply {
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

                        setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_UNIFORM)
                        textAlignment = View.TEXT_ALIGNMENT_CENTER
                        setTextColor(Color.YELLOW)
                        width = mViewSizes[i][0]
                        height = mViewSizes[i][1]

                    }
                    background=mImages[i]
                    mLayout.addView(this)
                    visibility = View.VISIBLE
                }
                viewList.add(v)
            }
        }

        fun showInfo(){
            //谷物
            viewList[0].text=baseNumber[0].toString()
            viewList[1].text=productsMoney[0].toString()

            //鸡
            viewList[2].text=baseNumber[1].toString()
            viewList[3].text=productsMoney[1].toString()

            //肉
            viewList[4].text=baseNumber[2].toString()
            viewList[5].text=productsMoney[2].toString()

            //机械
            viewList[6].text=baseNumber[3].toString()

        }

        fun setEvent(){
            //谷物
            viewList[0].setOnClickListener {
                baseNumber[0]+=C_BasePlusNumber[0]
                moneyNumber-=C_BaseDecPerUintMoney[0]
            }

            viewList[1].setOnClickListener {
                moneyNumber+=productsMoney[0]
                productsMoney[0]=0
                productsNumber[0]=0
            }

            //鸡
            viewList[2].setOnClickListener {
                baseNumber[1]+=C_BasePlusNumber[1]
                moneyNumber-=C_BaseDecPerUintMoney[1]
            }

            viewList[3].setOnClickListener {
                moneyNumber+=productsMoney[1]
                productsMoney[1]=0
                productsNumber[1]=0
            }

            //肉
            viewList[4].setOnClickListener {
                baseNumber[2]+=C_BasePlusNumber[2]
                moneyNumber-=C_BaseDecPerUintMoney[2]
            }

            viewList[5].setOnClickListener {
                moneyNumber+=productsMoney[2]
                productsMoney[2]=0
                productsNumber[2]=0
            }

            //机械
            viewList[6].setOnClickListener {
                val number=baseNumber[3]+C_BasePlusNumber[3]
                if(number<=5){
                    baseNumber[3]=number
                    moneyNumber-=C_BaseDecPerUintMoney[3]
                }

            }

        }


        fun animate1() {
            val tleft1 = ObjectAnimator.ofFloat(viewList[1], "x", 300f, (mWidth-200F))
            tleft1.repeatCount = ValueAnimator.INFINITE
            tleft1.repeatMode = ValueAnimator.RESTART
            tleft1.setDuration(15000L)

            val tleft2 = ObjectAnimator.ofFloat(viewList[3], "x", 300f, (mWidth-200F))
            tleft2.repeatCount = ValueAnimator.INFINITE
            tleft2.repeatMode = ValueAnimator.RESTART
            tleft2.setDuration(10000L)

            val tleft3 = ObjectAnimator.ofFloat(viewList[5], "x", 300f, (mWidth-200F))
            tleft3.repeatCount = ValueAnimator.INFINITE
            tleft3.repeatMode = ValueAnimator.RESTART
            tleft3.setDuration(20000L)

            val set = AnimatorSet()
            set.playTogether(tleft1,tleft2,tleft3)
            set.start()
        }

        val myTimer=object : CountDownTimer(500000, 1000) {
            //1000ms运行一次onTick里面的方法
            override fun onFinish() {
                this.cancel()
                NotifyResult(false)
            }

            override fun onTick(millisUntilFinished: Long) {
                if (MyConfig.currentGameId != C_NowGameId){   //!=
                    cancel()
                    return
                }

                var productAllValue=0
                for (i in 0..2){
                    productsAddRatioNow[i]++
                    if (productsAddRatioNow[i]>C_productsAddRatio[i]){
                        productsAddRatioNow[i]=0
                        productsNumber[i]+=(C_productsAddNumber[i]*baseNumber[i]*baseNumber[3])
                        productsMoney[i]=productsNumber[i]*C_productsPerUintMoney[i]
                    }
                    productAllValue+=productsMoney[i]
                }

                if(moneyNumber<0){
                    val tempF=moneyNumber*0.3f
                    moneyNumber+=(tempF).toInt()
                    if((moneyNumber+5000000)<productAllValue){
                        cancel()
                        NotifyResult(false)
                    }
                }

                if(moneyNumber>100000000){
                    cancel()
                    NotifyResult(true)
                }

                infoButton.text=C_InfoString.format((millisUntilFinished/1000).toString(),moneyNumber.toString(),productAllValue.toString())
                showInfo()
            }

        }
    }
////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    theGame.buildLayout()
    theGame.setEvent()
    theGame.animate1()
    theGame.myTimer.start()
    mLayout.visibility=View.VISIBLE

}

