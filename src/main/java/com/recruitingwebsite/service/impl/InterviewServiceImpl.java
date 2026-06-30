package com.recruitingwebsite.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.recruitingwebsite.domain.dto.*;
import com.recruitingwebsite.domain.po.Interview;
import com.recruitingwebsite.domain.vo.InterviewMyListVO;
import com.recruitingwebsite.domain.vo.HrInterviewListVO;
import com.recruitingwebsite.domain.vo.HrInterviewDetailVO;
import com.recruitingwebsite.enums.ApplicationStatusEnum;
import com.recruitingwebsite.enums.InterviewStatusEnum;
import com.recruitingwebsite.mapper.ApplicationMapper;
import com.recruitingwebsite.mapper.InterviewMapper;
import com.recruitingwebsite.service.IInterviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InterviewServiceImpl implements IInterviewService {

    @Autowired
    private InterviewMapper interviewMapper;

    @Autowired
    private ApplicationMapper applicationMapper;

    @Override
    public PageInfo<InterviewMyListVO> listMyInterviews(Long jobseekerId, InterviewQueryParam param) {
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<Interview> poList = interviewMapper.selectByJobseekerIdWithJoin(jobseekerId, param.getStatus());
        PageInfo<Interview> dtoPageInfo = new PageInfo<>(poList);
        List<InterviewMyListVO> voList = convertToVoList(poList);
        PageInfo<InterviewMyListVO> voPageInfo = new PageInfo<>(voList);
        BeanUtil.copyProperties(dtoPageInfo, voPageInfo, "list");
        return voPageInfo;
    }

    @Override
    public void confirmInterview(Long interviewId) {
        interviewMapper.updateStatus(interviewId, InterviewStatusEnum.CONFIRMED.getCode());
    }

    @Override
    public void abandonInterview(Long interviewId) {
        interviewMapper.updateStatus(interviewId, InterviewStatusEnum.ABANDONED.getCode());
    }

    @Override
    public void createHrInterview(InterviewCreateDTO dto) {
        Interview interview = new Interview();
        interview.setApplicationId(dto.getApplicationId());
        interview.setInterviewTime(dto.getInterviewTime());
        interview.setInterviewLocation(dto.getInterviewLocation());
        interview.setContactPerson(dto.getContactPerson());
        interview.setContactPhone(dto.getContactPhone());
        interview.setStatus(InterviewStatusEnum.PENDING);
        interviewMapper.insertSelective(interview);
        applicationMapper.updateStatusById(dto.getApplicationId(), ApplicationStatusEnum.REVIEWED.getCode());
    }

    private List<InterviewMyListVO> convertToVoList(List<Interview> poList) {
        List<InterviewMyListVO> voList = new ArrayList<>();
        if (CollUtil.isEmpty(poList)) {
            return voList;
        }
        for (Interview po : poList) {
            InterviewMyListVO vo = new InterviewMyListVO();
            vo.setId(po.getId());
            vo.setInterviewTime(po.getInterviewTime());
            vo.setInterviewLocation(po.getInterviewLocation());
            vo.setContactPerson(po.getContactPerson());
            vo.setContactPhone(po.getContactPhone());
            vo.setComment(po.getComment());
            if (po.getStatus() != null) {
                vo.setStatus(po.getStatus().getCode());
                vo.setStatusText(po.getStatus().getDesc());
            }
            vo.setCreatedAt(po.getCreatedAt());

            if (po.getJob() != null) {
                InterviewMyListVO.JobBrief jobBrief = new InterviewMyListVO.JobBrief();
                jobBrief.setId(po.getJob().getId());
                jobBrief.setTitle(po.getJob().getTitle());
                vo.setJob(jobBrief);
            }

            if (po.getCompany() != null) {
                InterviewMyListVO.CompanyBrief companyBrief = new InterviewMyListVO.CompanyBrief();
                companyBrief.setId(po.getCompany().getId());
                companyBrief.setName(po.getCompany().getName());
                vo.setCompany(companyBrief);
            }
            voList.add(vo);
        }
        return voList;
    }

    @Override
    public PageInfo<HrInterviewListVO> listHrInterviews(Long companyId, HrInterviewQueryParam param) {
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<Interview> poList = interviewMapper.selectHrList(companyId, param.getKeyword(), param.getTag(), param.getStatus());
        PageInfo<Interview> dtoPageInfo = new PageInfo<>(poList);
        List<HrInterviewListVO> voList = convertToHrVoList(poList);
        PageInfo<HrInterviewListVO> voPageInfo = new PageInfo<>(voList);
        BeanUtil.copyProperties(dtoPageInfo, voPageInfo, "list");
        return voPageInfo;
    }

    @Override
    public HrInterviewDetailVO getHrInterviewDetail(Long interviewId) {
        Interview po = interviewMapper.selectHrDetail(interviewId);
        if (po == null) {
            return null;
        }
        HrInterviewDetailVO vo = new HrInterviewDetailVO();
        vo.setId(po.getId());
        vo.setApplicationId(po.getApplicationId());
        vo.setInterviewTime(po.getInterviewTime());
        vo.setInterviewLocation(po.getInterviewLocation());
        vo.setContactPerson(po.getContactPerson());
        vo.setContactPhone(po.getContactPhone());
        vo.setComment(po.getComment());
        if (po.getStatus() != null) {
            vo.setStatus(po.getStatus().getCode());
            vo.setStatusText(po.getStatus().getDesc());
        }
        vo.setCreatedAt(po.getCreatedAt());
        vo.setUpdatedAt(po.getUpdatedAt());

        if (po.getJob() != null) {
            HrInterviewDetailVO.JobFull jobFull = new HrInterviewDetailVO.JobFull();
            jobFull.setId(po.getJob().getId());
            jobFull.setTitle(po.getJob().getTitle());
            jobFull.setSalaryMin(po.getJob().getSalaryMin());
            jobFull.setSalaryMax(po.getJob().getSalaryMax());
            jobFull.setLocation(po.getJob().getLocation());
            jobFull.setExperience(po.getJob().getExperience());
            jobFull.setEducation(po.getJob().getEducation());
            jobFull.setHeadcount(po.getJob().getHeadcount());
            vo.setJob(jobFull);
        }

        if (po.getTag() != null) {
            vo.setTag(po.getTag().getTagName());
        }

        if (po.getSeeker() != null) {
            vo.setSeekerName(po.getSeeker().getName());
            vo.setSeekerPhone(po.getSeeker().getPhone());
            vo.setSeekerEmail(po.getSeeker().getEmail());
        }

        if (po.getResume() != null) {
            HrInterviewDetailVO.ResumeInfo resumeInfo = new HrInterviewDetailVO.ResumeInfo();
            resumeInfo.setId(po.getResume().getId());
            resumeInfo.setTitle(po.getResume().getTitle());
            resumeInfo.setContent(po.getResume().getContent());
            resumeInfo.setCreatedAt(po.getResume().getCreatedAt());
            resumeInfo.setUpdatedAt(po.getResume().getUpdatedAt());
            vo.setResume(resumeInfo);
        }

        return vo;
    }

    @Override
    public void updateHrInterviewInfo(Long interviewId, InterviewUpdateDTO dto) {
        Interview interview = new Interview();
        interview.setId(interviewId);
        interview.setInterviewTime(dto.getInterviewTime());
        interview.setInterviewLocation(dto.getInterviewLocation());
        interview.setContactPerson(dto.getContactPerson());
        interview.setContactPhone(dto.getContactPhone());
        interviewMapper.updateInterviewInfo(interview);
    }

    @Override
    public void updateHrInterviewResult(Long interviewId, InterviewResultDTO dto) {
        interviewMapper.updateStatus(interviewId, dto.getStatus());
        if (dto.getComment() != null && !dto.getComment().isEmpty()) {
            Interview interview = new Interview();
            interview.setId(interviewId);
            interview.setComment(dto.getComment());
            interviewMapper.updateInterviewInfo(interview);
        }
    }

    private List<HrInterviewListVO> convertToHrVoList(List<Interview> poList) {
        List<HrInterviewListVO> voList = new ArrayList<>();
        if (CollUtil.isEmpty(poList)) {
            return voList;
        }
        for (Interview po : poList) {
            HrInterviewListVO vo = new HrInterviewListVO();
            vo.setId(po.getId());
            vo.setApplicationId(po.getApplicationId());
            vo.setInterviewTime(po.getInterviewTime());
            vo.setInterviewLocation(po.getInterviewLocation());
            vo.setContactPerson(po.getContactPerson());
            vo.setContactPhone(po.getContactPhone());
            vo.setComment(po.getComment());
            if (po.getStatus() != null) {
                vo.setStatus(po.getStatus().getCode());
                vo.setStatusText(po.getStatus().getDesc());
            }
            vo.setCreatedAt(po.getCreatedAt());

            if (po.getJob() != null) {
                HrInterviewListVO.JobBrief jobBrief = new HrInterviewListVO.JobBrief();
                jobBrief.setId(po.getJob().getId());
                jobBrief.setTitle(po.getJob().getTitle());
                jobBrief.setSalaryMin(po.getJob().getSalaryMin());
                jobBrief.setSalaryMax(po.getJob().getSalaryMax());
                jobBrief.setLocation(po.getJob().getLocation());
                vo.setJob(jobBrief);
            }

            if (po.getTag() != null) {
                vo.setTag(po.getTag().getTagName());
            }

            if (po.getSeeker() != null) {
                vo.setSeekerName(po.getSeeker().getName());
                vo.setSeekerPhone(po.getSeeker().getPhone());
            }
            voList.add(vo);
        }
        return voList;
    }
}
