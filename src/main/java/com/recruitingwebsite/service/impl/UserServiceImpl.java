package com.recruitingwebsite.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.recruitingwebsite.domain.dto.LoginDTO;
import com.recruitingwebsite.domain.dto.RegisterDTO;
import com.recruitingwebsite.domain.dto.UserUpdateDTO;
import com.recruitingwebsite.domain.po.User;
import com.recruitingwebsite.domain.vo.LoginVO;
import com.recruitingwebsite.domain.vo.UserVO;
import com.recruitingwebsite.enums.ResultCodeEnum;
import com.recruitingwebsite.enums.UserRoleEnum;
import com.recruitingwebsite.exception.BusinessException;
import com.recruitingwebsite.mapper.UserMapper;
import com.recruitingwebsite.service.IUserService;
import com.recruitingwebsite.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public LoginVO login(LoginDTO dto) {
        User user = userMapper.selectByUsername(dto.getUsername());
        if (user == null) {
            throw new BusinessException(ResultCodeEnum.USER_ERROR);
        }
        if (!dto.getPassword().equals(user.getPassword())) {
            throw new BusinessException(ResultCodeEnum.USER_ERROR);
        }
        if (user.getRole() != UserRoleEnum.getByCode(dto.getRole())) {
            throw new BusinessException(ResultCodeEnum.USER_ERROR);
        }
        String token = JwtUtil.createToken(user.getId());
        LoginVO vo = new LoginVO();
        vo.setToken(token);
        return vo;
    }

    @Override
    public void register(RegisterDTO dto) {
        User existUser = userMapper.selectByUsername(dto.getUsername());
        if (existUser != null) {
            throw new BusinessException(ResultCodeEnum.PARAM_ERROR, "用户名已存在");
        }
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setRole(UserRoleEnum.getByCode(dto.getRole()));
        userMapper.insert(user);
    }

    @Override
    public UserVO getUserInfo(Long userId) {
        User po = userMapper.selectByPrimaryKey(userId);
        UserVO vo = BeanUtil.copyProperties(po, UserVO.class);
        if (po.getRole() != null) {
            vo.setRole(po.getRole().getCode());
        }
        return vo;
    }

    @Override
    public void updateUserInfo(UserUpdateDTO dto, Long userId) {
        User user = new User();
        user.setId(userId);
        BeanUtil.copyProperties(dto, user);
        userMapper.updateByPrimaryKeySelective(user);
    }
}
