package com.example.ai_server.controller

import com.example.ai_server.dto.ReportRequest
import com.example.ai_server.dto.ReportResponse
import com.example.ai_server.service.ReportService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/report")
class ReportController(
    private val reportService: ReportService
) {

    @PostMapping
    fun report(
        @RequestBody reportRequest: ReportRequest
    ) : ReportResponse {
        return reportService.report(reportRequest)
    }
}