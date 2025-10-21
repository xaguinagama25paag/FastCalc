package com.example.fastcalc

import android.graphics.Color
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlinx.coroutines.*
import java.util.*
import kotlin.coroutines.resume
import kotlin.math.max
import pl.droidsonroids.gif.GifImageView;

class MainActivity : AppCompatActivity() {

    lateinit var main : ConstraintLayout
    lateinit var titulo: TextView
    lateinit var hasier: Button
    lateinit var berri: Button

    lateinit var galde: TextView
    lateinit var erantzun: EditText
    lateinit var puntu: TextView
    lateinit var denbor: TextView
    lateinit var bat: Button
    lateinit var bi: Button
    lateinit var hiru: Button
    lateinit var scoregif: GifImageView
    lateinit var hasiergif: GifImageView
    lateinit var modgif: GifImageView
    lateinit var distrakzioa: GifImageView
    lateinit var distrakzioa2: GifImageView
    lateinit var distrakzioa3: GifImageView
    lateinit var distrakzioa4: GifImageView
    lateinit var distrakzioa5: GifImageView
    lateinit var tvText: TextView
    lateinit var zaila: Button
    lateinit var tutoriala: Button
    lateinit var atzeratu: Button
    lateinit var tutoTextua: TextView
    lateinit var bidak: TextView
    var score: Int = 1;
    var denbora: Int = 10
    var dificultad: Int = 2
    var num1: Int = 0
    var num2: Int = 0
    var erantzuna: Int = 0
    var aukera: Int = 0
    var multiplier: Int = 1
    var gameOver: Boolean = false
    var checking: Boolean = false
    var checked: Boolean = false
    var checky: Boolean = false
    var distraitzen: Boolean = false
    var girazioa: Int = 0
    var distNum: Int = 0
    var bizitzak: Int = 3

    private var musika: MediaPlayer? = null
    private var ondo: MediaPlayer? = null
    private var gaizki: MediaPlayer? = null
    var tvTime: Boolean = false
    val timer: Timer = Timer()
    val timer2: Timer = Timer()
    @OptIn(DelicateCoroutinesApi::class)
    suspend fun klikatua(): Int = suspendCancellableCoroutine { cont ->
        bat.setOnClickListener {
            cont.resume(1)
        }
        bi.setOnClickListener {
            cont.resume(2)
        }
        hiru.setOnClickListener {
            cont.resume(3)
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        main = findViewById(R.id.main)
        titulo = findViewById(R.id.titulua)
        hasier = findViewById(R.id.hasiera)
        berri = findViewById(R.id.berriro)
        galde  = findViewById(R.id.galdera)
        erantzun = findViewById(R.id.erantzuna)
        puntu = findViewById(R.id.puntuak)
        denbor = findViewById(R.id.denbo)
        bat = findViewById(R.id.bat)
        bi = findViewById(R.id.bi)
        hiru = findViewById(R.id.hiru)
        modgif = findViewById(R.id.itsTvTime)
        distrakzioa = findViewById(R.id.distract)
        distrakzioa2 = findViewById(R.id.distract2)
        distrakzioa3 = findViewById(R.id.distract3)
        distrakzioa4 = findViewById(R.id.distract4)
        distrakzioa5 = findViewById(R.id.distract5)
        tvText = findViewById(R.id.tvModifier)
        zaila = findViewById(R.id.harder)
        tutoriala = findViewById(R.id.tutorial)
        tutoTextua = findViewById(R.id.tutoText)
        atzeratu = findViewById(R.id.atzera)
        hasiergif = findViewById(R.id.hasigif)
        bidak = findViewById(R.id.lives)
        ondo = MediaPlayer.create(this,R.raw.youwin)
        gaizki = MediaPlayer.create(this,R.raw.hurt)
        musika = MediaPlayer.create(this, R.raw.mike)
        musika?.start()
        musika?.isLooping = true
         fun jokatu() {
             bizitzak = 3
            checky = true
             musika?.stop()
             if (tvTime){
                 main.setBackgroundColor(Color.rgb(232,125,2))
                 musika = MediaPlayer.create(this, R.raw.tvtime)
             }else {
                 musika = MediaPlayer.create(this, R.raw.catswing)
             }
            musika?.start()
            denbor.visibility = View.VISIBLE
            num1 = (0 + dificultad..10 * dificultad).random()
            num2 = (0 + dificultad..10 * dificultad).random()
            var a: Int = (0..2).random();
            erantzuna = sortzen(num1, num2, a)
            when (a) {
                0->galde.text = "$num1+$num2?"
                1->galde.text = "$num1-$num2?"
                2->galde.text = "$num1*$num2?"
            }
            galde.visibility = View.VISIBLE
            erantzun.visibility = View.VISIBLE
            puntu.visibility = View.VISIBLE
            titulo.visibility = View.INVISIBLE
             hasiergif.visibility = View.INVISIBLE
            hasier.visibility = View.GONE
             zaila.visibility = View.GONE
             tutoriala.visibility = View.GONE
             bidak.visibility = View.VISIBLE
            erantzun.setText("")
            erantzun.requestFocus()
            Thread.sleep(1)
            GlobalScope.launch(Dispatchers.Main) {
                while (!gameOver) {
                    var tempo: Int
                    if (tvTime) {
                        tempo = denbora*2
                    }else{
                        tempo = denbora
                    }
                    while (tempo!=0){
                        tempo--
                        denbor.text = tempo.toString()

                            if(tvTime){
                                delay(500)
                            }else{
                                delay(1000)
                            }
                        if (distraitzen){

                            var params = distrakzioa.layoutParams as ConstraintLayout.LayoutParams
                            params.horizontalBias =  (1..1000).random().toFloat()/1000
                            params.verticalBias = (1..1000).random().toFloat()/1000
                            distrakzioa.layoutParams = params
                            if (distNum>=2){
                                params = distrakzioa2.layoutParams as ConstraintLayout.LayoutParams
                                params.horizontalBias =  (1..1000).random().toFloat()/1000
                                params.verticalBias = (1..1000).random().toFloat()/1000
                                distrakzioa2.layoutParams = params
                            }
                            if (distNum>=3){
                                params = distrakzioa3.layoutParams as ConstraintLayout.LayoutParams
                                params.horizontalBias =  (1..1000).random().toFloat()/1000
                                params.verticalBias = (1..1000).random().toFloat()/1000
                                distrakzioa3.layoutParams = params
                            }
                            if (distNum>=4){
                                params = distrakzioa4.layoutParams as ConstraintLayout.LayoutParams
                                params.horizontalBias =  (1..1000).random().toFloat()/1000
                                params.verticalBias = (1..1000).random().toFloat()/1000
                                distrakzioa4.layoutParams = params
                            }
                            if (distNum>=5){
                                params = distrakzioa5.layoutParams as ConstraintLayout.LayoutParams
                                params.horizontalBias =  (1..1000).random().toFloat()/1000
                                params.verticalBias = (1..1000).random().toFloat()/1000
                                distrakzioa5.layoutParams = params
                            }
                        }
                        }
                    if (erantzun.text.toString()==erantzuna.toString()) {

                        ondo?.start()
                        score+=dificultad*multiplier
                        puntu.text = "Puntuazioa: $score"
                        val zer : Int
                        if (!tvTime) {
                            bat.visibility = View.VISIBLE
                            bi.visibility = View.VISIBLE
                            hiru.visibility = View.VISIBLE
                            bat.animate().apply {
                                setDuration(1000)
                                rotation(360F)
                            }.start()
                            bi.animate().apply {
                                setDuration(1000)
                                rotation(360F)
                            }.start()
                            hiru.animate().apply {
                                setDuration(1000)
                                rotation(360F)
                            }.start()
                             zer = klikatua()
                            bat.visibility = View.GONE
                            bi.visibility = View.GONE
                            hiru.visibility = View.GONE
                            bat.rotation = 0F
                            bi.rotation = 0F
                            hiru.rotation = 0F
                        }else{
                            zer = (1..5).random();

                        }
                        when(zer){
                            1->{
                                denbora/=2
                                multiplier*=2
                                if (tvTime){
                                tvText.text = "Denbora erdiztuta!"

                                }
                            }
                            2->if (tvTime){
                                tvText.text = "Ezer! (Oraingoz...)"
                            }
                            3->{
                                dificultad*=2
                                multiplier*=3
                                if (tvTime){
                                    tvText.text = "Baloreak haundituta!"


                                }
                            }
                            4->{
                                multiplier*=4
                                if (girazioa==0) {
                                    tvText.text = "Ekuazioa giratzen!"
                                }else{
                                    tvText.text = "Giratzen azkarrago!"
                                }
                                girazioa++
                            }
                            5->{
                                multiplier*=3
                                distraitzen = true

                               distNum++
                                if (distNum<=5){
                                    tvText.text = "Distrakzioa jarrita!"
                                    when(distNum){
                                        1->distrakzioa.visibility = View.VISIBLE
                                        2->distrakzioa2.visibility = View.VISIBLE
                                        3->distrakzioa3.visibility = View.VISIBLE
                                        4->distrakzioa4.visibility = View.VISIBLE
                                        5->distrakzioa5.visibility = View.VISIBLE
                                    }
                                }else{
                                    tvText.text = "Distrakzio gehiegi, multiplikazioa oparituta!"
                                }

                            }
                        }
                        if (!tvTime) {
                            denbora += 3
                        }else{
                            denbora += 1
                            tvText.visibility = View.VISIBLE
                            modgif.visibility = View.VISIBLE
                            bat.animate().apply {
                                setDuration(1000)
                                rotationX(360F)
                            }.withEndAction {
                                modgif.visibility = View.INVISIBLE
                                tvText.visibility = View.INVISIBLE
                                modgif.rotationX = 0F
                            }.start()
                        }
                        erantzun.requestFocus()
                        if (tvTime) {
                            dificultad = dificultad + 4
                        }else{
                            dificultad = dificultad + 2
                        }
                        num1 = (0 + dificultad..10 * dificultad).random()
                        num2 = (0 + dificultad..10 * dificultad).random()
                        val a: Int = if (num1*num2<max(num1,num2)*5){
                            (0..2).random();
                        }else{
                            (0..1).random();
                        }
                        erantzuna = sortzen(num1, num2, a)
                        when (a) {
                            0->galde.text = "$num1+$num2?"
                            1->galde.text = "$num1-$num2?"
                            2->galde.text = "$num1*$num2?"
                        }
                    }else {
                        gaizki?.start()
                        if (bizitzak == 0) {
                            gameOver = true
                            if (distraitzen) {
                                distrakzioa.visibility = View.GONE
                                distrakzioa2.visibility = View.GONE
                                distrakzioa3.visibility = View.GONE
                                distrakzioa4.visibility = View.GONE
                                distrakzioa5.visibility = View.GONE
                                distraitzen = false
                            }
                            puntu.visibility = View.INVISIBLE
                            erantzun.visibility = View.GONE
                            galde.visibility = View.INVISIBLE
                            denbor.text = "AMAIERA \n Puntuazio finala: $score"
                            if (!checking) {
                                timer2.schedule(task2, 0, 20)
                                checking = true
                            }
                            if (score < 10) {
                                scoregif = findViewById(R.id.scoreGifLau)
                            } else if (score < 100) {
                                scoregif = findViewById(R.id.scoreGifHiru)
                            } else if (score < 1000) {
                                scoregif = findViewById(R.id.scoreGifBat)
                            } else {
                                scoregif = findViewById(R.id.scoreGifBi)

                            }
                            checked = false
                            scoregif.visibility = View.VISIBLE
                            berri.visibility = View.VISIBLE


                        }else{
                            bizitzak--
                            when(bizitzak){
                                2->bidak.text = "❤❤"
                                1->bidak.text = "❤"
                                0 ->bidak.text = ""
                            }

                        }
                    }
                }
            }
        }
         fun jokatuBerriro(){
             musika?.stop()
             musika = MediaPlayer.create(this, R.raw.mike)
             musika?.start()
            main.setBackgroundColor(Color.rgb(23, 41, 135))
            score = 1
            puntu.text = "Puntuazioa: 0"
            denbora =10
            dificultad =2
            num1= 0
            num2 = 0
            erantzuna = 0
            aukera = 0
            multiplier = 1
            gameOver = false
            checked=true
            denbor.rotation = 0F
            denbor.visibility = View.INVISIBLE
            scoregif.visibility = View.INVISIBLE
            berri.visibility = View.GONE
            titulo.visibility = View.VISIBLE
            hasiergif.visibility = View.VISIBLE
            zaila.visibility = View.VISIBLE
            hasier.visibility = View.VISIBLE
            tutoriala.visibility = View.VISIBLE
             bidak.visibility = View.INVISIBLE
            tvTime = false
            checky = false
             girazioa=0
             galde.rotation = 0F
             distNum=0
             bidak.text = "❤❤❤"
        }
        hasier.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View) {
                jokatu()
            }
        })
        zaila.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View) {
                tvTime = true
                jokatu()
            }
        })
        berri.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View) {
                jokatuBerriro()
            }
        })
        tutoriala.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View) {
                hasier.visibility = View.GONE
                zaila.visibility = View.GONE
                tutoriala.visibility = View.GONE
                hasiergif.visibility = View.INVISIBLE
                tutoTextua.visibility = View.VISIBLE
                atzeratu.visibility = View.VISIBLE
            }
        })
        atzeratu.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View) {
                hasier.visibility = View.VISIBLE
                zaila.visibility = View.VISIBLE
                tutoriala.visibility = View.VISIBLE
                hasiergif.visibility = View.VISIBLE
                tutoTextua.visibility = View.GONE
                atzeratu.visibility = View.GONE
            }
        })



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        timer.schedule(task,0,20)
    }

    var i: Int = 0
    var check: Boolean = false;
    val task = object : TimerTask() {
        override fun run() {
                if (!checky) {
                    titulo.rotation = i.toFloat()
                    if (i == 25) {
                        check = false;
                    }
                    if (i == -25) {
                        check = true;
                    }
                    if (check) {
                        i++;
                    } else {
                        i--;
                    }
                }else if (girazioa!=0){
                    galde.rotation += girazioa
                }
        }
    }
    val task2 = object : TimerTask() {
        override fun run() {
            if (!checked) {
                denbor.rotation = i.toFloat()
                if (i == 25) {
                    check = false;
                }
                if (i == -25) {
                    check = true;
                }
                if (check) {
                    i++;
                } else {
                    i--;
                }
            }
        }
    }

    fun sortzen(zenbakia1: Int, zenbakia2: Int, zein: Int): Int = runBlocking {
       var a: Int = 0;
        when(zein){
            0->a=zenbakia1+zenbakia2
            1->a=zenbakia1-zenbakia2
            2->a=zenbakia1*zenbakia2
        }
        a

    }

}