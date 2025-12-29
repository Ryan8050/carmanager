package com.example.carmanager.service;

import com.example.carmanager.entity.Car;
import com.example.carmanager.entity.Manufacturer;
import com.example.carmanager.mapper.CarMapper;
import com.example.carmanager.mapper.ManufacturerMapper;
import com.example.carmanager.mapper.OrderMapper;
import com.example.carmanager.mapper.SalesMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ManufacturerService {
    @Resource
    private ManufacturerMapper manufacturerMapper;

    @Resource
    private CarMapper carMapper;

    @Resource
    private OrderMapper orderMapper;

    @Resource
    private SalesMapper salesMapper;

    @Resource
    private JdbcTemplate jdbcTemplate;

    public int add(Manufacturer manufacturer) {
        return manufacturerMapper.add(manufacturer);
    }

    public List<Manufacturer> listAll() {
        return manufacturerMapper.list();
    }

    public Manufacturer getById(String csNo) {
        return manufacturerMapper.getById(csNo.trim());
    }

    public List<Manufacturer> search(String keyword) {
        return manufacturerMapper.search(keyword.trim());
    }

    public int update(Manufacturer manufacturer) {
        return manufacturerMapper.update(manufacturer);
    }

    public int delete(String csNo) {
        return manufacturerMapper.delete(csNo.trim());
    }

    // -------------------------- 厂商管理员专属方法 --------------------------

    /**
     * 获取指定厂商的车辆列表
     */
    public List<Car> getCarsByManufacturer(String csNo) {
        if (csNo == null || csNo.trim().isEmpty()) {
            return Collections.emptyList();
        }
        String sql = "SELECT * FROM CAR WHERE CS_NO = ? ORDER BY CAR_NO";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Car car = new Car();
            car.setCarNo(rs.getString("CAR_NO"));
            car.setCarName(rs.getString("CAR_NAME"));
            car.setCsNo(rs.getString("CS_NO"));
            car.setPrice(rs.getFloat("PRICE"));
            return car;
        }, csNo.trim());
    }

    /**
     * 添加车辆
     */
    public int addCar(Car car) {
        return carMapper.add(car);
    }

    /**
     * 更新车辆
     */
    public int updateCar(Car car) {
        return carMapper.update(car);
    }

    /**
     * 获取指定厂商的订单列表（关联车辆名称）
     */
    public List<Map<String, Object>> getOrdersByManufacturer(String csNo) {
        if (csNo == null || csNo.trim().isEmpty()) {
            return Collections.emptyList();
        }
        String sql = "SELECT D.D_NO as dNo, D.K_NO as kNo, D.CAR_NO as carNo, " +
                     "CAR.CAR_NAME as carName, D.D_DATA as orderDate, D.H_DATA as deliveryDate " +
                     "FROM D JOIN CAR ON D.CAR_NO = CAR.CAR_NO " +
                     "WHERE D.CS_NO = ? ORDER BY D.D_DATA DESC";
        return jdbcTemplate.queryForList(sql, csNo.trim());
    }

    /**
     * 获取指定厂商的销售统计（关联车辆信息，计算利润）
     */
    public List<Map<String, Object>> getSalesByManufacturer(String csNo) {
        if (csNo == null || csNo.trim().isEmpty()) {
            return Collections.emptyList();
        }
        String sql = "SELECT CX.CAR_NO as carNo, CX.SALE_AMOUNT as saleAmount, " +
                     "CX.CAR_MONEY as carMoney, CX.H_MONEY as hMoney, " +
                     "(CX.H_MONEY - CX.CAR_MONEY) as profit " +
                     "FROM CX WHERE CX.CS_NO = ? ORDER BY CX.CAR_NO";
        return jdbcTemplate.queryForList(sql, csNo.trim());
    }

    /**
     * 获取统计信息
     */
    public Map<String, Object> getStatistics(String csNo) {
        Map<String, Object> stats = new HashMap<>();
        if (csNo == null || csNo.trim().isEmpty()) {
            stats.put("carCount", 0);
            stats.put("totalSales", 0);
            stats.put("totalRevenue", 0.0);
            stats.put("totalProfit", 0.0);
            return stats;
        }

        // 车辆数量
        String carCountSql = "SELECT COUNT(*) FROM CAR WHERE CS_NO = ?";
        Integer carCount = jdbcTemplate.queryForObject(carCountSql, Integer.class, csNo.trim());
        stats.put("carCount", carCount != null ? carCount : 0);

        // 总销售数量和收入
        String salesSql = "SELECT COALESCE(SUM(SALE_AMOUNT), 0) as totalSales, " +
                         "COALESCE(SUM(H_MONEY), 0) as totalRevenue, " +
                         "COALESCE(SUM(H_MONEY - CAR_MONEY), 0) as totalProfit " +
                         "FROM CX WHERE CS_NO = ?";
        Map<String, Object> salesData = jdbcTemplate.queryForMap(salesSql, csNo.trim());
        stats.put("totalSales", salesData.get("totalSales"));
        stats.put("totalRevenue", salesData.get("totalRevenue"));
        stats.put("totalProfit", salesData.get("totalProfit"));

        return stats;
    }

    /**
     * 获取指定厂商的库存分布（关联车辆信息）
     */
    public List<Map<String, Object>> getInventoryByManufacturer(String csNo) {
        if (csNo == null || csNo.trim().isEmpty()) {
            return Collections.emptyList();
        }
        String sql = "SELECT CK.CK_NO as ckNo, CAR.CAR_NO as carNo, CAR.CAR_NAME as carName, " +
                     "CK.REMAIN_AMOUNT as remainAmount " +
                     "FROM CK " +
                     "LEFT JOIN CAR ON CK.CS_NO = CAR.CS_NO " +
                     "WHERE CK.CS_NO = ? " +
                     "ORDER BY CK.CK_NO, CAR.CAR_NO";
        return jdbcTemplate.queryForList(sql, csNo.trim());
    }
}