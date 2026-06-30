package com.recruitingwebsite.mapper;

import com.recruitingwebsite.domain.po.Application;
import com.recruitingwebsite.domain.vo.HrApplicationDetailVO;
import com.recruitingwebsite.domain.vo.HrApplicationVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationMapper {
    int insertSelective(Application record);

    List<Application> selectByJobseekerIdWithJoin(@Param("jobseekerId") Long jobseekerId,
                                                    @Param("status") Integer status);

    List<HrApplicationVO> selectHrList(@Param("companyId") Long companyId,
                                        @Param("keyword") String keyword,
                                        @Param("tagId") Long tagId,
                                        @Param("status") Integer status);

    HrApplicationDetailVO selectHrDetail(@Param("applicationId") Long applicationId);

    int updateStatusById(@Param("id") Long id, @Param("status") Integer status);
}
