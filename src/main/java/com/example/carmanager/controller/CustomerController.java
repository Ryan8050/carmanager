package com.example.carmanager.controller;

import com.example.carmanager.entity.Customer;
import com.example.carmanager.service.CustomerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
@CrossOrigin(origins = "*") // 跨域（全局配置也可，这里兜底）
public class CustomerController {
    // 增加日志，打印接收的参数
    private static final Logger log = LoggerFactory.getLogger(CustomerController.class);
    private final CustomerService customerService;

    // 构造器注入（推荐）
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // 新增：必须加@RequestBody，且打印参数
    @PostMapping("/add")
    public String add(@RequestBody Customer customer) {
        log.info("接收新增客户参数：{}", customer.toString()); // 打印参数，确认是否有值
        if (customer.getkNo() == null || customer.getkNo().trim().isEmpty()) {
            return "新增失败：客户编号不能为空";
        }
        int rows = customerService.add(customer);
        return rows > 0 ? "添加成功" : "添加失败";
    }

    // 查询所有
    @GetMapping("/list")
    public Object list() {
        return customerService.listAll();
    }

    // 按编号查询
    @GetMapping("/{kNo}")
    public Object getById(@PathVariable String kNo) {
        return customerService.getById(kNo.trim());
    }

    // 搜索
    @GetMapping("/search")
    public Object search(@RequestParam String keyword) {
        return customerService.search(keyword.trim());
    }

    // 更新：加@RequestBody
    @PutMapping("/update")
    public String update(@RequestBody Customer customer) {
        log.info("接收更新客户参数：{}", customer.toString());
        int rows = customerService.update(customer);
        return rows > 0 ? "更新成功" : "更新失败";
    }

    // 删除
    @DeleteMapping("/{kNo}")
    public String delete(@PathVariable String kNo) {
        log.info("接收删除客户编号：{}", kNo.trim());
        int rows = customerService.delete(kNo.trim());
        return rows > 0 ? "删除成功" : "删除失败";
    }
}