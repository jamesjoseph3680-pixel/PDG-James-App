package com.pdgjames.app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetayTravayActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detay_travay)

        val tvTitre = findViewById<TextView>(R.id.tvTitre)
        val btnAplike = findViewById<Button>(R.id.btnAplike)

        tvTitre.text = "Detay Travay - PDG James"

        btnAplike.setOnClickListener {
            Toast.makeText(this, "Demann ou anrejistre!", Toast.LENGTH_SHORT).show()
        }
    }
}
