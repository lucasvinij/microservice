package com.example.demo.service;

import com.example.demo.mapper.UserMapper;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.response.UserDTO;
import com.example.demo.response.UserDTOid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;
    private final UserMapper mapper;

    public List<UserDTOid> getAll() {
        var listUsers = repository.listUsers();
        return mapper.toListUserDTOid(listUsers);

    }
    public UserDTOid getById(Long id) {
        var user = repository.getById(id);
        return mapper.toDTOid(user);

    }

    public void addUser(UserDTO userDTO) {
        var user = mapper.toUser(userDTO);
        repository.addUser(user);
    }

    public void removeUserById(Long id) {
        repository.removeUserById(id);
    }

    public void updateUser (UserDTOid userDTOid) {
        var user = mapper.toUser(userDTOid);
        repository.updateUser(user);
    }


}
