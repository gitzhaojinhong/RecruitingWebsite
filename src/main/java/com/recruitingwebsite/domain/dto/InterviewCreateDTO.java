package com.recruitingwebsite.domain.dto;

import lombok.Data;

import java.util.Date;

@Data
public class InterviewCreateDTO {
    private Long applicationId;
    private Date interviewTime;
    private String interviewLocation;
    private String contactPerson;
    private String contactPhone;
}
