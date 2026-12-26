package pt.uptomar.dam2026.nomeutempo.ui.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import pt.uptomar.dam2026.nomeutempo.R
import pt.uptomar.dam2026.nomeutempo.modelo.Token
import pt.uptomar.dam2026.nomeutempo.retrofit.RetrofitInitializer
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import androidx.appcompat.app.AlertDialog
import pt.uptomar.dam2026.nomeutempo.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)

        // Se já existe um token guardado, entra direto sem pedir login outra vez
        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        val tokenGuardado = prefs.getString("token", null)
        if (tokenGuardado != null) {
            irParaEcraPrincipal()
            return
        }

        binding.btnLogin.setOnClickListener {
            fazerLogin()
        }

        binding.btnVoltar.setOnClickListener {
            finish()
        }

        binding.tvEsqueciPassword.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle(R.string.esqueci_password)
                .setMessage(R.string.esqueci_password_mensagem)
                .setPositiveButton("OK", null)
                .show()
        }

    }

    private fun fazerLogin() {
        val username = binding.etUsername.text.toString()
        val password = binding.etPassword.text.toString()

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Preenche username e password", Toast.LENGTH_SHORT).show()
            return
        }

        val call = RetrofitInitializer().localService().login(username, password)
        call.enqueue(object : Callback<Token> {
            override fun onResponse(call: Call<Token>, response: Response<Token>) {
                // isSuccessful confirma que o servidor respondeu, depois verificamos se o body recebeu um token válido
                if (response.isSuccessful && response.body()?.token != null) {
                    guardarToken(response.body()!!.token!!)
                    irParaEcraPrincipal()
                } else {
                    Toast.makeText(this@LoginActivity, "Username ou password incorretos", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<Token>, t: Throwable) {
                Toast.makeText(this@LoginActivity, "Sem ligação ao servidor. Tenta novamente.", Toast.LENGTH_LONG).show()
            }
        })
    }

    private fun guardarToken(token: String) {
        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        prefs.edit().putString("token", token).apply()
    }

    private fun irParaEcraPrincipal() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}