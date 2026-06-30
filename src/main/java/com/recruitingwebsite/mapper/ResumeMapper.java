package com.recruitingwebsite.mapper;

import com.recruitingwebsite.domain.po.Resume;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResumeMapper {
    int deleteByPrimaryKey(Long id);

    int insertSelective(Resume record);

    Resume selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(Resume record);

    List<Resume> selectByJobseekerId(Long jobseekerId);
}
