package com.recruitingwebsite.service;

import com.github.pagehelper.PageInfo;
import com.recruitingwebsite.domain.dto.JobQueryParam;
import com.recruitingwebsite.domain.po.Job;
import com.recruitingwebsite.domain.vo.HrJobListVO;
import com.recruitingwebsite.domain.vo.JobSearchVO;

public interface IJobService {
    PageInfo<JobSearchVO> searchJobs(JobQueryParam param);

    PageInfo<HrJobListVO> listHrJobs(Long companyId, Integer pageNum, Integer pageSize,
                                      String keyword, Long tagId);

    HrJobListVO getHrJobDetail(Long jobId);

    void createHrJob(Job job);

    void updateHrJob(Job job);

    void deleteHrJob(Long jobId);
}
