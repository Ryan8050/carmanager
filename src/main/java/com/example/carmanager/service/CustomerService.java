package com.example.carmanager.service;

import com.example.carmanager.entity.Customer;
import com.example.carmanager.entity.Order;
import com.example.carmanager.mapper.CustomerMapper;
import com.example.carmanager.mapper.OrderMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Service
public class CustomerService {
    @Resource
    private CustomerMapper customerMapper;

    @Resource
    private OrderMapper orderMapper;

    public List<Customer> listAll() {
        return customerMapper.list();
    }

    public Customer getById(String kNo) {
        return customerMapper.getById(kNo);
    }

    public int add(Customer customer) {
        return customerMapper.add(customer);
    }

    public int update(Customer customer) {
        return customerMapper.update(customer);
    }

    public int delete(String kNo) {
        return customerMapper.delete(kNo);
    }

    public List<Customer> search(String keyword) {
        return customerMapper.search("%" + keyword + "%");
    }

    /**
     * 创建订单
     */
    @Transactional
    public String createOrder(String dNo, String kNo, String csNo, String carNo, Date orderDate, String dAdd) {
        // 检查订单号是否已存在
        Order existingOrder = orderMapper.getById(dNo);
        if (existingOrder != null) {
            return "创建失败：订单号已存在";
        }

        // 创建订单
        Order order = new Order();
        order.setdNo(dNo);
        order.setkNo(kNo);
        order.setCsNo(csNo);
        order.setCarNo(carNo);
        order.setdData(orderDate);
        order.setdAdd(dAdd);
        // 交货日期暂时为空，待后续处理

        int rows = orderMapper.add(order);
        return rows > 0 ? "订单创建成功，订单号：" + dNo : "订单创建失败";
    }
}