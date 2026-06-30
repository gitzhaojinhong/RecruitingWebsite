package com.recruitingwebsite.domain.dto;

import lombok.Data;

@Data
public class ApplicationQueryParam {
    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private Integer status;
}
