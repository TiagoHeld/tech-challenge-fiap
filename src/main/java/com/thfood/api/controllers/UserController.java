package com.thfood.api.controllers;


import com.thfood.api.models.UserModel;
import com.thfood.api.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {

    final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserModel>> getAllUsers() {
        List<UserModel> userModels = userService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(userModels);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<Object> getOndeUser(@PathVariable(value = "userId") Long userId) {
        Optional<UserModel> optionalUserModel = userService.findById(userId);

        return ResponseEntity.status(HttpStatus.OK).body(optionalUserModel.get());
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Object> deleteUser(@PathVariable(value = "userId") Long userId) {
        userService.delete(userService.findById(userId).get());
        return ResponseEntity.status(HttpStatus.OK).body("User deleted successfully");
    }


}
