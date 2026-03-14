package com.ThomasMaggi.banking_api.controller;

import com.ThomasMaggi.banking_api.dto.UserDTO;
import com.ThomasMaggi.banking_api.entity.User;
import com.ThomasMaggi.banking_api.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //Clase maneja peticiones HTTP
@RequestMapping("/api/users") //Define la ruta base del controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping //Responde a peticiones POST
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody User user) { //@RequestBody Recibe un JSON en el cuerpo de la petición
        return ResponseEntity.ok(userService.createUser(user));
    }

    @GetMapping //Responde a peticiones GET
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) { //@PathVariable Captura el {id} de la URL
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
