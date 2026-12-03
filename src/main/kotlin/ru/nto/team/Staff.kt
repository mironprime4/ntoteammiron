package ru.nto.team

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Table
import org.springframework.data.annotation.Id

// TODO: connect this class to staff using JPA; id is generated, code is unique.
@Entity
@Table(name="staff")
class Staff(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    @Column(name="code", unique = true)
    var code: String = "",
    @Column(name="fullName", unique = true)
    var fullName: String = ""
)
