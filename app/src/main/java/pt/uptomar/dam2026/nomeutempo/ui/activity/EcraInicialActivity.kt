package pt.uptomar.dam2026.nomeutempo.ui.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import pt.uptomar.dam2026.nomeutempo.R
import pt.uptomar.dam2026.nomeutempo.databinding.ActivityEcraInicialBinding

class EcraInicialActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEcraInicialBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEcraInicialBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnIniciarSessao.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        binding.btnRegistar.setOnClickListener {
            Toast.makeText(this, R.string.registo_em_desenvolvimento, Toast.LENGTH_SHORT).show()
        }

        binding.btnSobre.setOnClickListener {
            startActivity(Intent(this, SobreActivity::class.java))
        }
    }
}
