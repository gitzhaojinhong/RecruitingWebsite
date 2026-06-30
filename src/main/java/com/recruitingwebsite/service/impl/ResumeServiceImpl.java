package com.recruitingwebsite.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONUtil;
import com.recruitingwebsite.domain.dto.ResumeContentDTO;
import com.recruitingwebsite.domain.dto.ResumeCreateDTO;
import com.recruitingwebsite.domain.dto.ResumeUpdateDTO;
import com.recruitingwebsite.domain.po.Resume;
import com.recruitingwebsite.domain.vo.ResumeVO;
import com.recruitingwebsite.mapper.ResumeMapper;
import com.recruitingwebsite.service.IResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ResumeServiceImpl implements IResumeService {

    @Autowired
    private ResumeMapper resumeMapper;

    @Override
    public List<ResumeVO> listMyResumes(Long jobseekerId) {
        List<Resume> poList = resumeMapper.selectByJobseekerId(jobseekerId);
        return convertToVoList(poList);
    }

    @Override
    public void createResume(ResumeCreateDTO dto, Long jobseekerId) {
        Resume resume = new Resume();
        resume.setJobseekerId(jobseekerId);
        resume.setTitle(dto.getTitle());
        resume.setContent(dto.getContent());
        resumeMapper.insertSelective(resume);
    }

    @Override
    public void updateResume(Long resumeId, ResumeUpdateDTO dto) {
        Resume resume = new Resume();
        resume.setId(resumeId);
        resume.setTitle(dto.getTitle());
        resume.setContent(dto.getContent());
        resumeMapper.updateByPrimaryKeySelective(resume);
    }

    @Override
    public void deleteResume(Long resumeId) {
        resumeMapper.deleteByPrimaryKey(resumeId);
    }

    private List<ResumeVO> convertToVoList(List<Resume> poList) {
        List<ResumeVO> voList = new ArrayList<>();
        if (CollUtil.isEmpty(poList)) {
            return voList;
        }
        for (Resume po : poList) {
            ResumeVO vo = new ResumeVO();
            vo.setId(po.getId());
            vo.setTitle(po.getTitle());
            vo.setCreatedAt(po.getCreatedAt());
            vo.setUpdatedAt(po.getUpdatedAt());
            if (po.getContent() != null && !po.getContent().isEmpty()) {
                try {
                    vo.setContent(JSONUtil.toBean(po.getContent(), ResumeContentDTO.class));
                } catch (Exception e) {
                    vo.setContent(null);
                }
            }
            voList.add(vo);
        }
        return voList;
    }
}
