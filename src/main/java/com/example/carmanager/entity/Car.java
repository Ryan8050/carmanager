package com.example.carmanager.entity;

/**
 * 车辆实体（对应OpenGauss的CAR表）
 */
public class Car {
    // CAR_NO CHAR(10) PRIMARY KEY -- 车辆编号
    private String carNo;
    // CAR_NAME CHAR(20) -- 车辆名称
    private String carName;
    // CS_NO CHAR(10) -- 厂商编号（替代之前错误的brand）
    private String csNo;
    // PRICE FLOAT -- 价格
    private Float price;

    // GET/SET方法
    public String getCarNo() {
        return carNo;
    }

    public void setCarNo(String carNo) {
        this.carNo = carNo;
    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public String getCsNo() {
        return csNo;
    }

    public void setCsNo(String csNo) {
        this.csNo = csNo;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Car{" +
                "carNo='" + carNo + '\'' +
                ", carName='" + carName + '\'' +
                ", csNo='" + csNo + '\'' +
                ", price=" + price +
                '}';
    }
}