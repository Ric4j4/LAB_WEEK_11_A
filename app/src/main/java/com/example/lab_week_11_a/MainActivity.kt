package com.example.lab_week_11_a

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val settingsStore = (application as SettingsApplication).settingsStore

        val settingsViewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return SettingsViewModel(settingsStore) as T
            }
        })[SettingsViewModel::class.java]

        val textView = findViewById<TextView>(R.id.activity_main_text_view)
        val editText = findViewById<EditText>(R.id.activity_main_edit_text)
        val button = findViewById<Button>(R.id.activity_main_button)

        settingsViewModel.textLiveData.observe(this) { text ->
            textView.text = text
        }

        button.setOnClickListener {
            val newText = editText.text.toString()
            lifecycleScope.launch {
                settingsViewModel.saveText(newText)
            }
        }
    }
}
