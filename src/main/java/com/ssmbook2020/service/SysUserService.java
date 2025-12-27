// SysUserService.java
package com.ssmbook2020.service;

import com.ssmbook2020.entity.SysUser;

public interface SysUserService {

//      登录验证（仅验证，不改动原有业务）

    SysUser login(String username, String password);
}