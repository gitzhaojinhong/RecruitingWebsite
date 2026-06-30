package com.recruitingwebsite.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.recruitingwebsite.domain.dto.CompanyCreateDTO;
import com.recruitingwebsite.domain.dto.CompanySearchParam;
import com.recruitingwebsite.domain.dto.CompanyUpdateDTO;
import com.recruitingwebsite.domain.po.Company;
import com.recruitingwebsite.domain.vo.CompanyDetailVO;
import com.recruitingwebsite.domain.vo.CompanySearchVO;
import com.recruitingwebsite.mapper.CompanyMapper;
import com.recruitingwebsite.service.ICompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceImpl implements ICompanyService {

    @Autowired
    private CompanyMapper companyMapper;

    @Override
    public PageInfo<CompanySearchVO> searchCompanies(CompanySearchParam param) {
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<Company> poList = companyMapper.searchCompanies(param.getKeyword(), param.getTag(), param.getSize(), param.getLocation());
        PageInfo<Company> dtoPageInfo = new PageInfo<>(poList);
        List<CompanySearchVO> voList = BeanUtil.copyToList(poList, CompanySearchVO.class);
        PageInfo<CompanySearchVO> voPageInfo = new PageInfo<>(voList);
        BeanUtil.copyProperties(dtoPageInfo, voPageInfo, "list");
        return voPageInfo;
    }

    @Override
    public CompanyDetailVO getCompanyDetail(Long companyId) {
        Company po = companyMapper.selectByPrimaryKeyWithJoin(companyId);
        return BeanUtil.copyProperties(po, CompanyDetailVO.class);
    }

    @Override
    public Company getMyCompany(Long hrId) {
        return companyMapper.selectByHrIdWithJoin(hrId);
    }

    @Override
    public void createMyCompany(CompanyCreateDTO dto, Long hrId) {
        Company company = new Company();
        company.setTagId(dto.getTagId());
        company.setName(dto.getName());
        company.setSize(dto.getSize());
        company.setAddress(dto.getAddress());
        company.setDescription(dto.getDescription());
        company.setLogo(dto.getLogo());
        company.setHrId(hrId);
        companyMapper.insertSelective(company);
    }

    @Override
    public void updateMyCompany(CompanyUpdateDTO dto, Long hrId) {
        Company company = new Company();
        company.setTagId(dto.getTagId());
        company.setName(dto.getName());
        company.setSize(dto.getSize());
        company.setAddress(dto.getAddress());
        company.setDescription(dto.getDescription());
        company.setLogo(dto.getLogo());
        company.setHrId(hrId);
        companyMapper.updateByHrId(company);
    }
}
