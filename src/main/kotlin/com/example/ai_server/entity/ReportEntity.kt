package com.example.ai_server.entity

import com.example.ai_server.dto.ReportRequest
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Lob

@Entity
class ReportEntity (

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    @Column(nullable = false)
    val type: String,
    @Column(nullable = false)
    val address: String,
    @Column(nullable = false)
    val title: String,
    @Column(nullable = false)
    val content: String,
    @Lob
    @Column(nullable = false)
    val img: String,
    @Column(nullable = false)
    val phoneNo: String,
    @Column(nullable = false)
    val name: String,
    @Column(nullable = false)
    val email: String

) {
    constructor(reportRequest: ReportRequest): this(
        type = reportRequest.type,
        address = reportRequest.address,
        title = reportRequest.title,
        content = reportRequest.content,
        img = reportRequest.img,
        phoneNo = reportRequest.phoneNo,
        name = reportRequest.name,
        email = reportRequest.email
    )
}