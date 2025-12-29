package com.example.carmanager.config; // 确保包名是 config

import com.example.carmanager.entity.SysUser;
import org.springframework.web.servlet.HandlerInterceptor;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class PermissionInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        SysUser loginUser = (SysUser) session.getAttribute("loginUser");

        if (loginUser == null) {
            response.setContentType("text/plain;charset=UTF-8");
            response.getWriter().write("无权限访问：用户未登录");
            return false;
        }

        String requestURI = request.getRequestURI();

        switch (loginUser.getRole()) {
            case "ADMIN":
                return true;
            case "WAREHOUSE":
                if (requestURI.startsWith("/api/warehouse") || requestURI.startsWith("/api/manufacturer") || requestURI.startsWith("/api/car")) {
                    return true;
                }
                break;
            case "MANUFACTURER":
                if (requestURI.startsWith("/api/manufacturer") || requestURI.startsWith("/api/sales")) {
                    return true;
                }
                break;
            case "CUSTOMER":
                if (requestURI.startsWith("/api/customer") || requestURI.startsWith("/api/order")) {
                    return true;
                }
                break;
            default:
                break;
        }

        response.setContentType("text/plain;charset=UTF-8");
        response.getWriter().write("无权限访问：用户角色不允许");
        return false;
    }
}