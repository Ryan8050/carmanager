package com.example.carmanager.service;

import com.example.carmanager.entity.Car;
import com.example.carmanager.mapper.CarMapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

@Service
public class CarService {
    @Resource
    private CarMapper carMapper;

    // 新增车辆
    public int add(Car car) {
        return carMapper.add(car);
    }

    // 查询所有车辆（供前端下拉框加载）
    public List<Car> listAll() {
        return carMapper.list();
    }

    // 按编号查询车辆
    public Car getById(String carNo) {
        return carMapper.getById(carNo.trim());
    }

    // 模糊搜索车辆
    public List<Car> search(String keyword) {
        return carMapper.search(keyword.trim());
    }

    // 更新车辆
    public int update(Car car) {
        return carMapper.update(car);
    }

    // 删除车辆
    public int delete(String carNo) {
        return carMapper.delete(carNo.trim());
    }
}