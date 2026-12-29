package pt.uptomar.dam2026.nomeutempo.ui.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import pt.uptomar.dam2026.nomeutempo.databinding.ActivitySobreBinding

class SobreActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySobreBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySobreBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnVoltarSobre.setOnClickListener {
            finish()
        }
    }
}
