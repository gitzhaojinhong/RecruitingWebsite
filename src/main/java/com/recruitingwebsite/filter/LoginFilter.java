package com.recruitingwebsite.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;

public class LoginFilter implements Filter {
    // 白名单：无需登录直接放行的路径
    private static final String[] WHITE_LIST = {
            "/user/login",
            "/user/register",
            "/static/",
            "/index"
    };

    // 判断当前路径是否在白名单
    private boolean isWhiteList(String path) {
        for (String url : WHITE_LIST) {
            if (path.startsWith(url)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        String path = req.getServletPath();

        // 白名单直接放行，进入拦截器
        if (isWhiteList(path)) {
            filterChain.doFilter(request, response);
            return;
        }

        // TODO 非白名单，拦截，进入登录页面
        filterChain.doFilter(request, response);
    }
}
