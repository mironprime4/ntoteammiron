package ru.nto.team

import com.fasterxml.jackson.annotation.JsonFormat
import java.time.LocalDate
import java.time.LocalDateTime

// TODO: implement the exact response DTOs from specification §5.5 (Long IDs, null fields, dates).
data class ProfileDto(val name: String)
data class RequestListDto(
    val id: Long,
    val fullName: String,
    @field:JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    val validFrom: LocalDateTime,
    @field:JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    val validTo: LocalDateTime,
    val status: RequestStatus
)
data class RequestDetailsDto(
    val id: Long,
    val fullName: String,
    val phone: String,
    val organization: String?,
    val purpose: String,
    @field:JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    val validFrom: LocalDateTime,
    @field:JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    val validTo: LocalDateTime,
    val status: RequestStatus,
    val comment: String?,
    @field:JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    val createdAt: LocalDateTime,
    @field:JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    val updatedAt: LocalDateTime
)
