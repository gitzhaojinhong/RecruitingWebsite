package com.recruitingwebsite.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.recruitingwebsite.domain.dto.JobQueryParam;
import com.recruitingwebsite.domain.dto.JobSearchDTO;
import com.recruitingwebsite.domain.po.Job;
import com.recruitingwebsite.domain.vo.CompanyVO;
import com.recruitingwebsite.domain.vo.HrJobListVO;
import com.recruitingwebsite.domain.vo.JobSearchVO;
import com.recruitingwebsite.mapper.JobMapper;
import com.recruitingwebsite.service.IJobService;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobServiceImpl implements IJobService {

    @Autowired
    private JobMapper jobMapper;

    @Override
    public PageInfo<JobSearchVO> searchJobs(JobQueryParam param) {
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<JobSearchDTO> dtoList = jobMapper.searchJobs(param);
        PageInfo<JobSearchDTO> dtoPageInfo = new PageInfo<>(dtoList);
        List<JobSearchVO> voList = convertToVoList(dtoList);
        PageInfo<JobSearchVO> voPageInfo = new PageInfo<>(voList);
        BeanUtil.copyProperties(dtoPageInfo, voPageInfo, "list");
        return voPageInfo;
    }

    @Override
    public PageInfo<HrJobListVO> listHrJobs(Long companyId, Integer pageNum, Integer pageSize,
                                             String keyword, Long tagId) {
        PageHelper.startPage(pageNum, pageSize);
        List<HrJobListVO> list = jobMapper.listHrJobs(companyId, keyword, tagId);
        return new PageInfo<>(list);
    }

    @Override
    public HrJobListVO getHrJobDetail(Long jobId) {
        return jobMapper.selectHrJobById(jobId);
    }

    @Override
    public void createHrJob(Job job) {
        jobMapper.insertSelective(job);
    }

    @Override
    public void updateHrJob(Job job) {
        jobMapper.updateByPrimaryKeySelective(job);
    }

    @Override
    public void deleteHrJob(Long jobId) {
        jobMapper.deleteByPrimaryKey(jobId);
    }

    private List<JobSearchVO> convertToVoList(List<JobSearchDTO> dtoList) {
        List<JobSearchVO> voList = new ArrayList<>();
        if (CollUtil.isEmpty(dtoList)) {
            return voList;
        }
        for (JobSearchDTO dto : dtoList) {
            JobSearchVO vo = new JobSearchVO();
            BeanUtil.copyProperties(dto, vo);

            CompanyVO companyVO = new CompanyVO();
            companyVO.setId(dto.getCompanyId());
            companyVO.setName(dto.getCompanyName());
            companyVO.setLogo(dto.getCompanyLogo());
            companyVO.setSize(dto.getCompanySize());
            vo.setCompany(companyVO);

            List<String> tags = buildTags(dto);
            vo.setTags(tags);

            voList.add(vo);
        }
        return voList;
    }

    private List<String> buildTags(JobSearchDTO dto) {
        List<String> tags = new ArrayList<>();
        if (dto.getExperience() != null) {
            tags.add(dto.getExperience() + "经验");
        }
        if (dto.getEducation() != null) {
            tags.add(dto.getEducation());
        }
        tags.add("全职");
        if (dto.getHeadcount() != null) {
            tags.add("招" + dto.getHeadcount() + "人");
        }
        return tags;
    }
}
