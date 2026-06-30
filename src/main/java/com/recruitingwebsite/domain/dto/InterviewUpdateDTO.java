package com.recruitingwebsite.domain.dto;

import lombok.Data;

import java.util.Date;

@Data
public class InterviewUpdateDTO {
    private Date interviewTime;
    private String interviewLocation;
    private String contactPerson;
    private String contactPhone;
}
