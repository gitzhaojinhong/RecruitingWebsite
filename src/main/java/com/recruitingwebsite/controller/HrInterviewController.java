package com.recruitingwebsite.controller;

import com.github.pagehelper.PageInfo;
import com.recruitingwebsite.domain.Result;
import com.recruitingwebsite.domain.dto.HrInterviewQueryParam;
import com.recruitingwebsite.domain.dto.InterviewResultDTO;
import com.recruitingwebsite.domain.dto.InterviewUpdateDTO;
import com.recruitingwebsite.domain.vo.HrInterviewDetailVO;
import com.recruitingwebsite.domain.vo.HrInterviewListVO;
import com.recruitingwebsite.mapper.CompanyMapper;
import com.recruitingwebsite.service.IInterviewService;
import com.recruitingwebsite.utils.UserContext;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hr")
@Tag(name = "HR面试管理", description = "HR视角的面试管理相关接口")
public class HrInterviewController {

    @Autowired
    private IInterviewService interviewService;

    @Autowired
    private CompanyMapper companyMapper;

    @GetMapping("/interviews")
    @Operation(summary = "条件查询面试记录列表", description = "HR视角，查询当前企业的面试记录")
    public Result<PageInfo<HrInterviewListVO>> listHrInterviews(
            @Parameter(description = "页码，默认1") @RequestParam(defaultValue = "1") Integer pageNum,
            @Parameter(description = "每页条数，默认10") @RequestParam(defaultValue = "10") Integer pageSize,
            @Parameter(description = "搜索关键词（岗位名称或求职者姓名）") @RequestParam(required = false) String keyword,
            @Parameter(description = "岗位标签ID") @RequestParam(required = false) Long tag,
            @Parameter(description = "面试状态筛选：0-待参加，1-确认参加，2-放弃参加，3-面试通过，4-面试淘汰") @RequestParam(required = false) Integer status) {
        Long userId = UserContext.getUserId();
        Long companyId = companyMapper.selectByHrId(userId).getId();
        HrInterviewQueryParam param = new HrInterviewQueryParam();
        param.setPageNum(pageNum);
        param.setPageSize(pageSize);
        param.setKeyword(keyword);
        param.setTag(tag);
        param.setStatus(status);
        PageInfo<HrInterviewListVO> result = interviewService.listHrInterviews(companyId, param);
        return Result.ok(result);
    }

    @GetMapping("/interviews/{interviewId}")
    @Operation(summary = "查看面试记录详情", description = "HR视角查看单条面试记录详情，含完整简历")
    public Result<HrInterviewDetailVO> getHrInterviewDetail(@PathVariable Long interviewId) {
        HrInterviewDetailVO vo = interviewService.getHrInterviewDetail(interviewId);
        return Result.ok(vo);
    }

    @PutMapping("/interviews/{interviewId}")
    @Operation(summary = "修改面试安排", description = "修改面试时间/地点/联系人")
    public Result<Void> updateHrInterviewInfo(@PathVariable Long interviewId, @RequestBody InterviewUpdateDTO dto) {
        interviewService.updateHrInterviewInfo(interviewId, dto);
        return Result.ok(null, "修改成功");
    }

    @PutMapping("/interviews/{interviewId}/result")
    @Operation(summary = "修改面试结果", description = "录用或淘汰候选人")
    public Result<Void> updateHrInterviewResult(@PathVariable Long interviewId, @RequestBody InterviewResultDTO dto) {
        if (dto.getStatus() == null || (dto.getStatus() != 3 && dto.getStatus() != 4)) {
            return Result.error(400, "状态参数错误，只支持3（面试通过）或4（面试淘汰）", null);
        }
        interviewService.updateHrInterviewResult(interviewId, dto);
        return Result.ok(null, "操作成功");
    }
}
