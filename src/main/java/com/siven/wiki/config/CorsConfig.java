package com.siven.wiki.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // 添加全局CORS配置
        registry.addMapping("/**")  // 允许所有请求访问
        .allowedOriginPatterns("*") // 允许所有域访问资源
        .allowedHeaders(CorsConfiguration.ALL) // 允许所有类型的请求头
        .allowedMethods(CorsConfiguration.ALL) // 允许所有HTTP方法
        .allowCredentials(true) // 允许携带凭据的请求
        .maxAge(3600); // 1小时内不需要再预检（前端先发OPTIONS请求，检查接口是否存在）

    }

}
