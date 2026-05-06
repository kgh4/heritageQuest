package com.tunisia.heritagequest.data.model

data class Category(
    val id: String,
    val name: String,
    val questionCount: Int,
    val isAvailable: Boolean = true
)

object Categories {
    val all = listOf(
        Category("roman", "Roman", 9, true),
        Category("islamic", "Islamic", 0, false),
        Category("punic", "Punic", 0, false),
        Category("modern", "Modern", 0, false),
        Category("nature", "Nature", 0, false),
        Category("cities", "Cities", 0, false)
    )
}
