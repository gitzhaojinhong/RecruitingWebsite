package com.recruitingwebsite.domain.po;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 企业标签表
 * company_tag
 */
@Data
public class CompanyTag implements Serializable {
    private Long id;

    private String tagName;

    private Date createdAt;

    private Date updatedAt;

    private static final long serialVersionUID = 1L;
}
