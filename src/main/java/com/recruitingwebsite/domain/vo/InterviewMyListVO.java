package com.recruitingwebsite.domain.vo;

import lombok.Data;

import java.util.Date;

@Data
public class InterviewMyListVO {
    private Long id;
    private JobBrief job;
    private CompanyBrief company;
    private Date interviewTime;
    private String interviewLocation;
    private String contactPerson;
    private String contactPhone;
    private String comment;
    private Integer status;
    private String statusText;
    private Date createdAt;

    @Data
    public static class JobBrief {
        private Long id;
        private String title;
    }

    @Data
    public static class CompanyBrief {
        private Long id;
        private String name;
    }
}
