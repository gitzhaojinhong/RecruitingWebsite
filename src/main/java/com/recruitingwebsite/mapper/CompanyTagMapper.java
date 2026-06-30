package com.recruitingwebsite.mapper;

import com.recruitingwebsite.domain.po.CompanyTag;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyTagMapper {
    List<CompanyTag> selectAll();
}