package com.example.nammaskill.model

data class Course(
    val id: Int,
    val title: String,
    val trade: String,
    val duration: String,
    val center: String,
    val eligibility: String,
    val jobGuarantee: Boolean
)
