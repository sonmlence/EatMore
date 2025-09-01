package com.example.pizza

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var etUsername: EditText? = null
    private var etPassword: EditText? = null
    private var btnLogin: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // теперь используем xml

        etUsername = findViewById<EditText>(R.id.etUsername)
        etPassword = findViewById<EditText>(R.id.etPassword)
        btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin!!.setOnClickListener(View.OnClickListener { v: View? ->
            val username = etUsername!!.getText().toString().trim { it <= ' ' }
            val password = etPassword!!.getText().toString().trim { it <= ' ' }
            if (username == "admin" && password == "admin") {
                // переход на MainActivity2
                val intent = Intent(this@MainActivity, MainActivity2::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this@MainActivity, "Неверный логин или пароль", Toast.LENGTH_SHORT)
                    .show()
            }
        })
    }
}
