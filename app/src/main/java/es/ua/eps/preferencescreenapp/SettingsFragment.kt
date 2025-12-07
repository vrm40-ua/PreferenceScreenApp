package es.ua.eps.preferencescreenapp

import android.os.Bundle
import androidx.fragment.app.commit
import androidx.preference.Preference
import androidx.preference.PreferenceFragmentCompat
import androidx.preference.SeekBarPreference

class SettingsFragment : PreferenceFragmentCompat() {

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.root_preferences, rootKey)


        // Buscar la PreferenceScreen de "Formato Básico" por su clave
        val basicScreen: Preference? = findPreference("basic_format_screen")
        basicScreen?.setOnPreferenceClickListener {
            // Cuando se haga clic, reemplaza el fragmento actual por uno nuevo
            parentFragmentManager.commit {
                // El nuevo fragmento es una instancia de esta misma clase,
                // pero le pasamos la clave de la pantalla que debe mostrar.
                replace(R.id.settings_container, SettingsFragment().apply {
                    arguments = Bundle().apply {
                        putString(ARG_PREFERENCE_ROOT, "basic_format_screen")
                    }
                })
                // Añadir a la pila de "atrás" para poder volver
                addToBackStack(null)
            }
            true
        }

        // Buscar la PreferenceScreen de "Formato Avanzado" por su clave
        val advancedScreen: Preference? = findPreference("advanced_format_screen")
        advancedScreen?.setOnPreferenceClickListener {
            parentFragmentManager.commit {
                replace(R.id.settings_container, SettingsFragment().apply {
                    arguments = Bundle().apply {
                        putString(ARG_PREFERENCE_ROOT, "advanced_format_screen")
                    }
                })
                addToBackStack(null)
            }
            true
        }


        // Código para los SeekBar
        val alphaSeekBar: SeekBarPreference? = findPreference("alpha")
        alphaSeekBar?.apply {
            min = 0
            max = 100
        }

        val rotationSeekBar: SeekBarPreference? = findPreference("rotation")
        rotationSeekBar?.apply {
            min = 0
            max = 360
        }
    }
}
