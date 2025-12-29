package com.example.carmanager.controller;

import com.example.carmanager.entity.SysUser;
import com.example.carmanager.service.CustomerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/role/customer")
public class CustomerRoleController {
    private static final Logger log = LoggerFactory.getLogger(CustomerRoleController.class);

    @Resource
    private JdbcTemplate jdbcTemplate;

    @Resource
    private CustomerService customerService;

    // 查看个人信息+订单（基于V_Customer_Personal）
    @GetMapping("/personal")
    public List<Map<String, Object>> getPersonalInfo(HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        if (user == null) {
            return Collections.emptyList();
        }
        String kNo = user.getRelNo(); // 关联客户编号
        // 只查询当前客户数据
        String sql = "SELECT * FROM V_Customer_Personal WHERE \"客户编号\" = ?";
        try {
            return jdbcTemplate.queryForList(sql, kNo);
        } catch (Exception e) {
            log.warn("查询视图失败，尝试直接查询客户表: {}", e.getMessage());
            // 如果视图不存在，返回空列表，前端会尝试直接查询客户信息
            return Collections.emptyList();
        }
    }

    // 查看可购买车辆（车辆+厂商名称+价格）
    @GetMapping("/cars")
    public List<Map<String, Object>> getAvailableCars() {
        String sql = "SELECT CAR.CAR_NO as carNo, CAR.CAR_NAME as carName, " +
                     "CS.CS_NO as csNo, CS.CS_NAME as csName, CAR.PRICE as price " +
                     "FROM CAR JOIN CS ON CAR.CS_NO = CS.CS_NO ORDER BY CAR.CAR_NO";
        return jdbcTemplate.queryForList(sql);
    }

    // 获取当前客户的订单列表（关联车辆和厂商信息）
    @GetMapping("/myOrders")
    public List<Map<String, Object>> getMyOrders(HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        if (user == null) {
            return Collections.emptyList();
        }
        String kNo = user.getRelNo();
        log.info("查询客户订单列表：客户编号={}", kNo);
        
        String sql = "SELECT D.D_NO as dNo, D.K_NO as kNo, D.CAR_NO as carNo, " +
                     "CAR.CAR_NAME as carName, CS.CS_NAME as csName, CAR.PRICE as price, " +
                     "D.D_DATA as orderDate, D.H_DATA as deliveryDate, D.D_ADD as dAdd " +
                     "FROM D JOIN CAR ON D.CAR_NO = CAR.CAR_NO " +
                     "JOIN CS ON D.CS_NO = CS.CS_NO " +
                     "WHERE D.K_NO = ? ORDER BY D.D_DATA DESC";
        return jdbcTemplate.queryForList(sql, kNo);
    }

    // 创建订单
    @PostMapping("/createOrder")
    public String createOrder(@RequestParam String carNo, 
                             @RequestParam String csNo,
                             @RequestParam String kNo,
                             @RequestParam String dAdd,
                             @RequestParam String orderDate,
                             HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        if (user == null || !user.getRelNo().equals(kNo)) {
            return "创建失败：无权操作";
        }

        log.info("创建订单：客户编号={}, 车辆编号={}, 厂商编号={}", kNo, carNo, csNo);
        
        try {
            // 生成订单号（简单方式：时间戳）
            String dNo = "D" + System.currentTimeMillis();
            
            // 解析日期
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date dData = sdf.parse(orderDate);
            
            return customerService.createOrder(dNo, kNo, csNo, carNo, dData, dAdd);
        } catch (Exception e) {
            log.error("创建订单失败", e);
            return "创建失败：" + e.getMessage();
        }
    }
}