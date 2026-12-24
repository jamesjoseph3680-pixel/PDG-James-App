package com.pdgjames.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class LisTravayActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lis_travay)

        db.collection("travay")
            .get()
            .addOnSuccessListener { result ->
                Toast.makeText(this, "Travay chaje: ${result.size()}", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Erè Firestore: ${e.message}", Toast.LENGTH_LONG).show()
            }

        findViewById<Button>(R.id.btnDetay).setOnClickListener {
            startActivity(Intent(this, DetayTravayActivity::class.java))
        }
    }
}
