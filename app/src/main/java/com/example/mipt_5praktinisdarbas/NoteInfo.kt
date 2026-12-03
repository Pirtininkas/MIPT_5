package com.example.mipt_5praktinisdarbas
import kotlinx.serialization.Serializable

@Serializable
data class NoteInfo (
    val name: String,
    val content: String
)