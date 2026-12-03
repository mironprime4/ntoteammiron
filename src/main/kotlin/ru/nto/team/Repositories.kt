package ru.nto.team

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

// TODO: extend JpaRepository only after the corresponding JPA model is connected.
// These interfaces are intentionally not active Spring Data repositories yet.
@Repository
interface StaffRepository: JpaRepository<Staff, Long> {
    fun findByCode(code: String) : Staff?
}

@Repository
interface PassRequestRepository: JpaRepository<PassRequest, Long>{
    fun findByHost(host: Staff?) : PassRequest?
}
