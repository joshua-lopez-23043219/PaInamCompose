package com.example.pa_inam.network

import com.example.pa_inam.network.GroupDto
import retrofit2.http.GET
import retrofit2.http.Query


interface ReportesApi {

    // --- GRUPOS ---

    @GET("/groups/Groups/listar-grupos/")
    suspend fun getGrupos(): List<GroupDto>

    @GET("/groups/Groups/buscar-por-codigo/")
    suspend fun getGrupoByCode(
        @Query("codigo") codigo: String
    ): GroupDto



    // -------- MAESTROS --------
    @GET("teachers/listar-maestros/")
    suspend fun getMaestros(): List<TeacherDto>

    @GET("teachers/buscar-por-codigo/")
    suspend fun getMaestroByCode(
        @Query("codigo") codigo: String
    ): TeacherDto

    // -------- ESTUDIANTES --------
    @GET("students/listar-estudiantes/")
    suspend fun getEstudiantes(): List<StudentDto>

    @GET("students/buscar-por-codigo/")
    suspend fun getEstudianteByCode(
        @Query("codigo") codigo: String
    ): StudentDto

    // -------- MATRÍCULAS --------
    @GET("registrations/listar-matriculas/")
    suspend fun getMatriculas(): List<RegistrationReportDto>

    @GET("registrations/buscar-por-codigo/")
    suspend fun getMatriculaByCode(
        @Query("codigo") codigo: String
    ): RegistrationReportDto

    // -------- NOTAS --------
    // listado general de notas (por ahora todas)
    @GET("notes/listar-notas/")
    suspend fun getNotas(): List<NoteReportDto>

    // buscar notas por código de matrícula
    @GET("notes/buscar-por-matricula/")
    suspend fun getNotasByRegistrationCode(
        @Query("codigo_matricula") codigoMatricula: String
    ): List<NoteReportDto>


}