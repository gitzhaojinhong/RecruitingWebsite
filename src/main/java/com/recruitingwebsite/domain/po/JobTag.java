package com.recruitingwebsite.domain.po;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 岗位标签表
 * job_tag
 */
@Data
public class JobTag implements Serializable {
    private Long id;

    private String tagName;

    private Date createdAt;

    private Date updatedAt;

    private static final long serialVersionUID = 1L;
}