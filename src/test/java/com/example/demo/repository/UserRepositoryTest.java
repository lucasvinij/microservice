package com.example.demo.repository;

import com.example.demo.data.UserData;
import com.example.demo.dataTest.UserDataTest;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.annotation.Profile;

@Profile("test")
@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UserRepositoryTest {
    @InjectMocks
    private UserRepository repository;

    private final UserDataTest userDataTest = new UserDataTest();

    @Mock
    private UserData userData;

    @Test
    @DisplayName("Return all list when pass get")
    @Order(1)
    void return_list_when_pass_get() {
        var mocklist = userDataTest.getListUsers();
        BDDMockito.when(userData.getListUsers()).thenReturn(mocklist);
        var list = repository.listUsers();
        Assertions.assertThat(list).isSameAs(mocklist);
    }

    @Test
    @DisplayName("Return User by Id")
    @Order(2)
    void return_user_by_id() {
        var listmock = userDataTest.getListUsers();
        var expected = listmock.getFirst();
        BDDMockito.when(userData.getListUsers()).thenReturn(listmock);
        var result = repository.getById(expected.getId());
        Assertions.assertThat(result).isEqualTo(expected);
    }

    @Test
    @DisplayName("Return err when pass a id that not exist")
    @Order(3)
    void return_err_when_id_not_exist() {
        var listmock = userDataTest.getListUsers();
        BDDMockito.when(userData.getListUsers()).thenReturn(listmock);
        var result = repository.getById(999L);
        Assertions.assertThat(result).isNull();
    }

    @Test
    @DisplayName("add user in the list")
    @Order(4)
    void save_user_on_the_list() {
        var listmock = userDataTest.getListUsers();
        BDDMockito.when(userData.getListUsers()).thenReturn(listmock);
        var newUser = userDataTest.createNewUser();
        repository.addUser(newUser);
        Assertions.assertThat(newUser).isIn(listmock);
    }

    @Test
    @DisplayName("remove user in the list")
    @Order(5)
    void remove_user_on_the_list() {
        var listmock = userDataTest.getListUsers();
        BDDMockito.when(userData.getListUsers()).thenReturn(listmock);
        var userToRemove = listmock.getFirst();
        repository.removeUserById(userToRemove.getId());
        Assertions.assertThat(userToRemove).isNotIn(listmock);
    }

    @Test
    @DisplayName("update user on the list")
    @Order(6)
    void update_user_on_the_list() {
        var listmock = userDataTest.getListUsers();
        BDDMockito.when(userData.getListUsers()).thenReturn(listmock);
        var userToUpdate = listmock.getFirst();
        userToUpdate.setFirstName("Ricardo");
        repository.updateUser(userToUpdate);
        Assertions.assertThat(userToUpdate).isNotSameAs(userDataTest.getListUsers());
    }


}