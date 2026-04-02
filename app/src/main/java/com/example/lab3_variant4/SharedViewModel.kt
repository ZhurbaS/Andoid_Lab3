package com.example.lab3_variant4

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import java.io.File

class SharedViewModel(application: Application) : AndroidViewModel(application) {

    private val _selectedLanguage = MutableLiveData<String>()
    val selectedLanguage: LiveData<String> = _selectedLanguage

    private val fileName = "lab3_history.txt"

    fun selectLanguage(language: String) {
        _selectedLanguage.value = language
        saveToFile(language)
    }

    fun clearData() {
        _selectedLanguage.value = ""
    }

    private fun saveToFile(data: String) {
        val context = getApplication<Application>().applicationContext
        context.openFileOutput(fileName, Context.MODE_APPEND).use { stream ->
            val text = "$data\n"
            stream.write(text.toByteArray())
        }
    }

    fun getHistory(): String {
        val context = getApplication<Application>().applicationContext
        val file = File(context.filesDir, fileName)

        return if (file.exists()) {
            context.openFileInput(fileName).bufferedReader().use { it.readText() }
        } else {
            "Історія порожня"
        }
    }

    fun clearHistory() {
        val context = getApplication<Application>().applicationContext
        val file = File(context.filesDir, fileName)
        if (file.exists()) {
            file.delete()
        }
    }
}