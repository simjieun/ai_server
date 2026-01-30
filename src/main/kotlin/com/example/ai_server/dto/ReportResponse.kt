package com.example.ai_server.dto

import com.example.ai_server.entity.ReportEntity

data class ReportResponse(
    val id: Long,
    val type: String,
    val address: String,
    val title: String,
    val content: String,
    val img: String,
    val phoneNo: String,
    val name: String,
    val email: String
) {
    constructor(reportEntity: ReportEntity): this(
        id = reportEntity.id!!,
        type = reportEntity.type,
        address = reportEntity.address,
        title = reportEntity.title,
        content = reportEntity.content,
        img = reportEntity.img,
        phoneNo = reportEntity.phoneNo,
        name = reportEntity.name,
        email = reportEntity.email
    )
}
