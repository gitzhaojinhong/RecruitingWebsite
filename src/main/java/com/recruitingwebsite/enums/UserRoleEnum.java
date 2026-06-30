package com.recruitingwebsite.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserRoleEnum {

    JOBSEEKER(1, "应聘者"),
    HR(2, "HR");


    private final Integer code;
    private final String desc;

    public static UserRoleEnum getByCode(Integer code) {
        for (UserRoleEnum e : values()) {
            if (e.getCode().equals(code)) {
                return e;
            }
        }
        return null;
    }
}
