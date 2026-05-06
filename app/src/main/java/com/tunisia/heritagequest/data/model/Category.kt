package com.tunisia.heritagequest.data.model

data class Category(
    val id: String,
    val name: String,
    val questionCount: Int,
    val isAvailable: Boolean = true
)

object Categories {
    val all = listOf(
        Category("roman", "Roman Heritage", 12, true),
        Category("islamic", "Islamic Era", 0, false),
        Category("punic", "Punic Carthage", 0, false),
        Category("modern", "Modern History", 0, false),
        Category("nature", "Natural Sites", 0, false),
        Category("cities", "Historic Cities", 0, false)
    )
}
