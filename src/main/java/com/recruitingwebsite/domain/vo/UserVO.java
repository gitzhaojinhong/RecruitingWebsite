package com.recruitingwebsite.domain.vo;

import com.recruitingwebsite.enums.UserRoleEnum;
import lombok.Data;

@Data
public class UserVO {
    private Long id;
    private Integer role;
    private String username;
    private String password;
    private String name;
    private String phone;
    private String email;
    private String avatar;
}
