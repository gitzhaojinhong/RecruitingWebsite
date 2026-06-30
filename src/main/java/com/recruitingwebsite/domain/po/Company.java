package com.recruitingwebsite.domain.po;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 企业表
 * company
 */
@Data
public class Company implements Serializable {
    private Long id;

    private Long tagId;

    private String name;

    private String size;

    private String address;

    private String description;

    private String logo;

    private Long hrId;

    private Date createdAt;

    private Date updatedAt;

    private String companyTag;

    private static final long serialVersionUID = 1L;
}