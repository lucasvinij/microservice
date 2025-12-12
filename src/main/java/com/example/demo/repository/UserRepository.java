package com.example.demo.repository;

import com.example.demo.data.UserData;
import com.example.demo.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class UserRepository {
    private final UserData data;

    public List<User> listUsers() {
        return data.getListUsers();
    }

    public User getById(Long id) {
        return data.getListUsers()
                .stream()
                .filter(m -> m.getId().equals(id)).findFirst().orElse(null);
    }

    public void addUser(User user) {
        data.getListUsers().add(user);
    }

    public void removeUserById(Long id) {
        var user = getById(id);
        data.getListUsers().remove(user);
    }

    public User updateUser(User user) {
        var id = user.getId();
        var userToRemove = getById(id); // get user
        data.getListUsers().remove(userToRemove); // remove user from list
        data.getListUsers().add(user); // add new user on the list
        return user;  // return user
    }

}
