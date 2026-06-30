package com.recruitingwebsite.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum InterviewStatusEnum {

    PENDING(0, "待参加"),
    CONFIRMED(1, "确认参加"),
    ABANDONED(2, "放弃参加"),
    PASSED(3, "面试通过"),
    ELIMINATED(4, "面试淘汰");

    private final Integer code;
    private final String desc;
}