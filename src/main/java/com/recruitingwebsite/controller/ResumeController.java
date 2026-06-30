package com.recruitingwebsite.controller;

import com.recruitingwebsite.domain.Result;
import com.recruitingwebsite.domain.dto.ResumeCreateDTO;
import com.recruitingwebsite.domain.dto.ResumeUpdateDTO;
import com.recruitingwebsite.domain.vo.ResumeVO;
import com.recruitingwebsite.service.IResumeService;
import com.recruitingwebsite.utils.UserContext;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resume")
@Tag(name = "简历管理", description = "简历信息相关接口")
public class ResumeController {

    @Autowired
    private IResumeService resumeService;

    @GetMapping("/my-list")
    @Operation(summary = "查询我的简历列表", description = "获取当前登录用户的所有简历")
    public Result<List<ResumeVO>> listMyResumes() {
        Long userId = UserContext.getUserId();
        List<ResumeVO> result = resumeService.listMyResumes(userId);
        return Result.ok(result);
    }

    @PostMapping
    @Operation(summary = "创建简历", description = "为当前登录用户创建新简历")
    public Result<Void> createResume(@Validated @RequestBody ResumeCreateDTO dto) {
        Long userId = UserContext.getUserId();
        resumeService.createResume(dto, userId);
        return Result.ok(200, "创建成功", null);
    }

    @PutMapping("/{resumeId}")
    @Operation(summary = "修改简历", description = "根据ID修改简历信息")
    public Result<Void> updateResume(@PathVariable Long resumeId, @RequestBody ResumeUpdateDTO dto) {
        resumeService.updateResume(resumeId, dto);
        return Result.ok(200, "修改成功", null);
    }

    @DeleteMapping("/{resumeId}")
    @Operation(summary = "删除简历", description = "根据ID删除简历")
    public Result<Void> deleteResume(@PathVariable Long resumeId) {
        resumeService.deleteResume(resumeId);
        return Result.ok(200, "删除成功", null);
    }
}
