package com.example.carmanager.mapper;

import com.example.carmanager.entity.Sales;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SalesMapper {
    // 新增销售（匹配CX表，联合主键）
    @Insert("INSERT INTO CX (CAR_NO, CS_NO, SALE_AMOUNT, CAR_MONEY, H_MONEY) VALUES (#{carNo}, #{csNo}, #{saleAmount}, #{carMoney}, #{hMoney})")
    int add(Sales sales);

    // 查询所有销售
    @Select("SELECT * FROM CX ORDER BY CAR_NO, CS_NO")
    List<Sales> list();

    // 按联合主键查询销售
    @Select("SELECT * FROM CX WHERE CAR_NO = #{carNo} AND CS_NO = #{csNo}")
    Sales getById(@Param("carNo") String carNo, @Param("csNo") String csNo);

    // 模糊搜索（车辆编号/厂商编号）
    @Select("SELECT * FROM CX WHERE CAR_NO LIKE CONCAT('%',#{keyword},'%') OR CS_NO LIKE CONCAT('%',#{keyword},'%')")
    List<Sales> search(String keyword);

    // 更新销售（联合主键作为条件）
    @Update("UPDATE CX SET SALE_AMOUNT=#{saleAmount}, CAR_MONEY=#{carMoney}, H_MONEY=#{hMoney} WHERE CAR_NO=#{carNo} AND CS_NO=#{csNo}")
    int update(Sales sales);

    // 删除销售（联合主键）
    @Delete("DELETE FROM CX WHERE CAR_NO=#{carNo} AND CS_NO=#{csNo}")
    int delete(@Param("carNo") String carNo, @Param("csNo") String csNo);
}