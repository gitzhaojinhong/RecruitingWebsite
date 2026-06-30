package com.recruitingwebsite.domain.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class ApplicationMyListVO {
    private Long id;
    private JobBrief job;
    private CompanyBrief company;
    private Long resumeId;
    private Integer status;
    private String statusText;
    private Date createdAt;
    private Date updatedAt;

    @Data
    public static class JobBrief {
        private Long id;
        private String title;
        private BigDecimal salaryMin;
        private BigDecimal salaryMax;
        private String location;
    }

    @Data
    public static class CompanyBrief {
        private Long id;
        private String name;
    }
}
