package com.example.ai_server.service

import com.example.ai_server.dto.ReportRequest
import com.example.ai_server.dto.ReportResponse
import com.example.ai_server.entity.ReportEntity
import com.example.ai_server.repository.ReportRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ReportService(
    private val reportRepository: ReportRepository,
) {
    @Transactional
    open fun report(
        reportRequest: ReportRequest
    ): ReportResponse {
        return ReportResponse(reportRepository.save(ReportEntity(reportRequest)))
    }
}