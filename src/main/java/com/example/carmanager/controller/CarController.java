package com.example.carmanager.controller;

import com.example.carmanager.entity.Car;
import com.example.carmanager.service.CarService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/api/car")
@CrossOrigin(origins = "*") // 解决跨域（如需全局跨域可删除，保留全局配置即可）
public class CarController {
    private static final Logger log = LoggerFactory.getLogger(CarController.class);
    @Resource
    private CarService carService;

    // 新增车辆
    @PostMapping("/add")
    public String add(@RequestBody Car car) {
        log.info("新增车辆参数：{}", car);
        if (car.getCarNo() == null || car.getCarNo().trim().isEmpty()) {
            return "新增失败：车辆编号不能为空";
        }
        int rows = carService.add(car);
        return rows > 0 ? "添加成功" : "添加失败";
    }

    // 查询所有车辆（前端“选择车辆”下拉框加载数据）
    @GetMapping("/list")
    public List<Car> list() {
        log.info("查询所有车辆列表");
        return carService.listAll();
    }

    // 按编号查询车辆
    @GetMapping("/{carNo}")
    public Car getById(@PathVariable String carNo) {
        log.info("查询车辆编号：{}", carNo);
        return carService.getById(carNo);
    }

    // 模糊搜索车辆
    @GetMapping("/search")
    public List<Car> search(@RequestParam String keyword) {
        log.info("搜索车辆关键词：{}", keyword);
        return carService.search(keyword);
    }

    // 更新车辆
    @PutMapping("/update")
    public String update(@RequestBody Car car) {
        log.info("更新车辆参数：{}", car);
        int rows = carService.update(car);
        return rows > 0 ? "更新成功" : "更新失败";
    }

    // 删除车辆
    @DeleteMapping("/{carNo}")
    public String delete(@PathVariable String carNo) {
        log.info("删除车辆编号：{}", carNo);
        int rows = carService.delete(carNo);
        return rows > 0 ? "删除成功" : "删除失败";
    }
}