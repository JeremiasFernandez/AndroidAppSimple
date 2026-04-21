package com.example.appdeejemplo

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView
import android.view.animation.AnimationUtils
import android.graphics.Color
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.view.animation.OvershootInterpolator
import android.view.View

class MainActivity : AppCompatActivity() {

    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnGolpe = findViewById<Button>(R.id.btnGolpe)
        val txtContador = findViewById<TextView>(R.id.txtContador)
        val txtRango = findViewById<TextView>(R.id.txtRango)

        btnGolpe.setOnClickListener {
            // 1. LLAMAMOS A LA ANIMACIÓN
            animarToqueLegendario(btnGolpe)

            // 2. ACTUALIZAMOS SCORE
            score++
            txtContador.text = score.toString()

            // 3. EFECTO DE PULSO EN EL TEXTO
            val anim = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
            txtContador.startAnimation(anim)

            // 4. LÓGICA DE RANGOS
            when {
                score >= 10000 -> {
                    txtRango.text = "RANGO: DEIDAD DEL MULTIVERSO 🌌"
                    txtRango.setTextColor(Color.parseColor("#FFD700"))
                }
                score >= 8000 -> {
                    txtRango.text = "RANGO: ENTIDAD CÓSMICA ✨"
                    txtRango.setTextColor(Color.parseColor("#E0B0FF"))
                }
                score >= 5000 -> {
                    txtRango.text = "RANGO: SEÑOR DEL TIEMPO ⏳"
                    txtRango.setTextColor(Color.parseColor("#00FFFF"))
                }
                score >= 2000 -> {
                    txtRango.text = "RANGO: EMPERADOR GALÁCTICO 👑"
                    txtRango.setTextColor(Color.parseColor("#FF00FF"))
                }
                score >= 1000 -> {
                    txtRango.text = "RANGO: LEYENDA INMORTAL 🏆"
                    txtRango.setTextColor(Color.parseColor("#C0C0C0"))
                }
                score >= 500 -> {
                    txtRango.text = "RANGO: PALADÍN DE FUEGO 🔥"
                    txtRango.setTextColor(Color.parseColor("#FF4500"))
                }
                score >= 300 -> {
                    txtRango.text = "RANGO: RECLUTA DE ÉLITE 👮"
                    txtRango.setTextColor(Color.parseColor("#4169E1"))
                }
                score >= 150 -> {
                    txtRango.text = "RANGO: LUCHADOR NATO 🥊"
                    txtRango.setTextColor(Color.parseColor("#FF6347"))
                }
                score >= 50 -> {
                    txtRango.text = "RANGO: APRENDIZ 📖"
                    txtRango.setTextColor(Color.parseColor("#ADFF2F"))
                }
                score >= 20 -> {
                    txtRango.text = "RANGO: INICIANTE 🔥"
                    txtRango.setTextColor(Color.parseColor("#FFA500"))
                }
                else -> {
                    txtRango.text = "RANGO: NOVATO 🌱"
                    txtRango.setTextColor(Color.parseColor("#00FFCC"))
                }
            }
        }
    }

    // --- ESTA ES LA FUNCIÓN QUE VA FUERA DEL ONCREATE ---
    private fun animarToqueLegendario(view: View) {
        view.clearAnimation()

        val duracionTotal = 300L

        // Animación X
        val animXEncoger = ObjectAnimator.ofFloat(view, View.SCALE_X, 1.0f, 0.9f).apply {
            duration = duracionTotal / 3
        }
        val animXRebotar = ObjectAnimator.ofFloat(view, View.SCALE_X, 0.9f, 1.15f, 1.0f).apply {
            duration = (duracionTotal * 2) / 3
            interpolator = OvershootInterpolator(3.0f)
        }

        // Animación Y
        val animYEncoger = ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f, 0.9f).apply {
            duration = duracionTotal / 3
        }
        val animYRebotar = ObjectAnimator.ofFloat(view, View.SCALE_Y, 0.9f, 1.15f, 1.0f).apply {
            duration = (duracionTotal * 2) / 3
            interpolator = OvershootInterpolator(3.0f)
        }

        val setEncoger = AnimatorSet().apply { playTogether(animXEncoger, animYEncoger) }
        val setRebotar = AnimatorSet().apply { playTogether(animXRebotar, animYRebotar) }

        AnimatorSet().apply {
            playSequentially(setEncoger, setRebotar)
            start()
        }
    }
}