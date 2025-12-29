package com.example.carmanager.service;

import com.example.carmanager.entity.Order;
import com.example.carmanager.mapper.OrderMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class OrderService {
    @Resource
    private OrderMapper orderMapper;

    public int add(Order order) {
        return orderMapper.add(order);
    }

    public List<Order> listAll() {
        return orderMapper.list();
    }

    public Order getById(String dNo) {
        return orderMapper.getById(dNo.trim());
    }

    public List<Order> search(String keyword) {
        return orderMapper.search(keyword.trim());
    }

    public int update(Order order) {
        return orderMapper.update(order);
    }

    public int delete(String dNo) {
        return orderMapper.delete(dNo.trim());
    }
}