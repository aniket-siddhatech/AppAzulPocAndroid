package com.example.pocapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ResponseActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_response)

        val transaction = intent.getStringExtra("Transaction")

        if (transaction != null) {
            // Do something with the received data
            Toast.makeText(this, transaction, Toast.LENGTH_SHORT).show()
            Log.d("TargetActivity", "Received data: $transaction")
        } else {
            Log.d("TargetActivity", "No data received")
        }
    }
}