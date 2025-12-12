package com.example.demo.dataTest;

import com.example.demo.model.User;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Getter
@RequiredArgsConstructor
public class UserDataTest {
    private final List<User> listUsers = new ArrayList<>();

    {
        var u1 = User.builder().id(1L).firstName("Maria").lastName("Jesus").email("maria@gmail.com").build();
        var u2 = User.builder().id(2L).firstName("Jesus").lastName("Jesus").email("jesus@gmail.com").build();
        var u3 = User.builder().id(3L).firstName("Marta").lastName("Jesus").email("marta@gmail.com").build();
        listUsers.addAll(List.of(u1, u2,u3));

    }

    public User createNewUser() {
        return User.builder().firstName("Levi").lastName("Fidelix").id(33L).build();
    }
}
