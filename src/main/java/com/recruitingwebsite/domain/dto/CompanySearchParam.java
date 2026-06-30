package com.recruitingwebsite.domain.dto;

import lombok.Data;

@Data
public class CompanySearchParam {
    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private String keyword;
    private Long tag;
    private String size;
    private String location;
}
