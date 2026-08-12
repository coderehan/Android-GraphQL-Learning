package com.rehan.androidgraphqllearning.domain.model

data class Country(
    val code: String,
    val name: String,
    val emoji: String,
    val capital: String?
)