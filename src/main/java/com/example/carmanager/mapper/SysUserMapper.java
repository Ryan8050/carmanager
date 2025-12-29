package com.example.carmanager.mapper;

import com.example.carmanager.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface SysUserMapper {
    // 按用户名查询用户（登录校验）
    @Select("SELECT * FROM sys_user WHERE user_id = #{userId} AND status = 1")
    SysUser getByUserId(String userId);
}