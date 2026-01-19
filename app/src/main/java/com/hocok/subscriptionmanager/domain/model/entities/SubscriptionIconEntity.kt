package com.hocok.subscriptionmanager.domain.model.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = SubscriptionEntity::class,
            parentColumns = ["id"],
            childColumns = ["subscriptionId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("subscriptionId", unique = true)]
)
data class SubscriptionIconEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val subscriptionId: Int = 0,
    val type: IconType = IconType.STANDARD,
    //    Если иконка есть в res
    val resId: Int? = null,
    //    Если будем создавать иконку
    val letter: String? = null,
    val background: Int? = null,
){
    companion object{
        enum class IconType{
            STANDARD,
            GENERATE,
        }
    }
}