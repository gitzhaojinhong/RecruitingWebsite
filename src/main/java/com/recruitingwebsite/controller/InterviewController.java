package com.recruitingwebsite.controller;

import com.recruitingwebsite.domain.Result;
import com.recruitingwebsite.domain.dto.InterviewQueryParam;
import com.recruitingwebsite.domain.vo.InterviewMyListVO;
import com.recruitingwebsite.service.IInterviewService;
import com.recruitingwebsite.utils.UserContext;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/interview")
@Tag(name = "面试管理", description = "面试通知相关接口")
public class InterviewController {

    @Autowired
    private IInterviewService interviewService;

    @GetMapping("/my-list")
    @Operation(summary = "面试通知列表", description = "分页查询当前用户的面试通知")
    public Result<PageInfo<InterviewMyListVO>> listMyInterviews(InterviewQueryParam param) {
        Long userId = UserContext.getUserId();
        PageInfo<InterviewMyListVO> result = interviewService.listMyInterviews(userId, param);
        return Result.ok(result);
    }

    @PutMapping("/{interviewId}/status")
    @Operation(summary = "确认参加面试", description = "确认参加指定面试")
    public Result<Void> confirmInterview(@PathVariable Long interviewId) {
        interviewService.confirmInterview(interviewId);
        return Result.ok(200, "确认成功", null);
    }

    @PutMapping("/{interviewId}/abandon")
    @Operation(summary = "放弃参加面试", description = "放弃参加指定面试")
    public Result<Void> abandonInterview(@PathVariable Long interviewId) {
        interviewService.abandonInterview(interviewId);
        return Result.ok(200, "已放弃参加", null);
    }
}
