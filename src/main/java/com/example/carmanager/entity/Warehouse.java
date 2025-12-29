package com.example.carmanager.entity;

/**
 * 仓库实体（对应OpenGauss的CK表，替代之前错误的t_warehouse命名）
 */
public class Warehouse {
    // CK_NO CHAR(10) PRIMARY KEY -- 仓库编号
    private String ckNo;
    // CS_NO CHAR(10) -- 厂商编号
    private String csNo;
    // INT_AMOUNT INT -- 进货车辆数
    private Integer intAmount;
    // OUT_AMOUNT INT -- 出货车辆数
    private Integer outAmount;
    // REMAIN_AMOUNT INT -- 库存车辆总数
    private Integer remainAmount;

    // GET/SET方法
    public String getCkNo() {
        return ckNo;
    }

    public void setCkNo(String ckNo) {
        this.ckNo = ckNo;
    }

    public String getCsNo() {
        return csNo;
    }

    public void setCsNo(String csNo) {
        this.csNo = csNo;
    }

    public Integer getIntAmount() {
        return intAmount;
    }

    public void setIntAmount(Integer intAmount) {
        this.intAmount = intAmount;
    }

    public Integer getOutAmount() {
        return outAmount;
    }

    public void setOutAmount(Integer outAmount) {
        this.outAmount = outAmount;
    }

    public Integer getRemainAmount() {
        return remainAmount;
    }

    public void setRemainAmount(Integer remainAmount) {
        this.remainAmount = remainAmount;
    }

    @Override
    public String toString() {
        return "Warehouse{" +
                "ckNo='" + ckNo + '\'' +
                ", csNo='" + csNo + '\'' +
                ", intAmount=" + intAmount +
                ", outAmount=" + outAmount +
                ", remainAmount=" + remainAmount +
                '}';
    }
}