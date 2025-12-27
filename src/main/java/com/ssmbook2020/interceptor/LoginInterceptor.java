package com.ssmbook2020.interceptor;

import com.ssmbook2020.pattern.singleton.LibraryContext;
import com.ssmbook2020.entity.User;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * 登录拦截器
 * 拦截需要登录权限的接口，未登录用户禁止访问
 */
public class LoginInterceptor implements HandlerInterceptor {

    /**
     * 预处理（核心拦截逻辑，请求处理前执行）
     * @return true-放行 false-拦截
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1. 放行OPTIONS预检请求（解决跨域）
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_OK);
            return true;
        }

        // 2. 定义免登录白名单（登录/注册接口直接放行）
        String requestURI = request.getRequestURI();
        if (requestURI.contains("/api/users/login") || requestURI.contains("/api/users/register")) {
            return true;
        }

        // 3. 校验登录状态（优先从单例上下文获取，兜底从Session获取）
        User currentUser = LibraryContext.getInstance().getCurrentUser();
        if (currentUser == null) {
            HttpSession session = request.getSession(false); // 不创建新Session
            if (session != null) {
                currentUser = (User) session.getAttribute("loginUser");
            }
        }

        // 4. 未登录则拦截，返回401状态码
        if (currentUser == null) {
            response.setContentType("application/json;charset=UTF-8");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401未授权
            response.getWriter().write("{\"code\":401,\"msg\":\"请先登录\",\"data\":null}");
            return false;
        }

        // 5. 已登录则放行
        return true;
    }

    /**
     * 请求处理后、视图渲染前执行（此处无需处理）
     */
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

    /**
     * 视图渲染后执行（此处无需处理）
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }
}