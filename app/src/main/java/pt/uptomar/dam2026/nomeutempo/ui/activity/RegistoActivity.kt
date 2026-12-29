package pt.uptomar.dam2026.nomeutempo.ui.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONObject
import pt.uptomar.dam2026.nomeutempo.R
import pt.uptomar.dam2026.nomeutempo.databinding.ActivityRegistoBinding
import pt.uptomar.dam2026.nomeutempo.modelo.Token
import pt.uptomar.dam2026.nomeutempo.retrofit.RetrofitInitializer
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegistoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegistar.setOnClickListener {
            fazerRegisto()
        }

        binding.btnVoltar.setOnClickListener {
            finish()
        }
    }

    private fun fazerRegisto() {
        val username = binding.etUsername.text.toString()
        val password = binding.etPassword.text.toString()
        val confirmarPassword = binding.etConfirmarPassword.text.toString()

        if (username.isEmpty() || password.isEmpty() || confirmarPassword.isEmpty()) {
            Toast.makeText(this, "Preenche todos os campos", Toast.LENGTH_SHORT).show()
            return
        }

        if (password != confirmarPassword) {
            Toast.makeText(this, R.string.passwords_nao_coincidem, Toast.LENGTH_SHORT).show()
            return
        }

        val call = RetrofitInitializer().localService().registar(username, password)
        call.enqueue(object : Callback<Token> {
            override fun onResponse(call: Call<Token>, response: Response<Token>) {
                if (response.isSuccessful && response.body()?.token != null) {
                    guardarToken(response.body()!!.token!!)
                    irParaEcraPrincipal()
                } else {
                    // O servidor devolve uma mensagem de erro específica (ex.: "Username já existe"),
                    val mensagemErro = response.errorBody()?.string()?.let {
                        try {
                            JSONObject(it).optString("erro", getString(R.string.erro_generico_registo))
                        } catch (e: Exception) {
                            getString(R.string.erro_generico_registo)
                        }
                    } ?: getString(R.string.erro_generico_registo)
                    Toast.makeText(this@RegistoActivity, mensagemErro, Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<Token>, t: Throwable) {
                Toast.makeText(this@RegistoActivity, "Sem ligação ao servidor. Tenta novamente.", Toast.LENGTH_LONG).show()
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
