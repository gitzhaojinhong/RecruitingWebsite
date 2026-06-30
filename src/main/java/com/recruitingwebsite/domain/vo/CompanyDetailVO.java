package com.recruitingwebsite.domain.vo;

import lombok.Data;

@Data
public class CompanyDetailVO {
    private Long id;
    private String name;
    private String logo;
    private String companyTag;
    private String size;
    private String address;
    private String description;
}
