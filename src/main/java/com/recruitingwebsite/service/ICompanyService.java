package com.recruitingwebsite.service;

import com.recruitingwebsite.domain.dto.CompanyCreateDTO;
import com.recruitingwebsite.domain.dto.CompanySearchParam;
import com.recruitingwebsite.domain.dto.CompanyUpdateDTO;
import com.recruitingwebsite.domain.po.Company;
import com.recruitingwebsite.domain.vo.CompanyDetailVO;
import com.recruitingwebsite.domain.vo.CompanySearchVO;
import com.github.pagehelper.PageInfo;

public interface ICompanyService {
    PageInfo<CompanySearchVO> searchCompanies(CompanySearchParam param);

    CompanyDetailVO getCompanyDetail(Long companyId);

    Company getMyCompany(Long hrId);

    void createMyCompany(CompanyCreateDTO dto, Long hrId);

    void updateMyCompany(CompanyUpdateDTO dto, Long hrId);
}
