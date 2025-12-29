package com.example.carmanager.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        
        // 1. 允许的来源：精确到你的前端地址
        config.addAllowedOrigin("http://localhost:8080");
        
        // 2. 允许发送Cookie
        config.setAllowCredentials(true);
        
        // 3. 允许的请求方法
        config.addAllowedMethod("*");
        
        // 4. 允许的请求头
        config.addAllowedHeader("*");
        
        // 对所有路径应用此配置
        source.registerCorsConfiguration("/**", config);
        
        return new CorsFilter(source);
    }
}