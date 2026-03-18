package com.datatable.practice.dto;

import com.datatable.practice.entities.Role;
import com.datatable.practice.entities.Shop;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class RegistrationRequestDto {

    private String username;
    private String password;
    private Role role;
    private Shop shop;
}
