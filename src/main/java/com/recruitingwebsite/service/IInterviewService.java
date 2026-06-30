package com.recruitingwebsite.service;

import com.recruitingwebsite.domain.dto.InterviewCreateDTO;
import com.recruitingwebsite.domain.dto.InterviewQueryParam;
import com.recruitingwebsite.domain.dto.HrInterviewQueryParam;
import com.recruitingwebsite.domain.dto.InterviewUpdateDTO;
import com.recruitingwebsite.domain.dto.InterviewResultDTO;
import com.recruitingwebsite.domain.vo.InterviewMyListVO;
import com.recruitingwebsite.domain.vo.HrInterviewListVO;
import com.recruitingwebsite.domain.vo.HrInterviewDetailVO;
import com.github.pagehelper.PageInfo;

public interface IInterviewService {
    PageInfo<InterviewMyListVO> listMyInterviews(Long jobseekerId, InterviewQueryParam param);

    PageInfo<HrInterviewListVO> listHrInterviews(Long companyId, HrInterviewQueryParam param);

    HrInterviewDetailVO getHrInterviewDetail(Long interviewId);

    void updateHrInterviewInfo(Long interviewId, InterviewUpdateDTO dto);

    void updateHrInterviewResult(Long interviewId, InterviewResultDTO dto);

    void confirmInterview(Long interviewId);

    void abandonInterview(Long interviewId);

    void createHrInterview(InterviewCreateDTO dto);
}
