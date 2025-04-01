package `in`.iotkiit.nexterdayevents.view.util

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import `in`.iotkiit.nexterdayevents.data.model.Country
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

suspend fun loadCountryList(context: Context): List<Country> {
    return withContext(Dispatchers.IO) { // Perform I/O operations on a background thread
        val jsonString = context.assets.open("countries.json").bufferedReader().use { it.readText() }
        val gson = Gson()
        val type = object : TypeToken<List<Country>>() {}.type
        gson.fromJson(jsonString, type)
    }
}

//abc