package com.example.carmanager.entity;

/**
 * 销售实体（对应OpenGauss的CX表，联合主键：CAR_NO + CS_NO）
 */
public class Sales {
    // CAR_NO CHAR(10) -- 车辆编号（联合主键1）
    private String carNo;
    // CS_NO CHAR(10) -- 厂商编号（联合主键2）
    private String csNo;
    // SALE_AMOUNT INT -- 销售车辆数
    private Integer saleAmount;
    // CAR_MONEY FLOAT -- 车辆总成本
    private Float carMoney;
    // H_MONEY FLOAT -- 获得总金额
    private Float hMoney;

    // GET/SET方法
    public String getCarNo() {
        return carNo;
    }

    public void setCarNo(String carNo) {
        this.carNo = carNo;
    }

    public String getCsNo() {
        return csNo;
    }

    public void setCsNo(String csNo) {
        this.csNo = csNo;
    }

    public Integer getSaleAmount() {
        return saleAmount;
    }

    public void setSaleAmount(Integer saleAmount) {
        this.saleAmount = saleAmount;
    }

    public Float getCarMoney() {
        return carMoney;
    }

    public void setCarMoney(Float carMoney) {
        this.carMoney = carMoney;
    }

    public Float gethMoney() {
        return hMoney;
    }

    public void sethMoney(Float hMoney) {
        this.hMoney = hMoney;
    }

    @Override
    public String toString() {
        return "Sales{" +
                "carNo='" + carNo + '\'' +
                ", csNo='" + csNo + '\'' +
                ", saleAmount=" + saleAmount +
                ", carMoney=" + carMoney +
                ", hMoney=" + hMoney +
                '}';
    }
}