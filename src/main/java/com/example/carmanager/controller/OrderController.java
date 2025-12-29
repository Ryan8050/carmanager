package com.example.carmanager.controller;

import com.example.carmanager.entity.Order;
import com.example.carmanager.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/api/order")
@CrossOrigin(origins = "*")
public class OrderController {
    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    @Resource
    private OrderService orderService;

    @PostMapping("/add")
    public String add(@RequestBody Order order) {
        log.info("新增订单参数：{}", order);
        if (order.getdNo() == null || order.getdNo().trim().isEmpty()) {
            return "新增失败：订单编号不能为空";
        }
        int rows = orderService.add(order);
        return rows > 0 ? "添加成功" : "添加失败";
    }

    @GetMapping("/list")
    public List<Order> list() {
        return orderService.listAll();
    }

    @GetMapping("/{dNo}")
    public Order getById(@PathVariable String dNo) {
        log.info("查询订单编号：{}", dNo);
        return orderService.getById(dNo);
    }

    @GetMapping("/search")
    public List<Order> search(@RequestParam String keyword) {
        log.info("搜索订单关键词：{}", keyword);
        return orderService.search(keyword);
    }

    @PutMapping("/update")
    public String update(@RequestBody Order order) {
        log.info("更新订单参数：{}", order);
        int rows = orderService.update(order);
        return rows > 0 ? "更新成功" : "更新失败";
    }

    @DeleteMapping("/{dNo}")
    public String delete(@PathVariable String dNo) {
        log.info("删除订单编号：{}", dNo);
        int rows = orderService.delete(dNo);
        return rows > 0 ? "删除成功" : "删除失败";
    }
}