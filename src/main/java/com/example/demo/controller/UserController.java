package com.example.demo.controller;

import com.example.demo.mapper.UserMapper;
import com.example.demo.model.User;
import com.example.demo.response.UserDTO;
import com.example.demo.response.UserDTOid;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService service;
    private final UserMapper mapper;

    @GetMapping()
    public ResponseEntity<List<UserDTOid>> getAll() {
        var list = service.getAll();
        return ResponseEntity.ok().body(list);

    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTOid> getById(@PathVariable Long id) {
        var user = service.getById(id);
        return ResponseEntity.ok().body(user);
    }

    @PutMapping
    public ResponseEntity<Void> addUser(@RequestBody UserDTO userDTO) {
        service.addUser(userDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeUserById (@PathVariable Long id) {
        service.removeUserById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping
    public ResponseEntity<Void> updateUser (@RequestBody UserDTOid userDTOid) {
        service.updateUser(userDTOid);
        return ResponseEntity.ok().build();
    }


}
