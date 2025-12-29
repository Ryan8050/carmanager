package com.example.carmanager.mapper;

import com.example.carmanager.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {
    // 新增订单（匹配D表）
    @Insert("INSERT INTO D (D_NO, K_NO, CS_NO, CAR_NO, D_DATA, H_DATA, D_ADD) VALUES (#{dNo}, #{kNo}, #{csNo}, #{carNo}, #{dData}, #{hData}, #{dAdd})")
    int add(Order order);

    // 查询所有订单
    @Select("SELECT * FROM D ORDER BY D_NO")
    List<Order> list();

    // 按编号查询订单
    @Select("SELECT * FROM D WHERE D_NO = #{dNo}")
    Order getById(String dNo);

    // 模糊搜索（订单号/客户编号/车辆编号）
    @Select("SELECT * FROM D WHERE D_NO LIKE CONCAT('%',#{keyword},'%') OR K_NO LIKE CONCAT('%',#{keyword},'%') OR CAR_NO LIKE CONCAT('%',#{keyword},'%')")
    List<Order> search(String keyword);

    // 更新订单
    @Update("UPDATE D SET K_NO=#{kNo}, CS_NO=#{csNo}, CAR_NO=#{carNo}, D_DATA=#{dData}, H_DATA=#{hData}, D_ADD=#{dAdd} WHERE D_NO=#{dNo}")
    int update(Order order);

    // 删除订单
    @Delete("DELETE FROM D WHERE D_NO=#{dNo}")
    int delete(String dNo);
}