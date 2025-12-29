package com.example.carmanager.mapper;

import com.example.carmanager.entity.Inventory; // 新增导入
import com.example.carmanager.entity.Warehouse;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface WarehouseMapper {
    // 新增仓库（匹配CK表）
    @Insert("INSERT INTO CK (CK_NO, CS_NO, INT_AMOUNT, OUT_AMOUNT, REMAIN_AMOUNT) VALUES (#{ckNo}, #{csNo}, #{intAmount}, #{outAmount}, #{remainAmount})")
    int add(Warehouse warehouse);

    // 查询所有仓库
    @Select("SELECT * FROM CK ORDER BY CK_NO")
    List<Warehouse> list();

    // 按编号查询仓库
    @Select("SELECT * FROM CK WHERE CK_NO = #{ckNo}")
    Warehouse getById(String ckNo);

    // 模糊搜索（编号/厂商编号）
    @Select("SELECT * FROM CK WHERE CK_NO LIKE CONCAT('%',#{keyword},'%') OR CS_NO LIKE CONCAT('%',#{keyword},'%')")
    List<Warehouse> search(String keyword);

    // 更新仓库
    @Update("UPDATE CK SET CS_NO=#{csNo}, INT_AMOUNT=#{intAmount}, OUT_AMOUNT=#{outAmount}, REMAIN_AMOUNT=#{remainAmount} WHERE CK_NO=#{ckNo}")
    int update(Warehouse warehouse);

    // 删除仓库
    @Delete("DELETE FROM CK WHERE CK_NO=#{ckNo}")
    int delete(String ckNo);

    // -------------------------- 新增方法（用于库存管理）--------------------------

    /**
     * 1. 关联查询所有库存（CAR+CS+CK）
     * SQL在 WarehouseMapper.xml 中定义
     */
    List<Inventory> findAllInventory();

    /**
     * 2. 入库更新（CK表：INT_AMOUNT+quantity，REMAIN_AMOUNT+quantity）
     */
    @Update("UPDATE CK SET INT_AMOUNT = INT_AMOUNT + #{quantity}, REMAIN_AMOUNT = REMAIN_AMOUNT + #{quantity} WHERE CK_NO = #{ckNo}")
    int updateStockIn(@Param("ckNo") String ckNo, @Param("quantity") Integer quantity);

    /**
     * 3. 出库更新（CK表：OUT_AMOUNT+quantity，REMAIN_AMOUNT-quantity）
     */
    @Update("UPDATE CK SET OUT_AMOUNT = OUT_AMOUNT + #{quantity}, REMAIN_AMOUNT = REMAIN_AMOUNT - #{quantity} WHERE CK_NO = #{ckNo}")
    int updateStockOut(@Param("ckNo") String ckNo, @Param("quantity") Integer quantity);

    /**
     * 4. 检查指定车辆-仓库的库存
     * SQL在 WarehouseMapper.xml 中定义
     */
    Inventory findStockByCarAndWarehouse(@Param("carNo") String carNo, @Param("ckNo") String ckNo);
}