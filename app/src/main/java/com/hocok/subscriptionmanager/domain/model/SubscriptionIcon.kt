package com.hocok.subscriptionmanager.domain.model

import android.graphics.Color
import com.hocok.subscriptionmanager.R
import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionEntity
import com.hocok.subscriptionmanager.domain.model.entity.SubscriptionIconEntity
import kotlin.text.first


sealed class SubscriptionIcon(val id: Int){
    data class StandardIcon(private val _id: Int, val resId: Int): SubscriptionIcon(_id)
    data class GenerateIcon(private val _id: Int, val letter: Char, val background: Int): SubscriptionIcon(_id)

    companion object{
        val availableIcons = mapOf(
            "money" to R.drawable.money,
            "vk" to R.drawable.icon_vk,
            "xbox" to R.drawable.icon_xbox,
            "youtube" to R.drawable.icon_youtube,
            "spotify" to R.drawable.icon_spotify,
            "yandex" to R.drawable.icon_yandex_music
        )
        val availableColors = listOf<Int>(
            Color.RED, Color.YELLOW, Color.GREEN, Color.BLUE, Color.MAGENTA
        )
    }
}

fun SubscriptionIcon.toSubscriptionIconEntity() =
    when(this){
        is SubscriptionIcon.StandardIcon -> {
            SubscriptionIconEntity(
                id = id,
                type = SubscriptionIconEntity.Companion.IconType.STANDARD,
                resId = resId
            )
        }
        is SubscriptionIcon.GenerateIcon -> {
            SubscriptionIconEntity(
                id = id,
                type = SubscriptionIconEntity.Companion.IconType.GENERATE,
                letter = letter.toString(),
                background = background
            )
        }
    }
