package com.recruitingwebsite.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ApplicationStatusEnum {

    PENDING(1, "待处理"),
    REVIEWED(2, "已查看"),
    INTERVIEWING(3, "面试中"),
    HIRED(4, "已录用"),
    REJECTED(5, "已拒绝");

    private final Integer code;
    private final String desc;
}
