package com.recruitingwebsite.controller;

import com.github.pagehelper.PageInfo;
import com.recruitingwebsite.domain.Result;
import com.recruitingwebsite.domain.dto.JobQueryParam;
import com.recruitingwebsite.domain.po.Job;
import com.recruitingwebsite.domain.vo.HrJobListVO;
import com.recruitingwebsite.domain.vo.JobSearchVO;
import com.recruitingwebsite.mapper.CompanyMapper;
import com.recruitingwebsite.service.IJobService;
import com.recruitingwebsite.utils.UserContext;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/job")
@Tag(name = "岗位管理", description = "岗位信息相关接口")
public class JobController {

    @Autowired
    private IJobService jobService;

    @Autowired
    private CompanyMapper companyMapper;

    @GetMapping("/search")
    @Operation(summary = "岗位分页搜索", description = "支持按关键词、地点、经验、学历、薪资范围等条件筛选岗位")
    public Result<PageInfo<JobSearchVO>> searchJobs(
            @Parameter(description = "页码，默认1") @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页条数，默认10") @RequestParam(defaultValue = "10") Integer pageSize,
            @Parameter(description = "搜索关键词（职位名称）") @RequestParam(required = false) String keyword,
            @Parameter(description = "工作地点") @RequestParam(required = false) String location,
            @Parameter(description = "经验要求") @RequestParam(required = false) String experience,
            @Parameter(description = "学历要求") @RequestParam(required = false) String education,
            @Parameter(description = "最低薪资") @RequestParam(required = false) BigDecimal salaryMin,
            @Parameter(description = "最高薪资") @RequestParam(required = false) BigDecimal salaryMax,
            @Parameter(description = "职位类型（关联job_tag）") @RequestParam(required = false) Long tag,
            @Parameter(description = "按公司筛选") @RequestParam(required = false) Long companyId) {
        JobQueryParam param = new JobQueryParam();
        param.setPageNum(pageNum);
        param.setPageSize(pageSize);
        param.setKeyword(keyword);
        param.setLocation(location);
        param.setExperience(experience);
        param.setEducation(education);
        param.setSalaryMin(salaryMin);
        param.setSalaryMax(salaryMax);
        param.setTag(tag);
        param.setCompanyId(companyId);

        PageInfo<JobSearchVO> result = jobService.searchJobs(param);
        return Result.ok(result);
    }

    @GetMapping("/list")
    @Operation(summary = "企业岗位列表", description = "HR视角，查询当前登录用户所属企业的岗位列表")
    public Result<PageInfo<HrJobListVO>> listHrJobs(
            @Parameter(description = "页码，默认1") @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页条数，默认10") @RequestParam(defaultValue = "10") Integer pageSize,
            @Parameter(description = "搜索关键词（岗位名称）") @RequestParam(required = false) String keyword,
            @Parameter(description = "岗位标签ID") @RequestParam(required = false) Long tag) {
        Long userId = UserContext.getUserId();
        Long companyId = companyMapper.selectByHrId(userId).getId();
        PageInfo<HrJobListVO> result = jobService.listHrJobs(companyId, pageNum, pageSize, keyword, tag);
        return Result.ok(result);
    }

    @GetMapping("/{jobId}")
    @Operation(summary = "获取岗位详情", description = "HR视角获取单个岗位的完整信息")
    public Result<HrJobListVO> getHrJobDetail(@PathVariable Long jobId) {
        HrJobListVO vo = jobService.getHrJobDetail(jobId);
        return Result.ok(vo);
    }

    @PostMapping
    @Operation(summary = "发布新岗位", description = "HR发布新岗位")
    public Result<Void> createJob(@RequestBody Job job) {
        Long userId = UserContext.getUserId();
        Long companyId = companyMapper.selectByHrId(userId).getId();
        job.setCompanyId(companyId);
        jobService.createHrJob(job);
        return Result.ok(null, "发布成功");
    }

    @PutMapping("/{jobId}")
    @Operation(summary = "修改岗位信息", description = "HR修改已有岗位信息")
    public Result<Void> updateJob(@PathVariable Long jobId, @RequestBody Job job) {
        job.setId(jobId);
        jobService.updateHrJob(job);
        return Result.ok(null, "修改成功");
    }

    @DeleteMapping("/{jobId}")
    @Operation(summary = "删除岗位", description = "HR删除岗位")
    public Result<Void> deleteJob(@PathVariable Long jobId) {
        jobService.deleteHrJob(jobId);
        return Result.ok(null, "删除成功");
    }
}
