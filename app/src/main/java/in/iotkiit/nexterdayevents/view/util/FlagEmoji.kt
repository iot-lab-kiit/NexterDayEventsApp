package `in`.iotkiit.nexterdayevents.view.util

fun String.toFlagEmoji(): String {
    if (this.length != 2) return this // Ensure the input is a valid ISO country code
    val countryCodeCaps = this.uppercase()
    val firstLetter = Character.codePointAt(countryCodeCaps, 0) - 0x41 + 0x1F1E6
    val secondLetter = Character.codePointAt(countryCodeCaps, 1) - 0x41 + 0x1F1E6
    return String(Character.toChars(firstLetter)) + String(Character.toChars(secondLetter))
}
