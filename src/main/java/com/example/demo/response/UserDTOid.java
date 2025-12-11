package com.example.demo.response;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class UserDTOid {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
