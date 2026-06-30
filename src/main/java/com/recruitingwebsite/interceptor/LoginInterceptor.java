package com.recruitingwebsite.interceptor;

import com.recruitingwebsite.utils.JwtUtil;
import com.recruitingwebsite.utils.UserContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import static com.recruitingwebsite.constant.LoginConstant.Authorization;

@Slf4j
@Component
public class LoginInterceptor implements HandlerInterceptor {
    // 请求处理之前执行
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1.从请求头获取用户信息
        String authorization = request.getHeader(Authorization);
        // 2.用户信息为空，放行
        if (authorization == null) {
            return true;
        }
        // 3.用户信息不为空，将用户信息保存到ThreadLocal中
        try {
            Long userId = JwtUtil.parseToken(authorization);
            UserContext.setUserId(userId);
        } catch (NumberFormatException e) {
            log.error("用户信息转换异常：{}", e.getMessage());
            return true;
        }
        return true;
    }

    // 在控制器处理后、视图渲染前执行
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    // 请求处理完成之后执行
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
        // 1.移除用户信息
        UserContext.removeUser();
    }
}
