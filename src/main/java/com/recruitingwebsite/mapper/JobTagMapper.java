package com.recruitingwebsite.mapper;

import com.recruitingwebsite.domain.po.JobTag;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobTagMapper {

    List<JobTag> selectAll();
}