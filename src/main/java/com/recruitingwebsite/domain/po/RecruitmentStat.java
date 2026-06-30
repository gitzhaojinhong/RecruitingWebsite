package com.recruitingwebsite.domain.po;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 招聘数据统计表
 * recruitment_stat
 */
@Data
public class RecruitmentStat implements Serializable {
    private Long id;

    private Long companyId;

    private Long jobId;

    private Date date;

    private Integer applicationCount;

    private Integer resumeCount;

    private Integer interviewCount;

    private Integer offerCount;

    private Date createdAt;

    private Date updatedAt;

    private static final long serialVersionUID = 1L;
}