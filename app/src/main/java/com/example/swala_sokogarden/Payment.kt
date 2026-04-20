package com.example.swala_sokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams
import cz.msebera.android.httpclient.util.TextUtils

class Payment : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // step 1: retrieve Extras data from the intents
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost",0)
        val photo = intent.getStringExtra("photo")
        //find views by id
        val txtName: TextView = findViewById(R.id.txtProductName)
        val txtCost : TextView = findViewById(R.id.txtProductCost)
        val imgProduct: ImageView = findViewById(R.id.imgProductPayment)
        val btnPay: Button = findViewById(R.id.pay)
        val edtPhone: EditText = findViewById(R.id.phone)
        // step3: update the ui with data
        txtName.text = name
        txtCost.text ="KSH $cost"
        // step4: load the image using glide
        val imageUrl = "https://malombeswala.alwaysdata.net/static/images/$photo"
        Glide.with(this)
            .load(imageUrl)
            .placeholder(R.drawable.ic_launcher_background)
            .into(imgProduct)
        // step5: set on click listener to the btn/logic
        btnPay.setOnClickListener {
            // set the end point
            val api ="http://malombeswala.alwaysdata.net/api/mpesa_payment"
            // retrieve the value of the phone number from the edit text
            val phone = edtPhone.text.toString().trim()
            // create data object
            val data = RequestParams()
            data.put("amount",cost) // the cost is from the data extracted from the intent
            data.put("phone",phone) // data is extracted from the edit text
            // access the api helper
            val helper = ApiHelper(this)
            helper.post(api,data)


        }
    }
}