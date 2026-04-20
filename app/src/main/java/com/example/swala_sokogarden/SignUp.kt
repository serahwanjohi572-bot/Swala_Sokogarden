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

class SignUp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // finding views by id
        val username = findViewById<EditText>(R.id.User_name)
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.Pass_word)
        val phone = findViewById<EditText>(R.id.Phone)
        val signupbtn = findViewById<Button>(R.id.signup)
        val signin_account = findViewById<TextView>(R.id.account)
        // set on click listener
        signin_account.setOnClickListener {
            val intent = Intent(applicationContext, SignIn::class.java)
            startActivity(intent)
        }
        // button--- api helper
        signupbtn.setOnClickListener {
            val api ="https://serahswala.alwaysdata.net/api/signup"
            val data = RequestParams()
            data.put("username",username.text.toString())
            data.put("email",email.text.toString())
            data.put("password",password.text.toString())
            data.put("phone",phone.text.toString())
            // access api helper
            val apiHelper = ApiHelper(this)
            // send the api and the params to the api helper
            apiHelper.post(api,data)
        }
    }
}