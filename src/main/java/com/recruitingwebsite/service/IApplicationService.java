package com.recruitingwebsite.service;

import com.recruitingwebsite.domain.dto.ApplicationApplyDTO;
import com.recruitingwebsite.domain.dto.ApplicationQueryParam;
import com.recruitingwebsite.domain.dto.HrApplicationQueryParam;
import com.recruitingwebsite.domain.po.Application;
import com.recruitingwebsite.domain.vo.ApplicationMyListVO;
import com.recruitingwebsite.domain.vo.HrApplicationDetailVO;
import com.recruitingwebsite.domain.vo.HrApplicationVO;
import com.github.pagehelper.PageInfo;

public interface IApplicationService {
    void apply(ApplicationApplyDTO dto, Long jobseekerId);

    PageInfo<ApplicationMyListVO> listMyApplications(Long jobseekerId, ApplicationQueryParam param);

    PageInfo<HrApplicationVO> listHrApplications(Long companyId, HrApplicationQueryParam param);

    HrApplicationDetailVO getHrApplicationDetail(Long applicationId);

    void updateHrApplicationStatus(Long applicationId, Integer status);
}
