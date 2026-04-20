package com.example.swala_sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import kotlin.math.sign

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val signIn = findViewById<Button>(R.id.signin)
        val signUp = findViewById<Button>(R.id.signup)
        val AboutUs = findViewById<Button>(R.id.About_Us)
        val progressbar = findViewById<ProgressBar>(R.id.progressbar)
        val recyclerview = findViewById<RecyclerView>(R.id.recyclerview)

        val url = "https://malombeswala.alwaysdata.net/api/get_product_details"

        val helper = ApiHelper(applicationContext)

        helper.loadProducts(url,recyclerview,progressbar)

        signIn.setOnClickListener {
            val intent = Intent ( applicationContext, SignIn::class.java)
            startActivity(intent)
        }
        signUp.setOnClickListener {
            val intent = Intent(applicationContext, SignUp::class.java)
            startActivity(intent)
        }
        AboutUs.setOnClickListener {
            val intent = Intent(applicationContext, About_us::class.java)
            startActivity(intent)
        }


    }
}