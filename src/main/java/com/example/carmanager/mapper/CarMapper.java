package com.example.carmanager.mapper;

import com.example.carmanager.entity.Car;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface CarMapper {
    // 新增车辆（匹配CAR表，替换错误的brand为CS_NO）
    @Insert("INSERT INTO CAR (CAR_NO, CAR_NAME, CS_NO, PRICE) VALUES (#{carNo}, #{carName}, #{csNo}, #{price})")
    int add(Car car);

    // 查询所有车辆（前端下拉框加载数据用）
    @Select("SELECT * FROM CAR ORDER BY CAR_NO")
    List<Car> list();

    // 按编号查询车辆
    @Select("SELECT * FROM CAR WHERE CAR_NO = #{carNo}")
    Car getById(String carNo);

    // 模糊搜索（编号/名称/厂商编号）
    @Select("SELECT * FROM CAR WHERE CAR_NO LIKE CONCAT('%',#{keyword},'%') OR CAR_NAME LIKE CONCAT('%',#{keyword},'%') OR CS_NO LIKE CONCAT('%',#{keyword},'%')")
    List<Car> search(String keyword);

    // 更新车辆
    @Update("UPDATE CAR SET CAR_NAME=#{carName}, CS_NO=#{csNo}, PRICE=#{price} WHERE CAR_NO=#{carNo}")
    int update(Car car);

    // 删除车辆
    @Delete("DELETE FROM CAR WHERE CAR_NO=#{carNo}")
    int delete(String carNo);
}