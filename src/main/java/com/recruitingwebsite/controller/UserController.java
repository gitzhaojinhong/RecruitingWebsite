package com.recruitingwebsite.controller;

import com.recruitingwebsite.domain.Result;
import com.recruitingwebsite.domain.dto.LoginDTO;
import com.recruitingwebsite.domain.dto.RegisterDTO;
import com.recruitingwebsite.domain.dto.UserUpdateDTO;
import com.recruitingwebsite.domain.vo.LoginVO;
import com.recruitingwebsite.domain.vo.UserVO;
import com.recruitingwebsite.service.IUserService;
import com.recruitingwebsite.utils.UserContext;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@Tag(name = "用户管理", description = "用户认证与个人信息相关接口")
public class UserController {

    @Autowired
    private IUserService userService;

    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "用户名密码登录，返回JWT Token")
    public Result<LoginVO> login(@Validated @RequestBody LoginDTO dto) {
        LoginVO result = userService.login(dto);
        return Result.ok(200, "登录成功", result);
    }

    @PostMapping("/register")
    @Operation(summary = "用户注册", description = "新用户注册，区分求职者和HR角色")
    public Result<Void> register(@Validated @RequestBody RegisterDTO dto) {
        userService.register(dto);
        return Result.ok(200, "注册成功", null);
    }

    @GetMapping("/info")
    @Operation(summary = "查看个人信息", description = "获取当前登录用户的个人信息")
    public Result<UserVO> getUserInfo() {
        Long userId = UserContext.getUserId();
        UserVO result = userService.getUserInfo(userId);
        return Result.ok(result);
    }

    @PutMapping("/info")
    @Operation(summary = "修改个人信息", description = "更新当前登录用户的个人信息")
    public Result<Void> updateUserInfo(@RequestBody UserUpdateDTO dto) {
        Long userId = UserContext.getUserId();
        userService.updateUserInfo(dto, userId);
        return Result.ok(200, "修改成功", null);
    }
}
