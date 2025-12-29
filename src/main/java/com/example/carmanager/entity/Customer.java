package com.example.carmanager.entity;

// 注意：字段名必须是 kNo、kName（驼峰），和前端传的JSON字段完全一致
public class Customer {
    private String kNo;    // 对应前端kNo
    private String kName;  // 对应前端kName
    private String kSex;   // 对应前端kSex
    private Integer kAge;  // 对应前端kAge
    private String kTel;   // 对应前端kTel
    private String kAdd;   // 对应前端kAdd

    // 必须生成 GET/SET 方法（Lombok的@Data也可以，手动写更稳妥）
    public String getkNo() { return kNo; }
    public void setkNo(String kNo) { this.kNo = kNo; }
    public String getkName() { return kName; }
    public void setkName(String kName) { this.kName = kName; }
    public String getkSex() { return kSex; }
    public void setkSex(String kSex) { this.kSex = kSex; }
    public Integer getkAge() { return kAge; }
    public void setkAge(Integer kAge) { this.kAge = kAge; }
    public String getkTel() { return kTel; }
    public void setkTel(String kTel) { this.kTel = kTel; }
    public String getkAdd() { return kAdd; }
    public void setkAdd(String kAdd) { this.kAdd = kAdd; }

    // 可选：toString方法，方便调试
    @Override
    public String toString() {
        return "Customer{" +
                "kNo='" + kNo + '\'' +
                ", kName='" + kName + '\'' +
                ", kSex='" + kSex + '\'' +
                ", kAge=" + kAge +
                ", kTel='" + kTel + '\'' +
                ", kAdd='" + kAdd + '\'' +
                '}';
    }
}