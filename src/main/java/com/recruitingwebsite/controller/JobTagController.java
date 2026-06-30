package com.recruitingwebsite.controller;

import com.recruitingwebsite.domain.Result;
import com.recruitingwebsite.domain.po.JobTag;
import com.recruitingwebsite.mapper.JobTagMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/job-tags")
@Tag(name = "岗位标签", description = "岗位标签相关接口")
public class JobTagController {

    @Autowired
    private JobTagMapper jobTagMapper;

    @GetMapping("/list")
    @Operation(summary = "获取岗位标签列表", description = "查询所有可用的岗位标签")
    public Result<List<JobTag>> listTags() {
        List<JobTag> tags = jobTagMapper.selectAll();
        return Result.ok(tags);
    }
}
