package com.example.carmanager.config;

// !!! 请删除或注释掉下面这行错误的 import 语句 !!!
// import com.example.carmanager.interceptor.PermissionInterceptor; 

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new PermissionInterceptor()) // 因为在同一个包，可以直接使用
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/user/login", "/api/user/logout", "/api/user/current");
    }
}