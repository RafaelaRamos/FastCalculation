package br.edu.scl.sdm.fastcalculation

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.scl.sdm.fastcalculation.Extras.EXTRA_RESTART
import br.edu.scl.sdm.fastcalculation.Extras.EXTRA_SETTINGS
import br.edu.scl.sdm.fastcalculation.databinding.ActivityGameBinding
import br.edu.scl.sdm.fastcalculation.databinding.ActivitySettingsBinding

class GameActivity : AppCompatActivity(), OnPlayGame {
    private val activityGameBinding: ActivityGameBinding by lazy {
        ActivityGameBinding.inflate(layoutInflater)
    }
    private lateinit var settings: Settings
    private var restartGame: Boolean = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(activityGameBinding.root)
        setSupportActionBar(activityGameBinding.gameTbIn.gameTb)
        supportActionBar?.apply {
            title = getString(R.string.app_name)
            subtitle = getString(R.string.game)
        }
        settings = intent.getParcelableExtra<Settings>(EXTRA_SETTINGS) ?: Settings()
        restartGame = intent.getBooleanExtra(EXTRA_RESTART, false)
        if (restartGame) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.gameFl, GameFragment.newInstance(settings)).commit()
        } else {
            supportFragmentManager.beginTransaction()
                .replace(R.id.gameFl, WelcomeFragment.newInstance(settings)).commit()
        }

    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_game, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.restartGameMi -> {
                onPlayGame()
                true
            }

            R.id.exitMi -> {
                finish()
                true
            }

            else -> {
                false
            }
        }
    }

    override fun onPlayGame() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.gameFl, GameFragment.newInstance(settings)).commit()
    }

}