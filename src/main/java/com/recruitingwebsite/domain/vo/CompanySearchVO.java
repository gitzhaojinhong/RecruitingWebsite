package com.recruitingwebsite.domain.vo;

import lombok.Data;

import java.util.Date;

@Data
public class CompanySearchVO {
    private Long id;
    private String name;
    private String logo;
    private String companyTag;
    private String size;
    private String address;
    private Date createdAt;
}
