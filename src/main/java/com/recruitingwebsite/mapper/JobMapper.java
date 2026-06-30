package com.recruitingwebsite.mapper;

import com.recruitingwebsite.domain.dto.JobQueryParam;
import com.recruitingwebsite.domain.dto.JobSearchDTO;
import com.recruitingwebsite.domain.po.Job;
import com.recruitingwebsite.domain.vo.HrJobListVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobMapper {

    List<JobSearchDTO> searchJobs(JobQueryParam param);

    List<HrJobListVO> listHrJobs(@Param("companyId") Long companyId,
                                 @Param("keyword") String keyword,
                                 @Param("tagId") Long tagId);

    HrJobListVO selectHrJobById(@Param("jobId") Long jobId);

    int insertSelective(Job record);

    int updateByPrimaryKeySelective(Job record);

    int deleteByPrimaryKey(Long id);
}