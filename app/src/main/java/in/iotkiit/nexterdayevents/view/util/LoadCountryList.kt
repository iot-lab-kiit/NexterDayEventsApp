package `in`.iotkiit.nexterdayevents.view.util

import android.content.Context


import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import `in`.iotkiit.nexterdayevents.data.model.Country


fun loadCountryList(context: Context): List<Country> {
    val jsonString = context.assets.open("countries.json").bufferedReader().use { it.readText() }
    val gson = Gson()
    val type = object : TypeToken<List<Country>>() {}.type
    return gson.fromJson(jsonString, type)
}
