package com.recruitingwebsite.domain.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class HrApplicationVO {
    private Long id;
    private JobBrief job;
    private String tag;
    private Long resumeId;
    private String seekerName;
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
}
