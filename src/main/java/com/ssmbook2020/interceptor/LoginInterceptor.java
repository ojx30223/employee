package com.ssmbook2020.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 获取session
        HttpSession session = request.getSession();

        // 判断是否登录
        if (session.getAttribute("loginUser") != null) {
            return true; // 已登录，放行
        }

        // 未登录，判断是否是ajax请求
        if (request.getHeader("X-Requested-With") != null &&
                "XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
            // ajax请求，返回json
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write("{\"success\":false,\"message\":\"请先登录\"}");
        } else {
            // 普通请求，重定向到登录页
            response.sendRedirect(request.getContextPath() + "/login.html");
        }

        return false;
    }
}