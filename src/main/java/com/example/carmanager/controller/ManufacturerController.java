package com.example.carmanager.controller;

import com.example.carmanager.entity.Car;
import com.example.carmanager.entity.Manufacturer;
import com.example.carmanager.entity.SysUser;
import com.example.carmanager.service.ManufacturerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/manufacturer")
public class ManufacturerController {
    private static final Logger log = LoggerFactory.getLogger(ManufacturerController.class);

    @Resource
    private ManufacturerService manufacturerService;

    @PostMapping("/add")
    public String add(@RequestBody Manufacturer manufacturer) {
        log.info("新增厂商参数：{}", manufacturer);
        if (manufacturer.getCsNo() == null || manufacturer.getCsNo().trim().isEmpty()) {
            return "新增失败：厂商编号不能为空";
        }
        int rows = manufacturerService.add(manufacturer);
        return rows > 0 ? "添加成功" : "添加失败";
    }

    @GetMapping("/list")
    public List<Manufacturer> list() {
        return manufacturerService.listAll();
    }

    @GetMapping("/{csNo}")
    public Manufacturer getById(@PathVariable String csNo) {
        log.info("查询厂商编号：{}", csNo);
        return manufacturerService.getById(csNo);
    }

    @GetMapping("/search")
    public List<Manufacturer> search(@RequestParam String keyword) {
        log.info("搜索厂商关键词：{}", keyword);
        return manufacturerService.search(keyword);
    }

    @PutMapping("/update")
    public String update(@RequestBody Manufacturer manufacturer) {
        log.info("更新厂商参数：{}", manufacturer);
        int rows = manufacturerService.update(manufacturer);
        return rows > 0 ? "更新成功" : "更新失败";
    }

    @DeleteMapping("/{csNo}")
    public String delete(@PathVariable String csNo) {
        log.info("删除厂商编号：{}", csNo);
        int rows = manufacturerService.delete(csNo);
        return rows > 0 ? "删除成功" : "删除失败";
    }

    // -------------------------- 厂商管理员专属接口 --------------------------

    /**
     * 获取当前厂商的车辆列表
     */
    @GetMapping("/myCars")
    public List<Car> getMyCars(HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        String csNo = user != null ? user.getRelNo() : null;
        log.info("查询厂商车辆列表：厂商编号={}", csNo);
        return manufacturerService.getCarsByManufacturer(csNo);
    }

    /**
     * 添加车辆（当前厂商）
     */
    @PostMapping("/addCar")
    public String addCar(@RequestBody Car car, HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        String csNo = user != null ? user.getRelNo() : null;
        if (csNo == null) {
            return "添加失败：无法获取厂商信息";
        }
        car.setCsNo(csNo);
        log.info("添加车辆：{}", car);
        int rows = manufacturerService.addCar(car);
        return rows > 0 ? "添加成功" : "添加失败";
    }

    /**
     * 更新车辆
     */
    @PutMapping("/updateCar")
    public String updateCar(@RequestBody Car car, HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        String csNo = user != null ? user.getRelNo() : null;
        if (csNo == null || !csNo.equals(car.getCsNo())) {
            return "更新失败：无权操作此车辆";
        }
        log.info("更新车辆：{}", car);
        int rows = manufacturerService.updateCar(car);
        return rows > 0 ? "更新成功" : "更新失败";
    }

    /**
     * 获取当前厂商的订单列表
     */
    @GetMapping("/myOrders")
    public List<Map<String, Object>> getMyOrders(HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        String csNo = user != null ? user.getRelNo() : null;
        log.info("查询厂商订单列表：厂商编号={}", csNo);
        return manufacturerService.getOrdersByManufacturer(csNo);
    }

    /**
     * 获取当前厂商的销售统计
     */
    @GetMapping("/sales")
    public List<Map<String, Object>> getSales(HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        String csNo = user != null ? user.getRelNo() : null;
        log.info("查询厂商销售统计：厂商编号={}", csNo);
        return manufacturerService.getSalesByManufacturer(csNo);
    }

    /**
     * 获取统计信息（车辆数、销售数、收入、利润）
     */
    @GetMapping("/statistics")
    public Map<String, Object> getStatistics(HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        String csNo = user != null ? user.getRelNo() : null;
        log.info("查询厂商统计信息：厂商编号={}", csNo);
        return manufacturerService.getStatistics(csNo);
    }

    /**
     * 获取厂商信息（用于仪表板）
     */
    @GetMapping("/info")
    public Manufacturer getInfo(HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        String csNo = user != null ? user.getRelNo() : null;
        if (csNo != null) {
            return manufacturerService.getById(csNo);
        }
        return null;
    }

    /**
     * 获取厂商的车辆列表（用于仪表板）
     */
    @GetMapping("/cars")
    public List<Car> getCars(HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        String csNo = user != null ? user.getRelNo() : null;
        return manufacturerService.getCarsByManufacturer(csNo);
    }

    /**
     * 获取厂商的库存分布（用于仪表板）
     */
    @GetMapping("/inventory")
    public List<Map<String, Object>> getInventory(HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        String csNo = user != null ? user.getRelNo() : null;
        return manufacturerService.getInventoryByManufacturer(csNo);
    }

    /**
     * 获取厂商的订单列表（用于仪表板）
     */
    @GetMapping("/orders")
    public List<Map<String, Object>> getOrders(HttpSession session) {
        SysUser user = (SysUser) session.getAttribute("loginUser");
        String csNo = user != null ? user.getRelNo() : null;
        return manufacturerService.getOrdersByManufacturer(csNo);
    }
}