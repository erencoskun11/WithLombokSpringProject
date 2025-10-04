package com.example.withlombokspringproject.controller;

import com.example.withlombokspringproject.model.User;
import com.example.withlombokspringproject.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET /api/users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getUserList();
    }

    // GET /api/users/{id}
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id) {
        List<User> list = userService.getUserList();
        if (id < 0 || id >= list.size()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(list.get(id));
    }

    // POST /api/users
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        userService.getUserList().add(user);
        int id = userService.getUserList().size() - 1;
        return ResponseEntity.created(URI.create("/api/users/" + id)).body(user);
    }

    // PUT /api/users/{id}
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable int id, @RequestBody User user) {
        List<User> list = userService.getUserList();
        if (id < 0 || id >= list.size()) {
            return ResponseEntity.notFound().build();
        }
        list.set(id, user);
        return ResponseEntity.ok(user);
    }

    // DELETE /api/users/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable int id) {
        List<User> list = userService.getUserList();
        if (id < 0 || id >= list.size()) {
            return ResponseEntity.notFound().build();
        }
        list.remove(id);
        return ResponseEntity.noContent().build();
    }
}
