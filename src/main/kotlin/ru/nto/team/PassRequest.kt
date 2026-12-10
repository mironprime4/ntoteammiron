package ru.nto.team

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToMany
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToOne
import jakarta.persistence.Table
import java.time.LocalDateTime

// TODO: JPA entity for pass_request, including a staff association and generated Long ID.
// No @Entity yet: the unfinished model must not prevent application startup.
@Entity
@Table(name="pass_request")
class PassRequest(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="host_id", nullable = false)
    var host: Staff,

    @Column(name = "full_name", nullable = false)
    var fullName: String,
    @Column(nullable = false)
    var phone: String,
    var organization: String?,
    @Column(nullable = false)
    var purpose: String,
    @Column(name = "valid_from", nullable = false)
    var validFrom: LocalDateTime,
    @Column(name = "valid_to", nullable = false)
    var validTo: LocalDateTime,
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    var status: RequestStatus,
    var comment: String?,
    @Column(name="created_at", nullable = false)
    var createdAt: LocalDateTime,
    @Column(name="updated_at", nullable = false)
    var updatedAt: LocalDateTime,
)
