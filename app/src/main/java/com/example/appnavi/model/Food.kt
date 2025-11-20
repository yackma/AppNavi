package com.example.appnavi.model

import android.health.connect.MedicalResourceId
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Food(
    @StringRes val stringResourceId: Int,
    @DrawableRes val imageResourceId: Int
)