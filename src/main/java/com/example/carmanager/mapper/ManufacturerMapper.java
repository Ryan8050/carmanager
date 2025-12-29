package com.example.carmanager.mapper;

import com.example.carmanager.entity.Manufacturer;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ManufacturerMapper {
    // 新增厂商（匹配CS表）
    @Insert("INSERT INTO CS (CS_NO, CS_NAME, CS_ADD, CAR_AMOUNT, INT_PRICE) VALUES (#{csNo}, #{csName}, #{csAdd}, #{carAmount}, #{intPrice})")
    int add(Manufacturer manufacturer);

    // 查询所有厂商
    @Select("SELECT * FROM CS ORDER BY CS_NO")
    List<Manufacturer> list();

    // 按编号查询厂商
    @Select("SELECT * FROM CS WHERE CS_NO = #{csNo}")
    Manufacturer getById(String csNo);

    // 模糊搜索（编号/名称）
    @Select("SELECT * FROM CS WHERE CS_NO LIKE CONCAT('%',#{keyword},'%') OR CS_NAME LIKE CONCAT('%',#{keyword},'%')")
    List<Manufacturer> search(String keyword);

    // 更新厂商
    @Update("UPDATE CS SET CS_NAME=#{csName}, CS_ADD=#{csAdd}, CAR_AMOUNT=#{carAmount}, INT_PRICE=#{intPrice} WHERE CS_NO=#{csNo}")
    int update(Manufacturer manufacturer);

    // 删除厂商
    @Delete("DELETE FROM CS WHERE CS_NO=#{csNo}")
    int delete(String csNo);
}