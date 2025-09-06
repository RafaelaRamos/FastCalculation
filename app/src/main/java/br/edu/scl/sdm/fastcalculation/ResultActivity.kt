package br.edu.scl.sdm.fastcalculation

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.scl.sdm.fastcalculation.databinding.ActivityGameBinding
import br.edu.scl.sdm.fastcalculation.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity(){
    private val activityResultBinding: ActivityResultBinding by lazy {
        ActivityResultBinding.inflate(layoutInflater)
    }
    private lateinit var settings: Settings
    private lateinit var result: String
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(activityResultBinding.root)
        setSupportActionBar(activityResultBinding.gameTbIn.gameTb)
        supportActionBar?.apply {
            title = getString(R.string.app_name)
            subtitle = getString(R.string.game)
        }
        settings = intent.getParcelableExtra<Settings>(Extras.EXTRA_SETTINGS) ?: Settings()
        result = intent.getStringExtra(Extras.EXTRA_RESULT) ?: ""
        activityResultBinding.resultTv.text = result

        activityResultBinding.restartBt.setOnClickListener {
            val gameActivityIntent = Intent(this@ResultActivity,GameActivity::class.java)
            gameActivityIntent.putExtra(Extras.EXTRA_SETTINGS,settings)
            gameActivityIntent.putExtra(Extras.EXTRA_RESTART,true)
            startActivity(gameActivityIntent)
            finish()
        }


    }



}
