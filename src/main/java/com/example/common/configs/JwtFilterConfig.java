package com.example.common.configs;

import com.example.auth.AuthRepository;
import com.example.common.filters.JwtFilter;
import com.example.common.modules.JwtService;
import com.example.common.modules.RedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class JwtFilterConfig {
    private final JwtService jwtService;
    private final RedisService redisService;
    private final AuthRepository authRepository;

    @Bean
    public FilterRegistrationBean<JwtFilter> jwtFilter() {
        FilterRegistrationBean<JwtFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new JwtFilter(this.jwtService, this.redisService, this.authRepository));
        registrationBean.addUrlPatterns("/*"); // 필터를 적용할 URL 패턴을 지정합니다.

        return registrationBean;
    }
}
