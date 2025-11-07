package com.springboot_tutti_frutti.springboot_tutti_frutti.configuracion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.springboot_tutti_frutti.springboot_tutti_frutti.interceptores.AutorizadorInterceptor;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private AutorizadorInterceptor autorizadorInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(autorizadorInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/", "/css/**", "/js/**", "/images/**", "/error");
    }
}