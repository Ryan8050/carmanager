package com.example.carmanager.controller;

import com.example.carmanager.entity.Sales;
import com.example.carmanager.service.SalesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/api/sales")
@CrossOrigin(origins = "*")
public class SalesController {
    private static final Logger log = LoggerFactory.getLogger(SalesController.class);

    @Resource
    private SalesService salesService;

    @PostMapping("/add")
    public String add(@RequestBody Sales sales) {
        log.info("新增销售参数：{}", sales);
        if (sales.getCarNo() == null || sales.getCarNo().trim().isEmpty() ||
                sales.getCsNo() == null || sales.getCsNo().trim().isEmpty()) {
            return "新增失败：车辆编号/厂商编号不能为空";
        }
        int rows = salesService.add(sales);
        return rows > 0 ? "添加成功" : "添加失败";
    }

    @GetMapping("/list")
    public List<Sales> list() {
        return salesService.listAll();
    }

    @GetMapping("/{carNo}/{csNo}")
    public Sales getById(@PathVariable String carNo, @PathVariable String csNo) {
        log.info("查询销售：车辆编号={}, 厂商编号={}", carNo, csNo);
        return salesService.getById(carNo, csNo);
    }

    @GetMapping("/search")
    public List<Sales> search(@RequestParam String keyword) {
        log.info("搜索销售关键词：{}", keyword);
        return salesService.search(keyword);
    }

    @PutMapping("/update")
    public String update(@RequestBody Sales sales) {
        log.info("更新销售参数：{}", sales);
        int rows = salesService.update(sales);
        return rows > 0 ? "更新成功" : "更新失败";
    }

    @DeleteMapping("/{carNo}/{csNo}")
    public String delete(@PathVariable String carNo, @PathVariable String csNo) {
        log.info("删除销售：车辆编号={}, 厂商编号={}", carNo, csNo);
        int rows = salesService.delete(carNo, csNo);
        return rows > 0 ? "删除成功" : "删除失败";
    }
}