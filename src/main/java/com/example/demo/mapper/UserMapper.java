package com.example.demo.mapper;

import com.example.demo.model.User;
import com.example.demo.response.UserDTO;
import com.example.demo.response.UserDTOid;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    @Mapping(target = "id", expression = "java(java.util.concurrent.ThreadLocalRandom.current().nextLong(100_000))")
    User toUser(UserDTO userDTO);
    UserDTO toDTO(User user);
    UserDTOid toDTOid(User user);
    User toUser(UserDTOid userDTOid);

    List<UserDTOid> toListUserDTOid (List<User> list);
    List<User> toListUser (List<UserDTOid> userDTOids);

}
