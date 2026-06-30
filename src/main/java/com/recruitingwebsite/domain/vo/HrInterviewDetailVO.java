package com.recruitingwebsite.domain.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class HrInterviewDetailVO {
    private Long id;
    private Long applicationId;
    private JobFull job;
    private String tag;
    private String seekerName;
    private String seekerPhone;
    private String seekerEmail;
    private ResumeInfo resume;
    private Date interviewTime;
    private String interviewLocation;
    private String contactPerson;
    private String contactPhone;
    private String comment;
    private Integer status;
    private String statusText;
    private Date createdAt;
    private Date updatedAt;

    @Data
    public static class JobFull {
        private Long id;
        private String title;
        private BigDecimal salaryMin;
        private BigDecimal salaryMax;
        private String location;
        private String experience;
        private String education;
        private Integer headcount;
    }

    @Data
    public static class ResumeInfo {
        private Long id;
        private String title;
        private String content;
        private Date createdAt;
        private Date updatedAt;
    }
}
