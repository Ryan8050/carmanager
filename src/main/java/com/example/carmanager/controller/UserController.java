package com.example.carmanager.controller;

import com.example.carmanager.entity.SysUser;
import com.example.carmanager.service.SysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    private final SysUserService userService;

    public UserController(SysUserService userService) {
        this.userService = userService;
    }

    // 登录接口：添加日志，确认Session是否存了用户
    @PostMapping("/login")
    public String login(@RequestParam String userId, @RequestParam String password, HttpSession session) {
        log.info("用户登录：userId={}", userId);
        SysUser user = userService.login(userId, password);
        if (user != null) {
            session.setAttribute("loginUser", user);
            // 新增日志：打印Session中刚存入的用户信息
            log.info("Session存入用户成功：user={}", user.getUserId() + "，role=" + user.getRole());
            return "登录成功:" + user.getRole();
        }
        return "登录失败：用户名或密码错误";
    }

    // 获取当前用户接口：添加日志，确认Session是否能取到用户
    @GetMapping("/current")
    public SysUser getCurrentUser(HttpSession session) {
        SysUser loginUser = (SysUser) session.getAttribute("loginUser");
        // 新增日志：打印从Session中取出的用户信息
        log.info("Session取出用户：loginUser={}", loginUser == null ? "null" : (loginUser.getUserId() + "，role=" + loginUser.getRole()));
        return loginUser;
    }

    // 退出接口保持不变
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("loginUser");
        return "退出成功";
    }
}