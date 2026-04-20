package com.example.swala_sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignIn : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // find views by id
        val username = findViewById<EditText>(R.id.UserName)
        val password = findViewById<EditText>(R.id.password)
        val signIn = findViewById<Button>(R.id.signin)
        val account = findViewById<TextView>(R.id.account)

        // set on click listener
        account.setOnClickListener {
            val intent = Intent(applicationContext, SignUp::class.java)
            startActivity(intent)
        }
        // Button
        signIn.setOnClickListener {
        // api-endpoint
            val api = "https://serahswala.alwaysdata.net/api/signin"
            //add the text from edit text to request params; username and the password
            val data = RequestParams()
            data.put("username",username.text.toString())
            data.put("password",password.text.toString())
            //access api helper
            val apiHelper = ApiHelper(this)
            // send the api and the params (data) to the api helper
            apiHelper.post_login(api,data)
        }
    }
}