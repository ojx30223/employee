package com.ssmbook2020.controller;

import com.ssmbook2020.entity.SysUser;
import com.ssmbook2020.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private SysUserService sysUserService;

    /**
     * 登录接口（仅处理登录，不影响原有接口）
     */
    @PostMapping("/doLogin")
    public Map<String, Object> doLogin(@RequestBody Map<String, String> loginParam, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        String username = loginParam.get("username");
        String password = loginParam.get("password");

        try {
            SysUser user = sysUserService.login(username, password);
            if (user != null) {
                // 登录成功：将用户信息存入Session（用于拦截器验证）
                session.setAttribute("loginUser", user);
                result.put("success", true);
                result.put("message", "登录成功");
            } else {
                result.put("success", false);
                result.put("message", "用户名/密码错误，或账号已禁用");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "登录失败：" + e.getMessage());
        }
        return result;
    }
}