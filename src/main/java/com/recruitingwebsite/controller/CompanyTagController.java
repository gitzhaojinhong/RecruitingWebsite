package com.recruitingwebsite.controller;

import com.recruitingwebsite.domain.Result;
import com.recruitingwebsite.mapper.CompanyTagMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company-tags")
@Tag(name = "企业标签", description = "企业标签相关接口")
public class CompanyTagController {

    @Autowired
    private CompanyTagMapper companyTagMapper;

    @GetMapping("/list")
    @Operation(summary = "获取企业标签列表", description = "获取所有企业标签")
    public Result<List<com.recruitingwebsite.domain.po.CompanyTag>> listTags() {
        List<com.recruitingwebsite.domain.po.CompanyTag> list = companyTagMapper.selectAll();
        return Result.ok(list);
    }
}
