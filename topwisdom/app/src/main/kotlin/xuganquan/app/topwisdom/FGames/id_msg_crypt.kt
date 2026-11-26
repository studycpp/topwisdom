package xuganquan.app.topwisdom.FGames

import android.graphics.Color
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import androidx.constraintlayout.widget.ConstraintLayout
import xuganquan.app.topwisdom.GameFragment
import xuganquan.app.topwisdom.MyConfig
import xuganquan.app.topwisdom.MyConst


fun GameFragment.id_msg_crypt(){
    mLayout.visibility=View.INVISIBLE

    val C_NowGameId="id_msg_crypt"

    //准备资源

    class TheGame {
        //left, top,  right , bottom  -1 mean no need
        val mViewMargins = arrayOf(
            arrayOf(150, 100, 0, 0),
            arrayOf(150, 400, 0, 0),
        )

        //width height FIT_XY
        val mViewSizes = arrayOf(
            arrayOf(800, 200),
            arrayOf(800, 200),
        )

        val mymap= mapOf<String,String>(
            "10" to "a",
            "11" to "b",
            "12" to "c",
            "13" to "d",
            "14" to "e",
            "15" to "f",
            "16" to "g",
            "17" to "h",
            "18" to "i",
            "19" to "j",
            "20" to "k",
            "21" to "l",
            "22" to "m",
            "23" to "n",
            "24" to "o",
            "25" to "p",
            "26" to "q",
            "27" to "r",
            "28" to "s",
            "29" to "t",
            "30" to "u",
            "31" to "v",
            "32" to "w",
            "33" to "x",
            "34" to "y",
            "35" to "z"
        )
        fun enCrypt(instr:String):String{
            if (instr.length<2)
                return "?"
            var i=2
            var result=""
            while(i in 2 .. instr.length){
                val insubstr=instr.substring(i-2,i)
                val outsubstr=mymap.getOrDefault(insubstr,"?")
                result+=outsubstr
                i+=2
            }
            return result
        }

        //
        val editView1 = EditText(mLayout.context).apply {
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
                //bottomMargin=400 mViewMargins[0][3]
                textSize=35f
                setTextColor(Color.BLACK)
                hint=MyConfig.theNowRecord.data.infos[MyConst.C_Record_Index_inner]

                width = mViewSizes[0][0]
                height = mViewSizes[0][1]

            }
            mLayout.addView(this)
            visibility = View.VISIBLE

            addTextChangedListener( object: TextWatcher {
                override fun afterTextChanged(s: Editable) {}
                override fun beforeTextChanged(
                    s: CharSequence,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence,
                    start: Int,
                    before: Int,
                    count: Int
                ) {
                    val outstr=enCrypt(text.toString())
                    editView2.setText(outstr)
                }
            })
        }


        val editView2= EditText(mLayout.context).apply {
            visibility = View.INVISIBLE
            id = mNewID++
            layoutParams = ConstraintLayout.LayoutParams(mWidth, mHeight).apply {

                startToStart = mID
                topToTop = mID
                //endToEnd = mID
                //bottomToBottom = mID

                leftMargin = mViewMargins[1][0]
                topMargin = mViewMargins[1][1]
                //rightMargin = mViewMargins[1][2]
                //bottomMargin=400 mViewMargins[0][3]

                width = mViewSizes[1][0]
                height = mViewSizes[1][1]

                textSize=40f
                setTextColor(Color.BLUE)
                setText("?")

            }
            mLayout.addView(this)
            visibility = View.VISIBLE
            addTextChangedListener( object: TextWatcher {
                override fun afterTextChanged(s: Editable) {}
                override fun beforeTextChanged(
                    s: CharSequence,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence,
                    start: Int,
                    before: Int,
                    count: Int
                ) {
                    if ("hello"==text.toString())
                        NotifyResult(true)
                }
            })
        }


    }

////////////////////////////////////////////////////////////////////
    val theGame=TheGame()
    mLayout.visibility=View.VISIBLE


}

