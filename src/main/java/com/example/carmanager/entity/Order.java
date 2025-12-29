package com.example.carmanager.entity;

import java.util.Date;

/**
 * 订单实体（对应OpenGauss的D表）
 */
public class Order {
    // D_NO CHAR(10) PRIMARY KEY -- 订单号
    private String dNo;
    // K_NO CHAR(20) -- 客户编号
    private String kNo;
    // CS_NO CHAR(10) -- 厂商编号
    private String csNo;
    // CAR_NO CHAR(10) -- 车辆编号
    private String carNo;
    // D_DATA DATE -- 订车日期
    private Date dData;
    // H_DATA DATE -- 交车日期
    private Date hData;
    // D_ADD CHAR(10) -- 订单地址
    private String dAdd;

    // GET/SET方法
    public String getdNo() {
        return dNo;
    }

    public void setdNo(String dNo) {
        this.dNo = dNo;
    }

    public String getkNo() {
        return kNo;
    }

    public void setkNo(String kNo) {
        this.kNo = kNo;
    }

    public String getCsNo() {
        return csNo;
    }

    public void setCsNo(String csNo) {
        this.csNo = csNo;
    }

    public String getCarNo() {
        return carNo;
    }

    public void setCarNo(String carNo) {
        this.carNo = carNo;
    }

    public Date getdData() {
        return dData;
    }

    public void setdData(Date dData) {
        this.dData = dData;
    }

    public Date gethData() {
        return hData;
    }

    public void sethData(Date hData) {
        this.hData = hData;
    }

    public String getdAdd() {
        return dAdd;
    }

    public void setdAdd(String dAdd) {
        this.dAdd = dAdd;
    }

    @Override
    public String toString() {
        return "Order{" +
                "dNo='" + dNo + '\'' +
                ", kNo='" + kNo + '\'' +
                ", csNo='" + csNo + '\'' +
                ", carNo='" + carNo + '\'' +
                ", dData=" + dData +
                ", hData=" + hData +
                ", dAdd='" + dAdd + '\'' +
                '}';
    }
}