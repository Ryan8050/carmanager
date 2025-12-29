package com.example.carmanager.controller;

import com.example.carmanager.entity.SysUser;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/role/manufacturer")
public class ManufacturerRoleController {
    @Resource
    private JdbcTemplate jdbcTemplate;

    // 查看本厂商仪表板（基于V_Manufacturer_Dashboard）
    @GetMapping("/dashboard")
    public List<Map<String, Object>> getDashboard(HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        String csNo = user.getRelNo(); // 关联厂商编号
        String sql = "SELECT * FROM V_Manufacturer_Dashboard WHERE \"厂商编号\" = ?";
        return jdbcTemplate.queryForList(sql, csNo);
    }

    // 查看本厂商库存分布（基于V_Inventory_Status）
    @GetMapping("/inventory")
    public List<Map<String, Object>> getInventory(HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        String csNo = user.getRelNo();
        String sql = "SELECT * FROM V_Inventory_Status WHERE \"厂商名称\" = (SELECT CS_NAME FROM CS WHERE CS_NO = ?)";
        return jdbcTemplate.queryForList(sql, csNo);
    }
}