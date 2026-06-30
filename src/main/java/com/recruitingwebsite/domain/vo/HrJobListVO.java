package com.recruitingwebsite.domain.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class HrJobListVO {
    private Long id;
    private Long tagId;
    private String tag;
    private String title;
    private BigDecimal salaryMin;
    private BigDecimal salaryMax;
    private String location;
    private String experience;
    private String education;
    private Integer headcount;
    private String description;
    private String requirements;
    private Date createdAt;
    private Date updatedAt;
}
