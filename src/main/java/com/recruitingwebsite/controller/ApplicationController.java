package com.recruitingwebsite.controller;

import com.recruitingwebsite.domain.Result;
import com.recruitingwebsite.domain.dto.ApplicationApplyDTO;
import com.recruitingwebsite.domain.dto.ApplicationQueryParam;
import com.recruitingwebsite.domain.vo.ApplicationMyListVO;
import com.recruitingwebsite.service.IApplicationService;
import com.recruitingwebsite.utils.UserContext;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/application")
@Tag(name = "投递管理", description = "岗位投递相关接口")
public class ApplicationController {

    @Autowired
    private IApplicationService applicationService;

    @PostMapping
    @Operation(summary = "立即投递", description = "投递简历到指定岗位")
    public Result<Void> apply(@Validated @RequestBody ApplicationApplyDTO dto) {
        Long userId = UserContext.getUserId();
        applicationService.apply(dto, userId);
        return Result.ok(200, "投递成功", null);
    }

    @GetMapping("/my-list")
    @Operation(summary = "我的投递记录列表", description = "分页查询当前用户的投递记录")
    public Result<PageInfo<ApplicationMyListVO>> listMyApplications(ApplicationQueryParam param) {
        Long userId = UserContext.getUserId();
        PageInfo<ApplicationMyListVO> result = applicationService.listMyApplications(userId, param);
        return Result.ok(result);
    }
}
