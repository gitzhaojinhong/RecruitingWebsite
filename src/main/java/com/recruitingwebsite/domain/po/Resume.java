package com.recruitingwebsite.domain.po;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 简历表
 * resume
 */
@Data
public class Resume implements Serializable {
    private Long id;

    private Long jobseekerId;

    private String title;

    private String content;

    private Date createdAt;

    private Date updatedAt;

    private static final long serialVersionUID = 1L;
}