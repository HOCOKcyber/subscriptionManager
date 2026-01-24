package com.hocok.subscriptionmanager.domain.model

import android.graphics.Color
import com.hocok.subscriptionmanager.R


sealed class SubscriptionIcon(val id: Int){
    data class StandardIcon(private val _id: Int, val resId: Int): SubscriptionIcon(_id)
    data class GenerateIcon(private val _id: Int, val letter: Char, val background: Int): SubscriptionIcon(_id)

    companion object{
//      Базовые доступные иконки
        val availableIcons = mapOf(
            "money".toRegexWithIgnoreCase() to R.drawable.money,
            "vk".toRegexWithIgnoreCase() to R.drawable.icon_vk,
            "xbox".toRegexWithIgnoreCase() to R.drawable.icon_xbox,
            "youtube".toRegexWithIgnoreCase() to R.drawable.icon_youtube,
            "spotify".toRegexWithIgnoreCase() to R.drawable.icon_spotify,
            "yandex".toRegexWithIgnoreCase() to R.drawable.icon_yandex_music
        )

//      Доступные для генерации иконок цвета
        val availableColors = listOf<Int>(
            Color.RED, Color.YELLOW, Color.GREEN, Color.BLUE, Color.MAGENTA
        )
    }
}

/**
 * Делает из строки Regex, чтобы искать вхождение этой подстроки в другой строке
 * */
fun String.toRegexWithIgnoreCase() = Regex(".*$this.*", RegexOption.IGNORE_CASE)
