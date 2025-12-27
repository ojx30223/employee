package com.ssmbook2020.dao;

import com.ssmbook2020.entity.SysUser;
import org.apache.ibatis.annotations.Select;

public interface SysUserDao {

//     根据用户名查询用户
    @Select("SELECT id, username, password, real_name, create_time, status FROM sys_user WHERE username = #{username}")
    SysUser findByUsername(String username);
}