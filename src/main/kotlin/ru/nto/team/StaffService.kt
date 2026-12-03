package ru.nto.team

import org.springframework.stereotype.Service

@Service
class StaffService(private val staffRepository: StaffRepository) {

     fun Staff.toDTO() = ProfileDto(fullName)

    fun profile(code: String): ProfileDto {
        val isValid = code.length == 4 && code.all { ch -> ch in 'A'..'Z' || ch in 'a'..'z' || ch in '0'..'9' }
            if(!isValid) {
                throw ApiException(400, "Invalid code format")
            }
            val staff = staffRepository.findByCode(code) ?: throw ApiException(401,"Unauthorized")
            return staff.toDTO();
    }
}
