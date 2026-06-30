package com.recruitingwebsite.domain.po;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 岗位表
 * job
 */
@Data
public class Job implements Serializable {
    private Long id;

    private Long tagId;

    private Long companyId;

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

    private static final long serialVersionUID = 1L;
}