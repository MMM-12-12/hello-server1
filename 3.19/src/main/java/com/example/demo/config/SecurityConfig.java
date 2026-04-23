package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .cors(Customizer.withDefaults()) // 开启全局CORS配置
            .csrf(csrf -> csrf.disable()) // 关闭 CSRF 防护，前后端分离场景常用
            .sessionManagement(session -> // 配置 Session 管理策略，设置无状态
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .authorizeHttpRequests(auth -> auth // 重点：配置接口访问规则
                .requestMatchers(HttpMethod.POST, "/api/users").permitAll() // 放行注册接口
                .requestMatchers(HttpMethod.POST, "/api/users/login").permitAll() // 放行登录接口
                .anyRequest().authenticated() // 其他所有请求都必须先认证
            )
            .formLogin(form -> form.disable()) // 关闭 Spring Security 自带的登录页
            .httpBasic(httpBasic -> httpBasic.disable()); // 关闭 httpBasic 认证

        return http.build();
    }
}
