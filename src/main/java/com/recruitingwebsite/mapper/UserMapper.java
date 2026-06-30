package com.recruitingwebsite.mapper;

import com.recruitingwebsite.domain.po.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserMapper {
    User selectByPrimaryKey(Long id);

    User selectByUsername(String username);

    int insert(User record);

    int updateByPrimaryKeySelective(User record);
}
