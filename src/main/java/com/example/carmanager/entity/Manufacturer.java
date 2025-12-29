package com.example.carmanager.entity;

/**
 * 厂商实体（对应OpenGauss的CS表，替代之前错误的manufacturer命名）
 */
public class Manufacturer {
    // CS_NO CHAR(10) PRIMARY KEY -- 厂商编号
    private String csNo;
    // CS_NAME CHAR(20) -- 厂商名称
    private String csName;
    // CS_ADD CHAR(10) -- 厂商地址
    private String csAdd;
    // CAR_AMOUNT INT -- 生产车辆总数
    private Integer carAmount;
    // INT_PRICE FLOAT -- 进货价格
    private Float intPrice;

    // GET/SET方法
    public String getCsNo() {
        return csNo;
    }

    public void setCsNo(String csNo) {
        this.csNo = csNo;
    }

    public String getCsName() {
        return csName;
    }

    public void setCsName(String csName) {
        this.csName = csName;
    }

    public String getCsAdd() {
        return csAdd;
    }

    public void setCsAdd(String csAdd) {
        this.csAdd = csAdd;
    }

    public Integer getCarAmount() {
        return carAmount;
    }

    public void setCarAmount(Integer carAmount) {
        this.carAmount = carAmount;
    }

    public Float getIntPrice() {
        return intPrice;
    }

    public void setIntPrice(Float intPrice) {
        this.intPrice = intPrice;
    }

    @Override
    public String toString() {
        return "Manufacturer{" +
                "csNo='" + csNo + '\'' +
                ", csName='" + csName + '\'' +
                ", csAdd='" + csAdd + '\'' +
                ", carAmount=" + carAmount +
                ", intPrice=" + intPrice +
                '}';
    }
}