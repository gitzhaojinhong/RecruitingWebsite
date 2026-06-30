package com.recruitingwebsite.domain.po;

import java.io.Serializable;
import java.util.Date;

import com.recruitingwebsite.enums.InterviewStatusEnum;
import lombok.Data;

/**
 * 面试表
 * interview
 */
@Data
public class Interview implements Serializable {
    private Long id;

    private Long applicationId;

    private Date interviewTime;

    private String interviewLocation;

    private String contactPerson;

    private String contactPhone;

    /**
     * 状态：0-待参加，1-确认参加，2-放弃参加，3-面试通过，4-面试淘汰
     */
    private InterviewStatusEnum status;

    private String comment;

    private Date createdAt;

    private Date updatedAt;

    private Job job;

    private Company company;

    private JobTag tag;

    private User seeker;

    private Resume resume;

    private static final long serialVersionUID = 1L;
}
