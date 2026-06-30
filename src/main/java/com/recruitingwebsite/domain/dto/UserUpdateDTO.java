package com.recruitingwebsite.domain.dto;

import lombok.Data;

@Data
public class UserUpdateDTO {
    private String username;
    private String password;
    private String name;
    private String phone;
    private String email;
    private String avatar;
}
