package com.example.ai_server.dto

data class ReportRequest(
    val type: String,
    val address: String,
    val title: String,
    val content: String,
    val img: String,
    val phoneNo: String,
    val name: String,
    val email: String
)
