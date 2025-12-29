package com.example.carmanager.mapper;

import com.example.carmanager.entity.Customer;
import org.apache.ibatis.annotations.*; // 导入MyBatis注解
import org.apache.ibatis.annotations.Mapper; // 关键：添加Mapper注解

import java.util.List;

@Mapper // 核心：标记该接口为MyBatis Mapper，Spring会自动扫描并创建Bean
public interface CustomerMapper {
    // 原有方法保持不变
    @Insert("INSERT INTO k (k_no, k_name, k_sex, k_age, k_tel, k_add) VALUES (#{kNo}, #{kName}, #{kSex}, #{kAge}, #{kTel}, #{kAdd})")
    int add(Customer customer);

    @Select("SELECT * FROM k ORDER BY k_no")
    List<Customer> list();

    @Select("SELECT * FROM k WHERE k_no = #{kNo}")
    Customer getById(String kNo);

    @Select("SELECT * FROM k WHERE k_no LIKE CONCAT('%',#{keyword},'%') OR k_name LIKE CONCAT('%',#{keyword},'%') OR k_tel LIKE CONCAT('%',#{keyword},'%')")
    List<Customer> search(String keyword);

    @Update("UPDATE k SET k_name=#{kName}, k_sex=#{kSex}, k_age=#{kAge}, k_tel=#{kTel}, k_add=#{kAdd} WHERE k_no=#{kNo}")
    int update(Customer customer);

    @Delete("DELETE FROM k WHERE k_no=#{kNo}")
    int delete(String kNo);
}