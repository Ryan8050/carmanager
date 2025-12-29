package com.example.carmanager.entity;

import java.io.Serializable;

/**
 * 用户实体类
 * 关键：实现了 Serializable 接口，使其对象可以被序列化后存入 HttpSession。
 */
public class SysUser implements Serializable {

    // 1. 新增：实现 Serializable 接口
    // 这是解决 Session 中无法保存对象的核心。

    // 2. 新增：添加一个序列化版本号（强烈建议）
    // 这可以确保在类结构发生微小变化时，旧的 Session 数据仍然可以被正确读取。
    private static final long serialVersionUID = 1L;

    // --- 以下是你原有的字段和方法 ---

    private String userId;   // 登录用户名（主键）
    private String password; // 密码
    private String role;     // 角色：ADMIN/WAREHOUSE/MANUFACTURER/CUSTOMER
    private String relNo;    // 关联编号（csNo/kNo）
    private Integer status;  // 状态

    // GET/SET 方法
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getRelNo() { return relNo; }
    public void setRelNo(String relNo) { this.relNo = relNo; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
}