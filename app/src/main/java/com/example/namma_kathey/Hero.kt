package com.example.namma_kathey

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val answer: String
) : Serializable

data class Hero(
    val id: Int,
    val district: String,
    @SerializedName("name_en") val name_en: String,
    @SerializedName("name_kn") val name_kn: String,
    @SerializedName("story_en") val story_en: String,
    @SerializedName("story_kn") val story_kn: String,
    @SerializedName("image_name") val image_name: String,
    val quiz: List<QuizQuestion>,
    val latitude: Double,
    val longitude: Double
) : Serializable

data class HeroList(
    @SerializedName("heroes") val heroes: List<Hero>
) : Serializable
