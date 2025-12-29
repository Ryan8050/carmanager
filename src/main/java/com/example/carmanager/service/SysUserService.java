package com.example.carmanager.service;

import com.example.carmanager.entity.SysUser;
import com.example.carmanager.mapper.SysUserMapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

@Service
public class SysUserService {
    @Resource
    private SysUserMapper sysUserMapper;

    // 登录校验：用户名+密码匹配
    public SysUser login(String userId, String password) {
        SysUser user = sysUserMapper.getByUserId(userId);
        if (user != null && user.getPassword().equals(password)) {
            return user; // 校验通过返回用户信息
        }
        return null; // 校验失败
    }
}