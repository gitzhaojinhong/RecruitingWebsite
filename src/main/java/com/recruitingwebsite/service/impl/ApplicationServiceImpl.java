package com.recruitingwebsite.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.recruitingwebsite.domain.dto.ApplicationApplyDTO;
import com.recruitingwebsite.domain.dto.ApplicationQueryParam;
import com.recruitingwebsite.domain.dto.HrApplicationQueryParam;
import com.recruitingwebsite.domain.po.Application;
import com.recruitingwebsite.domain.vo.ApplicationMyListVO;
import com.recruitingwebsite.domain.vo.HrApplicationDetailVO;
import com.recruitingwebsite.domain.vo.HrApplicationVO;
import com.recruitingwebsite.enums.ApplicationStatusEnum;
import com.recruitingwebsite.mapper.ApplicationMapper;
import com.recruitingwebsite.service.IApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ApplicationServiceImpl implements IApplicationService {

    @Autowired
    private ApplicationMapper applicationMapper;

    @Override
    public void apply(ApplicationApplyDTO dto, Long jobseekerId) {
        Application application = new Application();
        application.setJobId(dto.getJobId());
        application.setResumeId(dto.getResumeId());
        application.setJobseekerId(jobseekerId);
        application.setStatus(ApplicationStatusEnum.PENDING);
        applicationMapper.insertSelective(application);
    }

    @Override
    public PageInfo<ApplicationMyListVO> listMyApplications(Long jobseekerId, ApplicationQueryParam param) {
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<Application> poList = applicationMapper.selectByJobseekerIdWithJoin(jobseekerId, param.getStatus());
        PageInfo<Application> dtoPageInfo = new PageInfo<>(poList);
        List<ApplicationMyListVO> voList = convertToVoList(poList);
        PageInfo<ApplicationMyListVO> voPageInfo = new PageInfo<>(voList);
        BeanUtil.copyProperties(dtoPageInfo, voPageInfo, "list");
        return voPageInfo;
    }

    @Override
    public PageInfo<HrApplicationVO> listHrApplications(Long companyId, HrApplicationQueryParam param) {
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<HrApplicationVO> list = applicationMapper.selectHrList(companyId, param.getKeyword(), param.getTag(), param.getStatus());
        return new PageInfo<>(list);
    }

    @Override
    public HrApplicationDetailVO getHrApplicationDetail(Long applicationId) {
        return applicationMapper.selectHrDetail(applicationId);
    }

    @Override
    public void updateHrApplicationStatus(Long applicationId, Integer status) {
        applicationMapper.updateStatusById(applicationId, status);
    }

    private List<ApplicationMyListVO> convertToVoList(List<Application> poList) {
        List<ApplicationMyListVO> voList = new ArrayList<>();
        if (CollUtil.isEmpty(poList)) {
            return voList;
        }
        for (Application po : poList) {
            ApplicationMyListVO vo = new ApplicationMyListVO();
            vo.setId(po.getId());
            vo.setResumeId(po.getResumeId());
            if (po.getStatus() != null) {
                vo.setStatus(po.getStatus().getCode());
                vo.setStatusText(po.getStatus().getDesc());
            }
            vo.setCreatedAt(po.getCreatedAt());
            vo.setUpdatedAt(po.getUpdatedAt());

            if (po.getJob() != null) {
                ApplicationMyListVO.JobBrief jobBrief = new ApplicationMyListVO.JobBrief();
                jobBrief.setId(po.getJob().getId());
                jobBrief.setTitle(po.getJob().getTitle());
                jobBrief.setSalaryMin(po.getJob().getSalaryMin());
                jobBrief.setSalaryMax(po.getJob().getSalaryMax());
                jobBrief.setLocation(po.getJob().getLocation());
                vo.setJob(jobBrief);
            }

            if (po.getCompany() != null) {
                ApplicationMyListVO.CompanyBrief companyBrief = new ApplicationMyListVO.CompanyBrief();
                companyBrief.setId(po.getCompany().getId());
                companyBrief.setName(po.getCompany().getName());
                vo.setCompany(companyBrief);
            }
            voList.add(vo);
        }
        return voList;
    }
}
