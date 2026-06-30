package com.recruitingwebsite.domain.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class JobSearchDTO {
    private Long id;
    private String title;
    private BigDecimal salaryMin;
    private BigDecimal salaryMax;
    private String location;
    private String experience;
    private String education;
    private Integer headcount;
    private String description;
    private Date updatedAt;

    private Long companyId;
    private String companyName;
    private String companyLogo;
    private String companySize;
}
