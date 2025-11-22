package com.example.pa_inam.network

data class GroupDto(
    val code_group: String,
    val level_group: String?,
    val section_group: String?,
    val amount_group: Int?
)

data class TeacherDto(
    val code_teacher: String,
    val name_teacher: String,
    val surname_teacher: String,
    val phone_teacher: String?,
    val email_teacher: String?,
    val address_teacher: String?,
    val area_teacher: String?
)

data class StudentDto(
    val code_student: String,
    val name_student: String,
    val surname_student: String,
    val birthday_student: String?, // o Date en backend, aquí String
    val phone_student: String?,
    val email_student: String?
)

data class RegistrationReportDto(
    val code_registration: String,
    val date_registration: String?,
    val mode_registration: String?,
    val level_registration: String?,
    val student_code: String?,
    val student_name: String?,
    val group_code: String?,
    val group_level: String?,
    val group_section: String?,
    val tutor_name: String?,
    val tutor_surname: String?
)

data class NoteReportDto(
    val code_registration: String,     // matrícula
    val student_name: String?,
    val group_code: String?,
    val subject_name: String?,
    val first_partial: Int?,
    val second_partial: Int?,
    val first_semester: Int?,
    val third_partial: Int?,
    val quarter_partial: Int?,
    val second_semester: Int?,
    val final_grade: Int?
)