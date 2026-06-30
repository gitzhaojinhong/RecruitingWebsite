package com.recruitingwebsite.domain.dto;

import lombok.Data;

@Data
public class CompanyCreateDTO {
    private Long tagId;
    private String name;
    private String size;
    private String address;
    private String description;
    private String logo;
}
