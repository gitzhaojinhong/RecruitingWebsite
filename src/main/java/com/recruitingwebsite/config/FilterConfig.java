package com.recruitingwebsite.config;

import com.recruitingwebsite.filter.LoginFilter;
import jakarta.servlet.Filter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<Filter> addLoginFilter() {
        // 添加过滤器
        LoginFilter loginFilter = new LoginFilter();
        FilterRegistrationBean<Filter> bean = new FilterRegistrationBean<>();
        bean.setFilter(loginFilter);
        bean.addUrlPatterns("/*");
        return bean;

    }
}
