package com.example.carmanager.service;

import com.example.carmanager.entity.Inventory; // 确保导入了新的实体类
import com.example.carmanager.entity.Warehouse;
import com.example.carmanager.mapper.WarehouseMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // 导入事务注解
import javax.annotation.Resource;
import java.util.List;

@Service
public class WarehouseService {

    @Resource
    private WarehouseMapper warehouseMapper;

    // --- 以下是你原有的方法，全部保留 ---

    public int add(Warehouse warehouse) {
        return warehouseMapper.add(warehouse);
    }

    public List<Warehouse> listAll() {
        return warehouseMapper.list();
    }

    public Warehouse getById(String ckNo) {
        return warehouseMapper.getById(ckNo);
    }

    public List<Warehouse> search(String keyword) {
        return warehouseMapper.search(keyword);
    }

    public int update(Warehouse warehouse) {
        return warehouseMapper.update(warehouse);
    }

    public int delete(String ckNo) {
        return warehouseMapper.delete(ckNo);
    }

    // --- 以下是需要新增的四个方法 ---

    /**
     * 1. 关联查询所有库存
     */
    public List<Inventory> getAllInventory() {
        return warehouseMapper.findAllInventory();
    }

    /**
     * 2. 入库操作
     * 使用 @Transactional 确保数据一致性，如果更新失败则回滚
     */
    @Transactional
    public void stockIn(String ckNo, Integer quantity) {
        // 可以在这里添加一些业务逻辑校验，比如检查仓库是否存在
        warehouseMapper.updateStockIn(ckNo, quantity);
    }

    /**
     * 3. 出库操作
     * 使用 @Transactional 确保数据一致性
     */
    @Transactional
    public void stockOut(String ckNo, Integer quantity) {
        // 可以在这里添加业务逻辑校验，比如检查库存是否充足
        warehouseMapper.updateStockOut(ckNo, quantity);
    }

    /**
     * 4. 检查指定车辆在指定仓库的库存
     */
    public Inventory checkStock(String carNo, String ckNo) {
        return warehouseMapper.findStockByCarAndWarehouse(carNo, ckNo);
    }
}