package com.recruitingwebsite.domain.po;

import com.recruitingwebsite.enums.UserRoleEnum;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 用户表
 * user
 */
@Data
public class User implements Serializable {
    private Long id;

    /**
     * 身份(1:应聘者，2:HR)
     */
    private UserRoleEnum role;

    private String username;

    private String password;

    private String name;

    private String phone;

    private String email;

    private String avatar;

    private Date createdAt;

    private Date updatedAt;

    private static final long serialVersionUID = 1L;
}