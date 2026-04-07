package com.github.shvetsovaTatyana.vkEducation.appDetails.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "app_details")
data class AppDetailsEntity(
    @PrimaryKey val id: String,
    val name: String,
    val developer: String,
    val category: String,
    val ageRating: Int,
    val size: Float,
    val iconUrl: String,
    val screenshotUrlList: String,
    val description: String,
    val lastUpdated: Long = System.currentTimeMillis(),
    val isInWishlist: Boolean = false,
)
