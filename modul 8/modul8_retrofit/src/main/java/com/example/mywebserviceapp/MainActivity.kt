package com.example.mywebserviceapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val etName = findViewById<EditText>(R.id.etName)
        val tv = findViewById<TextView>(R.id.tvResponse)

        val api = Retrofit.Builder()
            .baseUrl("http://10.0.2.2:3000/") // HP asli: ganti dengan IP laptop
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)

        fun handle(call: Call<ApiResponse>, onOk: (ApiResponse?) -> Unit) {
            call.enqueue(object : Callback<ApiResponse> {
                override fun onResponse(call: Call<ApiResponse>, response: Response<ApiResponse>) {
                    if (response.isSuccessful) onOk(response.body())
                    else tv.text = "Error: ${response.code()}"
                }
                override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
                    tv.text = "Failure: ${t.message}"
                }
            })
        }

        findViewById<Button>(R.id.btnSendData).setOnClickListener {
            val name = etName.text.toString().trim()
            if (name.isEmpty()) tv.text = "Nama tidak boleh kosong"
            else handle(api.sendData(PostRequest(name))) {
                tv.text = it?.message
                etName.text.clear()
            }
        }
        findViewById<Button>(R.id.btnFetchData).setOnClickListener {
            handle(api.getData()) {
                tv.text = "${it?.message}\nData: ${it?.data?.joinToString().orEmpty()}"
            }
        }
    }
}
