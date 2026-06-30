package com.recruitingwebsite.domain.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class JobSearchVO {
    private Long id;
    private String title;
    private BigDecimal salaryMin;
    private BigDecimal salaryMax;
    private String location;
    private String experience;
    private String education;
    private Integer headcount;
    private String description;
    private List<String> tags;
    private CompanyVO company;
    private Date updatedAt;
}
