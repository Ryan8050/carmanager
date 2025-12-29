package com.example.carmanager.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/role/warehouse")
public class WarehouseRoleController {
    @Resource
    private JdbcTemplate jdbcTemplate;

    // 查看仓库管理视图（基于V_Warehouse_Manager）
    @GetMapping("/manager")
    public List<Map<String, Object>> getWarehouseManager() {
        String sql = "SELECT * FROM V_Warehouse_Manager";
        return jdbcTemplate.queryForList(sql);
    }

    // 查看库存状态（基于V_Inventory_Status）
    @GetMapping("/inventory")
    public List<Map<String, Object>> getInventoryStatus() {
        String sql = "SELECT * FROM V_Inventory_Status";
        return jdbcTemplate.queryForList(sql);
    }
}