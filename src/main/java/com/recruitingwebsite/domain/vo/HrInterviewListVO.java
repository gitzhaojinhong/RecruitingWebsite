package com.recruitingwebsite.domain.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class HrInterviewListVO {
    private Long id;
    private Long applicationId;
    private JobBrief job;
    private String tag;
    private String seekerName;
    private String seekerPhone;
    private Date interviewTime;
    private String interviewLocation;
    private String contactPerson;
    private String contactPhone;
    private Integer status;
    private String statusText;
    private String comment;
    private Date createdAt;

    @Data
    public static class JobBrief {
        private Long id;
        private String title;
        private BigDecimal salaryMin;
        private BigDecimal salaryMax;
        private String location;
    }
}
