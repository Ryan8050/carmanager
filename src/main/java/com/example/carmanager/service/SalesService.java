package com.example.carmanager.service;

import com.example.carmanager.entity.Sales;
import com.example.carmanager.mapper.SalesMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class SalesService {
    @Resource
    private SalesMapper salesMapper;

    public int add(Sales sales) {
        return salesMapper.add(sales);
    }

    public List<Sales> listAll() {
        return salesMapper.list();
    }

    public Sales getById(String carNo, String csNo) {
        return salesMapper.getById(carNo.trim(), csNo.trim());
    }

    public List<Sales> search(String keyword) {
        return salesMapper.search(keyword.trim());
    }

    public int update(Sales sales) {
        return salesMapper.update(sales);
    }

    public int delete(String carNo, String csNo) {
        return salesMapper.delete(carNo.trim(), csNo.trim());
    }
}