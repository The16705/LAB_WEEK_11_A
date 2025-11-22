package com.example.lab_week_11_a

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModel

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Get the settings store from the application
        val settingsStore = (application as SettingsApplication).settingsStore

        // Create the view model instance with the settings store as the constructor parameter
        // To pass the settings store to the view model, we need to use a view model factory
        val settingsViewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return SettingsViewModel(settingsStore) as T
            }
        })[SettingsViewModel::class.java]

        // Observe the text live data
        settingsViewModel.textLiveData.observe(this) { text ->
            // Update the text view when the text live data changes
            findViewById<TextView>(R.id.activity_main_text_view).text = text
        }

        findViewById<Button>(R.id.activity_main_button).setOnClickListener {
            // Save the text when the button is clicked
            val inputText = findViewById<EditText>(R.id.activity_main_edit_text).text.toString()
            settingsViewModel.saveText(inputText)
        }
    }
}