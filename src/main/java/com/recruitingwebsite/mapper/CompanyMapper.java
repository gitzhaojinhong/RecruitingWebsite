package com.recruitingwebsite.mapper;

import com.recruitingwebsite.domain.po.Company;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyMapper {
    List<Company> searchCompanies(@Param("keyword") String keyword,
                                  @Param("tagId") Long tagId,
                                  @Param("size") String size,
                                  @Param("location") String location);

    Company selectByPrimaryKeyWithJoin(Long id);

    Company selectByHrId(@Param("hrId") Long hrId);

    Company selectByHrIdWithJoin(@Param("hrId") Long hrId);

    int insertSelective(Company record);

    int updateByHrId(Company record);
}
