package com.recruitingwebsite.service;

import com.recruitingwebsite.domain.dto.LoginDTO;
import com.recruitingwebsite.domain.dto.RegisterDTO;
import com.recruitingwebsite.domain.dto.UserUpdateDTO;
import com.recruitingwebsite.domain.vo.LoginVO;
import com.recruitingwebsite.domain.vo.UserVO;

public interface IUserService {
    LoginVO login(LoginDTO dto);

    void register(RegisterDTO dto);

    UserVO getUserInfo(Long userId);

    void updateUserInfo(UserUpdateDTO dto, Long userId);
}
