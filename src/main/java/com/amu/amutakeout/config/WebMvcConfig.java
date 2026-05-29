package com.amu.amutakeout.config;

import com.amu.amutakeout.Interceptor.AdminJwtInterceptor;
import com.amu.amutakeout.Interceptor.UserJwtInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    @Autowired
    private AdminJwtInterceptor adminJwtInterceptor;

    @Autowired
    private UserJwtInterceptor userJwtInterceptor;

    @Value("${sky.upload.path}")
    private String uploadPath;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:" + uploadPath);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(adminJwtInterceptor)
                .addPathPatterns("/admin/**")
                .excludePathPatterns("/admin/tokens");

        registry.addInterceptor(userJwtInterceptor)
                .addPathPatterns("/user/**")
                .excludePathPatterns(
                        "/user/tokens",
                        "/user/categories",
                        "/user/dishes",
                        "/user/setmeals",
                        "/user/setmeals/*/dishes",
                        "/user/shop-status"
                );
    }
}
