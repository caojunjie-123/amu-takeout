package com.amu.amutakeout.Interceptor;

import com.amu.amutakeout.JWTutils.JwtUtil;
import com.amu.amutakeout.Context.BaseContext;
import com.amu.amutakeout.JWTutils.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AdminJwtInterceptor implements HandlerInterceptor {

    @Value("${sky.jwt.admin-secret-key}")
    private String adminSecretKey;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {
        String token = request.getHeader("Authorization");

        if (token == null || token.isEmpty()) {
            token = request.getHeader("token");
        }

        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        try {

            Claims claims = JwtUtil.parseJWT(adminSecretKey, token);
            Long empId = Long.valueOf(claims.get("empId").toString());
            BaseContext.setCurrentId(empId);
            return true;
        } catch (Exception e) {
            response.setStatus(401);
            return false;
        }
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) {
        BaseContext.removeCurrentId();
    }
}