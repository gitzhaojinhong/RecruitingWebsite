package com.recruitingwebsite.domain.dto;

import lombok.Data;

@Data
public class HrApplicationQueryParam {
    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private String keyword;
    private Long tag;
    private Integer status;
}
