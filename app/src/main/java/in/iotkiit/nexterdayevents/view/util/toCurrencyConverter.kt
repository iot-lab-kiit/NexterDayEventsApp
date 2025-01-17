package `in`.iotkiit.nexterdayevents.view.util

import java.text.NumberFormat
import java.util.Locale

fun Double.toCurrencyStringWithRupee(locale: Locale = Locale("en", "IN")): String {
    val currencyFormat = NumberFormat.getCurrencyInstance(locale)
    val formattedValue = currencyFormat.format(this)

    // Remove ".00" if the value is a whole number
    return if (this % 1 == 0.0) formattedValue.replace(Regex("\\.00$"), "") else formattedValue
}
