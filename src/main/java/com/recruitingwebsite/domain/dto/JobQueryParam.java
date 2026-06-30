package com.recruitingwebsite.domain.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class JobQueryParam {
    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private String keyword;
    private String location;
    private String experience;
    private String education;
    private BigDecimal salaryMin;
    private BigDecimal salaryMax;
    private Long tag;
    private Long companyId;
}
