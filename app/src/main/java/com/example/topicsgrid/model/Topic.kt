package com.example.topicsgrid.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.topicsgrid.R

data class Topic(
    @DrawableRes val imageResourceId: Int,
    @DrawableRes val iconResourceId: Int = R.drawable.ic_grain,
    @StringRes val topicResourceId: Int,
    @StringRes val subscribersNumberResourceId: Int
)
