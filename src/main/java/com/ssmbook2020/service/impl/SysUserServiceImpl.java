package com.ssmbook2020.service.impl;

import com.ssmbook2020.dao.SysUserDao;
import com.ssmbook2020.entity.SysUser;
import com.ssmbook2020.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

@Service
public class SysUserServiceImpl implements SysUserService {

    @Autowired
    private SysUserDao sysUserDao;

    @Override
    public SysUser login(String username, String password) {
        // 1. 查询用户是否存在
        SysUser user = sysUserDao.findByUsername(username);
        if (user == null) {
            return null; // 用户不存在
        }

        // 2. 验证账号状态（1=正常，0=禁用）
        if (user.getStatus() != 1) {
            return null; // 账号禁用
        }

        // 3. MD5验证密码（匹配数据库中加密后的密码）
        String md5Pwd = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!md5Pwd.equals(user.getPassword())) {
            return null; // 密码错误
        }

        // 验证通过，返回用户信息（不含密码，增强安全性）
        user.setPassword(null);
        return user;
    }
}