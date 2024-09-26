package com.example.courses.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Course(
    @StringRes val topic: Int,
    val courseNumber: Int,
    @DrawableRes val imageResource: Int
)
