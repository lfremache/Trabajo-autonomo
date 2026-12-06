package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.model.Users
import com.example.proyecto_tercer_semestre_backend.repository.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
open class UsersService {
    @Autowired
    open lateinit var usersRepository: UsersRepository

    fun list(): List<Users> {
        return usersRepository.findAll()
    }

    fun save(users: Users): Users {
        return usersRepository.save(users)
    }

    fun update(users: Users): Users {
        try {
            usersRepository.findById(users.id!!).orElse(null)
                ?: throw Exception("id no existe")
            return usersRepository.save(users)
        } catch (ex: Exception) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, ex.message)
        }
    }

    fun updateData(users: Users): Users {
        try {
            val response = usersRepository.findById(users.id!!).orElse(null)
                ?: throw Exception("ID no existe")
            response.apply {
                fullname = users.fullname
            }
            return usersRepository.save(response)
        } catch (ex: Exception) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, ex.message)
        }
    }

    fun remove(id: Int): Users {
        try {
            val entity = usersRepository.findById(id).orElse(null)
                ?: throw Exception("ID no existe")
            usersRepository.deleteById(id)
            return entity
        } catch (ex: Exception) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, ex.message)
        }
    }
}
