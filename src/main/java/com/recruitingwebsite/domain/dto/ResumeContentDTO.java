package com.recruitingwebsite.domain.dto;

import lombok.Data;

import java.util.List;

@Data
public class ResumeContentDTO {
    private String name;
    private String gender;
    private String phone;
    private String email;
    private Integer age;

    private EducationInfo education;
    private List<WorkExperience> workExperience;
    private List<ProjectExperience> projectExperience;
    private List<String> skills;
    private String selfEvaluation;

    @Data
    public static class EducationInfo {
        private String school;
        private String major;
        private String degree;
        private String startDate;
        private String endDate;
    }

    @Data
    public static class WorkExperience {
        private String company;
        private String position;
        private String startDate;
        private String endDate;
        private String description;
    }

    @Data
    public static class ProjectExperience {
        private String name;
        private String role;
        private String startDate;
        private String endDate;
        private String description;
    }
}
