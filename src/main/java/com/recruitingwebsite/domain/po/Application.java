package com.recruitingwebsite.domain.po;

import com.recruitingwebsite.enums.ApplicationStatusEnum;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 投递记录表
 * application
 */
@Data
public class Application implements Serializable {
    private Long id;

    private Long jobId;

    private Long resumeId;

    private Long jobseekerId;

    /**
     * 状态：1-待处理，2-已查看，3-面试中，4-已录用，5-已拒绝
     */
    private ApplicationStatusEnum status;

    private Date createdAt;

    private Date updatedAt;

    private Job job;

    private Company company;

    private static final long serialVersionUID = 1L;
}
