package com.recruitingwebsite.mapper;

import com.recruitingwebsite.domain.po.Interview;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InterviewMapper {
    List<Interview> selectByJobseekerIdWithJoin(@Param("jobseekerId") Long jobseekerId,
                                                 @Param("status") Integer status);

    Interview selectByApplicationId(@Param("applicationId") Long applicationId);

    List<Interview> selectHrList(@Param("companyId") Long companyId,
                                  @Param("keyword") String keyword,
                                  @Param("tag") Long tag,
                                  @Param("status") Integer status);

    Interview selectHrDetail(@Param("interviewId") Long interviewId);

    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    int updateInterviewInfo(Interview record);

    int insertSelective(Interview record);
}
