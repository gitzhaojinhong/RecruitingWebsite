package com.recruitingwebsite.service;

import com.recruitingwebsite.domain.dto.ResumeCreateDTO;
import com.recruitingwebsite.domain.dto.ResumeUpdateDTO;
import com.recruitingwebsite.domain.vo.ResumeVO;

import java.util.List;

public interface IResumeService {
    List<ResumeVO> listMyResumes(Long jobseekerId);

    void createResume(ResumeCreateDTO dto, Long jobseekerId);

    void updateResume(Long resumeId, ResumeUpdateDTO dto);

    void deleteResume(Long resumeId);
}
