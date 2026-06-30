package com.recruitingwebsite.domain.vo;

import com.recruitingwebsite.domain.dto.ResumeContentDTO;
import lombok.Data;

import java.util.Date;

@Data
public class ResumeVO {
    private Long id;
    private String title;
    private ResumeContentDTO content;
    private Date createdAt;
    private Date updatedAt;
}
