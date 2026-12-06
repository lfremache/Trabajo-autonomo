package com.example.proyecto_tercer_semestre_backend.controller

import com.example.proyecto_tercer_semestre_backend.model.Users
import com.example.proyecto_tercer_semestre_backend.service.UsersService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/users")
@CrossOrigin(methods = [RequestMethod.GET, RequestMethod.POST, RequestMethod.PATCH, RequestMethod.PUT, RequestMethod.DELETE])
open class UsersController {
    @Autowired
    open lateinit var usersService: UsersService

    @GetMapping
    open fun list(): List<Users> {
        return usersService.list()
    }

    @PostMapping
    open fun save(@RequestBody users: Users): Users? {
        return usersService.save(users)
    }

    @PutMapping
    open fun update(@RequestBody users: Users): ResponseEntity<Users> {
        return ResponseEntity(usersService.update(users), HttpStatus.OK)
    }

    @PatchMapping
    open fun updateData(@RequestBody users: Users): ResponseEntity<Users> {
        return ResponseEntity(usersService.updateData(users), HttpStatus.OK)
    }

    @DeleteMapping("/{id}")
    open fun remove(@PathVariable id: Int): Users {
        return usersService.remove(id)
    }
}
