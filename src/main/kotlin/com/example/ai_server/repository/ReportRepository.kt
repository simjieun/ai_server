package com.example.ai_server.repository

import com.example.ai_server.entity.ReportEntity
import org.springframework.data.repository.CrudRepository

interface ReportRepository : CrudRepository<ReportEntity, Long> {
}