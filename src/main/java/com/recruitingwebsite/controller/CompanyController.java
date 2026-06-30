package com.recruitingwebsite.controller;

import com.recruitingwebsite.domain.Result;
import com.recruitingwebsite.domain.dto.CompanyCreateDTO;
import com.recruitingwebsite.domain.dto.CompanySearchParam;
import com.recruitingwebsite.domain.dto.CompanyUpdateDTO;
import com.recruitingwebsite.domain.po.Company;
import com.recruitingwebsite.domain.vo.CompanyDetailVO;
import com.recruitingwebsite.domain.vo.CompanySearchVO;
import com.recruitingwebsite.service.ICompanyService;
import com.recruitingwebsite.utils.UserContext;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/company")
@Tag(name = "公司管理", description = "公司信息相关接口")
public class CompanyController {

    @Autowired
    private ICompanyService companyService;

    @GetMapping("/search")
    @Operation(summary = "公司搜索列表", description = "求职者视角的公司搜索，支持分页和筛选")
    public Result<PageInfo<CompanySearchVO>> searchCompanies(CompanySearchParam param) {
        PageInfo<CompanySearchVO> result = companyService.searchCompanies(param);
        return Result.ok(result);
    }

    @GetMapping("/{companyId}")
    @Operation(summary = "公司详情查询", description = "根据ID获取公司详细信息")
    public Result<CompanyDetailVO> getCompanyDetail(@PathVariable Long companyId) {
        CompanyDetailVO result = companyService.getCompanyDetail(companyId);
        return Result.ok(result);
    }

    @PostMapping("/mine")
    @Operation(summary = "添加公司信息", description = "HR创建企业信息")
    public Result<Void> createMyCompany(@RequestBody CompanyCreateDTO dto) {
        Long userId = UserContext.getUserId();
        Company existing = companyService.getMyCompany(userId);
        if (existing != null) {
            return Result.error(400, "您已创建过企业信息，请使用修改接口", null);
        }
        companyService.createMyCompany(dto, userId);
        return Result.ok(null, "创建成功");
    }

    @GetMapping("/mine")
    @Operation(summary = "查看我的公司信息", description = "HR查看自己企业的详细信息")
    public Result<Company> getMyCompany() {
        Long userId = UserContext.getUserId();
        Company result = companyService.getMyCompany(userId);
        return Result.ok(result);
    }

    @PutMapping("/mine")
    @Operation(summary = "修改公司信息", description = "HR修改自己企业的信息")
    public Result<Void> updateMyCompany(@RequestBody CompanyUpdateDTO dto) {
        Long userId = UserContext.getUserId();
        companyService.updateMyCompany(dto, userId);
        return Result.ok(null, "修改成功");
    }
}
