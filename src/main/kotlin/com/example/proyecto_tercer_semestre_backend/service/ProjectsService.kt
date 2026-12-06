package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.model.Project
import com.example.proyecto_tercer_semestre_backend.repository.ProjectRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
open class ProjectsService {
    @Autowired
    open lateinit var projectRepository: ProjectRepository

    fun list(): List<Project> {
        return projectRepository.findAll()
    }

    fun save(project: Project): Project {
        return projectRepository.save(project)
    }

    fun update(project: Project): Project {
        try {
            projectRepository.findById(project.id!!).orElse(null)
                ?: throw Exception("id no existe")
            return projectRepository.save(project)
        } catch (ex: Exception) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, ex.message)
        }
    }

    fun updateData(project: Project): Project {
        try {
            val response = projectRepository.findById(project.id!!).orElse(null)
                ?: throw Exception("ID no existe")
            response.apply {
                title = project.title
                estimate = project.estimate
                description = project.description
                estimatedTime = project.estimatedTime
                workLevel = project.workLevel
                typeWork = project.typeWork
            }
            return projectRepository.save(response)
        } catch (ex: Exception) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, ex.message)
        }
    }

    fun remove(id: Int): Project {
        try {
            val entity = projectRepository.findById(id).orElse(null)
                ?: throw Exception("ID no existe")
            projectRepository.deleteById(id)
            return entity
        } catch (ex: Exception) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, ex.message)
        }
    }
}
