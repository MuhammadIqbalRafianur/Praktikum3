package com.example.praktikum2

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

class TugasActivity : AppCompatActivity() {

    private lateinit var imgLampu: ImageView
    private lateinit var btnLampu: Button
    private lateinit var radioGroup: RadioGroup

    private lateinit var rbPutih: RadioButton
    private lateinit var rbKuning: RadioButton
    private lateinit var rbBiru: RadioButton

    private var statusLampu = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_tugas1)

        imgLampu = findViewById(R.id.imgLampu)
        btnLampu = findViewById(R.id.btnLampu)
        radioGroup = findViewById(R.id.radioGroup)

        rbPutih = findViewById(R.id.rbPutih)
        rbKuning = findViewById(R.id.rbKuning)
        rbBiru = findViewById(R.id.rbBiru)

        // Tombol ON OFF
        btnLampu.setOnClickListener {

            if (!statusLampu) {

                statusLampu = true

                btnLampu.text = "TURN OFF"

                imgLampu.setImageResource(R.drawable.lamp_white)

            } else {

                statusLampu = false

                btnLampu.text = "TURN ON"

                imgLampu.setImageResource(R.drawable.lamp_off)

                radioGroup.clearCheck()
            }
        }

        // Lampu Putih
        rbPutih.setOnClickListener {

            if (statusLampu) {

                imgLampu.setImageResource(R.drawable.lamp_white)
            }
        }

        // Lampu Kuning
        rbKuning.setOnClickListener {

            if (statusLampu) {

                imgLampu.setImageResource(R.drawable.lamp_yellow)
            }
        }

        // Lampu Biru
        rbBiru.setOnClickListener {

            if (statusLampu) {

                imgLampu.setImageResource(R.drawable.lamp_blue)
            }
        }
    }
}