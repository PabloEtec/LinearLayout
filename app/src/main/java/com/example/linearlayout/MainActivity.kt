package com.example.linearlayout

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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

        val emailEditText = findViewById<EditText>(R.id.editTextEmail)
        val senhaEditText = findViewById<EditText>(R.id.editTextSenha)
        val btnLogar = findViewById<Button>(R.id.buttonLogin)
        val btnCadastrar = findViewById<Button>(R.id.buttonCadastro)

        btnLogar.setOnClickListener {
            if (emailEditText.text.toString() == "email@gmail.com" && senhaEditText.text.toString() == "123") {
                val intent = Intent(this, SegurosActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Email ou senha incorretos.", Toast.LENGTH_SHORT).show()
            }
        }

        btnCadastrar.setOnClickListener {
            val x = Intent(this,CadastroActivity::class.java)
            startActivity(x)
        }
    }
}