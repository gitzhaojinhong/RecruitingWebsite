package com.recruitingwebsite.controller;

import com.github.pagehelper.PageInfo;
import com.recruitingwebsite.domain.Result;
import com.recruitingwebsite.domain.dto.HrApplicationQueryParam;
import com.recruitingwebsite.domain.dto.InterviewCreateDTO;
import com.recruitingwebsite.domain.vo.HrApplicationDetailVO;
import com.recruitingwebsite.domain.vo.HrApplicationVO;
import com.recruitingwebsite.mapper.CompanyMapper;
import com.recruitingwebsite.service.IApplicationService;
import com.recruitingwebsite.service.IInterviewService;
import com.recruitingwebsite.utils.UserContext;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/hr")
@Tag(name = "HR简历管理", description = "HR视角的投递记录（简历收件箱）相关接口")
public class HrApplicationController {

    @Autowired
    private IApplicationService applicationService;

    @Autowired
    private IInterviewService interviewService;

    @Autowired
    private CompanyMapper companyMapper;

    @GetMapping("/applications")
    @Operation(summary = "条件查询投递记录（简历收件箱）", description = "HR视角，查询当前企业收到的投递记录")
    public Result<PageInfo<HrApplicationVO>> listHrApplications(
            @Parameter(description = "页码，默认1") @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页条数，默认10") @RequestParam(defaultValue = "10") Integer pageSize,
            @Parameter(description = "搜索关键词（岗位名称或求职者姓名）") @RequestParam(required = false) String keyword,
            @Parameter(description = "岗位标签ID") @RequestParam(required = false) Long tag,
            @Parameter(description = "状态筛选：1-待处理，2-已查看") @RequestParam(required = false) Integer status) {
        Long userId = UserContext.getUserId();
        Long companyId = companyMapper.selectByHrId(userId).getId();
        HrApplicationQueryParam param = new HrApplicationQueryParam();
        param.setPageNum(pageNum);
        param.setPageSize(pageSize);
        param.setKeyword(keyword);
        param.setTag(tag);
        param.setStatus(status);
        PageInfo<HrApplicationVO> result = applicationService.listHrApplications(companyId, param);
        return Result.ok(result);
    }

    @GetMapping("/applications/{applicationId}")
    @Operation(summary = "查看投递记录详情", description = "HR视角查看单条投递记录详情，含完整简历")
    public Result<HrApplicationDetailVO> getHrApplicationDetail(@PathVariable Long applicationId) {
        HrApplicationDetailVO vo = applicationService.getHrApplicationDetail(applicationId);
        return Result.ok(vo);
    }

    @PutMapping("/applications/{applicationId}/status")
    @Operation(summary = "标记为已查看", description = "将投递记录状态改为2（已查看）")
    public Result<Void> markAsReviewed(@PathVariable Long applicationId, @RequestBody Map<String, Integer> body) {
        Integer status = body.get("status");
        if (status == null || status != 2) {
            return Result.error(400, "状态参数错误，只支持2（已查看）", null);
        }
        applicationService.updateHrApplicationStatus(applicationId, status);
        return Result.ok(null, "操作成功");
    }

    @PostMapping("/interviews")
    @Operation(summary = "发起面试", description = "创建面试记录并将投递状态改为面试中")
    public Result<Void> createInterview(@RequestBody InterviewCreateDTO dto) {
        interviewService.createHrInterview(dto);
        return Result.ok(null, "面试安排成功");
    }
}
