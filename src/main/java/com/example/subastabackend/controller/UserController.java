package com.example.subastabackend.controller;

import com.example.subastabackend.controller.dto.UserDto;
import com.example.subastabackend.controller.dto.UserParamsDto;
import com.example.subastabackend.controller.mapper.UserMapper;
import com.example.subastabackend.domain.User;
import com.example.subastabackend.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(value = "*")
@RequestMapping("api/v1.0/users")
@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> findById (@PathVariable(value = "id") Long id){
        return ResponseEntity.ok(userService.findById(id));
    }

    @GetMapping("/username")
    public ResponseEntity<Optional<User>> findByUserName (@RequestParam String userName){
        return ResponseEntity.ok(userService.findByUserName(userName));
    }

    @PostMapping
    public ResponseEntity<User> saveUser (@RequestBody UserParamsDto userParamsDto){
        return new ResponseEntity<>(userService.saveUser(UserMapper.toDomain(userParamsDto)), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public void deleteByIdUser (@PathVariable Long id){
        userService.deleteByIdUser(id);
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> findAllUser(){
        return ResponseEntity.ok(UserMapper.map(userService.findAllUser()));
    }
}