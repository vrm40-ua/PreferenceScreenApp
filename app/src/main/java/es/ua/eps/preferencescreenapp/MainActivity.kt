package es.ua.eps.preferencescreenapp

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.preference.PreferenceManager
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Configuración de la Toolbar y el Navigation Drawer
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = getString(R.string.title_activity_main)

        drawerLayout = findViewById(R.id.drawer_layout)
        val navigationView: NavigationView = findViewById(R.id.nav_view)
        navigationView.setNavigationItemSelectedListener(this)

        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Inicialización de vistas y listeners de MainActivity
        val editText: EditText = findViewById(R.id.editText)
        val previewTextView: TextView = findViewById(R.id.previewTextView)
        val previewButton: Button = findViewById(R.id.previewButton)
        val closeButton: Button = findViewById(R.id.closeButton)

        previewButton.setOnClickListener {
            applyPreferences(editText, previewTextView)
        }

        closeButton.setOnClickListener {
            finish()
        }
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.nav_main -> {
                // Ya estamos en Main, no hacemos nada
            }
            R.id.nav_settings -> {
                val intent = Intent(this, SettingsActivity::class.java)
                startActivity(intent)
            }
        }
        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }


    private fun applyPreferences(editText: EditText, previewTextView: TextView) {
        val sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this)
        previewTextView.text = editText.text.toString()
        // ... (el resto de tu lógica para aplicar preferencias es la misma) ...
        val textSize = sharedPreferences.getString("text_size", "24")?.toFloatOrNull() ?: 24f
        val textColor = sharedPreferences.getString("text_color", "#000000")
        val bgColor = sharedPreferences.getString("bg_color", "#FFFFFF")
        val isBold = sharedPreferences.getBoolean("bold_format", false)
        val isItalic = sharedPreferences.getBoolean("italic_format", false)
        previewTextView.textSize = textSize
        previewTextView.setTextColor(Color.parseColor(textColor))
        previewTextView.setBackgroundColor(Color.parseColor(bgColor))
        val typefaceStyle = when {
            isBold && isItalic -> Typeface.BOLD_ITALIC
            isBold -> Typeface.BOLD
            isItalic -> Typeface.ITALIC
            else -> Typeface.NORMAL
        }
        previewTextView.setTypeface(null, typefaceStyle)
        val alphaValue = sharedPreferences.getInt("alpha", 100) / 100f
        val rotationValue = sharedPreferences.getInt("rotation", 0).toFloat()
        previewTextView.alpha = alphaValue
        previewTextView.rotation = rotationValue
        previewTextView.visibility = View.VISIBLE
    }
}
