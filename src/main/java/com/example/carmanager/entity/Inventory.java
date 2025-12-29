package com.example.carmanager.entity;

/**
 * 库存视图实体（关联CAR/CS/CK表）
 */
public class Inventory {
    // 车辆信息（来自CAR表）
    private String carNo;     // 车辆编号（CAR.CAR_NO）
    private String carName;   // 车辆名称（CAR.CAR_NAME）
    // 厂商信息（来自CS表）
    private String csNo;      // 厂商编号（CS.CS_NO）
    private String csName;    // 厂商名称（CS.CS_NAME）
    // 仓库库存信息（来自CK表）
    private String ckNo;      // 仓库编号（CK.CK_NO）
    private Integer remainAmount; // 库存数量（CK.REMAIN_AMOUNT）

    // Getter & Setter（确保字段与前端接收名一致）
    public String getCarNo() { return carNo; }
    public void setCarNo(String carNo) { this.carNo = carNo; }
    public String getCarName() { return carName; }
    public void setCarName(String carName) { this.carName = carName; }
    public String getCsNo() { return csNo; }
    public void setCsNo(String csNo) { this.csNo = csNo; }
    public String getCsName() { return csName; }
    public void setCsName(String csName) { this.csName = csName; }
    public String getCkNo() { return ckNo; }
    public void setCkNo(String ckNo) { this.ckNo = ckNo; }
    public Integer getRemainAmount() { return remainAmount; }
    public void setRemainAmount(Integer remainAmount) { this.remainAmount = remainAmount; }
}