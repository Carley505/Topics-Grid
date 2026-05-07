package com.example.topicsgrid.data

import com.example.topicsgrid.R
import com.example.topicsgrid.model.Topic

class DataStorage() {
    fun loadTopics(): List<Topic> {
        return listOf(
            Topic(
                imageResourceId = R.drawable.architecture,
                topicResourceId = R.string.architecture,
                subscribersNumberResourceId = R.string.architecture_sub
            ),
            Topic(
                imageResourceId = R.drawable.automotive,
                topicResourceId = R.string.automative,
                subscribersNumberResourceId = R.string.automative_sub
            ),
            Topic(
                imageResourceId = R.drawable.biology,
                topicResourceId = R.string.biology,
                subscribersNumberResourceId = R.string.biology_sub
            ),
            Topic(
                imageResourceId = R.drawable.business,
                topicResourceId = R.string.business,
                subscribersNumberResourceId = R.string.business_sub
            ),
            Topic(
                imageResourceId = R.drawable.crafts,
                topicResourceId = R.string.crafts,
                subscribersNumberResourceId = R.string.crafts_sub
            ),
            Topic(
                imageResourceId = R.drawable.culinary,
                topicResourceId = R.string.culinary,
                subscribersNumberResourceId = R.string.culinary_sub
            ),
            Topic(
                imageResourceId = R.drawable.design,
                topicResourceId = R.string.design,
                subscribersNumberResourceId = R.string.design_sub
            ),
            Topic(
                imageResourceId = R.drawable.drawing,
                topicResourceId = R.string.drawing,
                subscribersNumberResourceId = R.string.drawing_sub
            ),
            Topic(
                imageResourceId = R.drawable.ecology,
                topicResourceId = R.string.ecology,
                subscribersNumberResourceId = R.string.ecology_sub
            ),
            Topic(
                imageResourceId = R.drawable.engineering,
                topicResourceId = R.string.engineering,
                subscribersNumberResourceId = R.string.engineering_sub
            ),
            Topic(
                imageResourceId = R.drawable.fashion,
                topicResourceId = R.string.fashion,
                subscribersNumberResourceId = R.string.fashion_sub
            ),
            Topic(
                imageResourceId = R.drawable.film,
                topicResourceId = R.string.film,
                subscribersNumberResourceId = R.string.film_sub
            ),
            Topic(
                imageResourceId = R.drawable.finance,
                topicResourceId = R.string.finance,
                subscribersNumberResourceId = R.string.finance_sub
            ),
            Topic(
                imageResourceId = R.drawable.gaming,
                topicResourceId = R.string.gaming,
                subscribersNumberResourceId = R.string.gaming_sub
            ),
            Topic(
                imageResourceId = R.drawable.geology,
                topicResourceId = R.string.geology,
                subscribersNumberResourceId = R.string.geology_sub
            ),
            Topic(
                imageResourceId = R.drawable.history,
                topicResourceId = R.string.history,
                subscribersNumberResourceId = R.string.history_sub
            ),
            Topic(
                imageResourceId = R.drawable.journalism,
                topicResourceId = R.string.journalism,
                subscribersNumberResourceId = R.string.journalism_sub
            ),
            Topic(
                imageResourceId = R.drawable.law,
                topicResourceId = R.string.law,
                subscribersNumberResourceId = R.string.law_sub
            ),
            Topic(
                imageResourceId = R.drawable.lifestyle,
                topicResourceId = R.string.lifestyle,
                subscribersNumberResourceId = R.string.lifestyle_sub
            ),
            Topic(
                imageResourceId = R.drawable.music,
                topicResourceId = R.string.music,
                subscribersNumberResourceId = R.string.music_sub
            ),
            Topic(
                imageResourceId = R.drawable.painting,
                topicResourceId = R.string.painting,
                subscribersNumberResourceId = R.string.painting_sub
            ),
            Topic(
                imageResourceId = R.drawable.photography,
                topicResourceId = R.string.photography,
                subscribersNumberResourceId = R.string.photography_sub
            ),
            Topic(
                imageResourceId = R.drawable.physics,
                topicResourceId = R.string.physics,
                subscribersNumberResourceId = R.string.physics_sub
            ),
            Topic(
                imageResourceId = R.drawable.tech,
                topicResourceId = R.string.tech,
                subscribersNumberResourceId = R.string.tech_sub
            ),
        )
    }
}