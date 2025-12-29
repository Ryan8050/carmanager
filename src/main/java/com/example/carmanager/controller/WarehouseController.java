package com.example.carmanager.controller;

import com.example.carmanager.entity.Inventory;
import com.example.carmanager.entity.Warehouse;
import com.example.carmanager.service.WarehouseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/api/warehouse")
// 删除@CrossOrigin：与全局CORS配置冲突，全局配置已在CorsConfig中实现
public class WarehouseController {
    private static final Logger log = LoggerFactory.getLogger(WarehouseController.class);
    @Resource
    private WarehouseService warehouseService;

    // 原有接口：新增仓库（保留）
    @PostMapping("/add")
    public String add(@RequestBody Warehouse warehouse) {
        log.info("新增仓库参数：{}", warehouse);
        if (warehouse.getCkNo() == null || warehouse.getCkNo().trim().isEmpty()) {
            return "新增失败：仓库编号不能为空";
        }
        int rows = warehouseService.add(warehouse);
        return rows > 0 ? "添加成功" : "添加失败";
    }

    // 原有接口：查询所有仓库（供前端下拉框使用，保留）
    @GetMapping("/list")
    public List<Warehouse> list() {
        return warehouseService.listAll();
    }

    // 原有接口：查询单个仓库（保留）
    @GetMapping("/{ckNo}")
    public Warehouse getById(@PathVariable String ckNo) {
        log.info("查询仓库编号：{}", ckNo);
        return warehouseService.getById(ckNo);
    }

    // 原有接口：搜索仓库（保留）
    @GetMapping("/search")
    public List<Warehouse> search(@RequestParam String keyword) {
        log.info("搜索仓库关键词：{}", keyword);
        return warehouseService.search(keyword);
    }

    // 原有接口：更新仓库（保留）
    @PutMapping("/update")
    public String update(@RequestBody Warehouse warehouse) {
        log.info("更新仓库参数：{}", warehouse);
        int rows = warehouseService.update(warehouse);
        return rows > 0 ? "更新成功" : "更新失败";
    }

    // 原有接口：删除仓库（保留）
    @DeleteMapping("/{ckNo}")
    public String delete(@PathVariable String ckNo) {
        log.info("删除仓库编号：{}", ckNo);
        int rows = warehouseService.delete(ckNo);
        return rows > 0 ? "删除成功" : "删除失败";
    }

    // -------------------------- 新增接口（解决无数据问题）--------------------------
    /**
     * 1. 关联查询库存列表（前端库存表格数据）
     */
    @GetMapping("/listInventory")
    public List<Inventory> listInventory() {
        log.info("查询库存列表（关联CAR/CS/CK表）");
        return warehouseService.getAllInventory();
    }

    /**
     * 2. 入库操作（更新CK表入库量和库存）
     */
    @PostMapping("/stockIn")
    public String stockIn(@RequestParam String ckNo, @RequestParam Integer quantity) {
        log.info("入库操作：仓库编号={}，数量={}", ckNo, quantity);
        try {
            warehouseService.stockIn(ckNo, quantity);
            return "入库成功";
        } catch (RuntimeException e) {
            return e.getMessage(); // 返回异常信息（如仓库不存在）
        }
    }

    /**
     * 3. 出库操作（校验库存+更新CK表出库量和库存）
     */
    @PostMapping("/stockOut")
    public String stockOut(@RequestParam String ckNo, @RequestParam Integer quantity) {
        log.info("出库操作：仓库编号={}，数量={}", ckNo, quantity);
        try {
            warehouseService.stockOut(ckNo, quantity);
            return "出库成功";
        } catch (RuntimeException e) {
            return e.getMessage(); // 返回异常信息（如库存不足）
        }
    }

    /**
     * 4. 检查指定车辆-仓库的库存（前端出库前查询）
     */
    @GetMapping("/checkStock")
    public Inventory checkStock(@RequestParam String carNo, @RequestParam String ckNo) {
        log.info("检查库存：车辆编号={}，仓库编号={}", carNo, ckNo);
        return warehouseService.checkStock(carNo, ckNo);
    }
}