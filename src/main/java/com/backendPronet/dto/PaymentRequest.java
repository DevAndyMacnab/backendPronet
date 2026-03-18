package com.backendPronet.dto;

public class PaymentRequest {
    private Integer strPin;
    private String strIdentificador01;
    private String strIdentificador02;
    private String strIdentificador03;
    private Double dblCashAmount;
    private String strCurrency;

    public Integer getStrPin() {
        return strPin;
    }

    public void setStrPin(Integer strPin) {
        this.strPin = strPin;
    }

    public String getStrIdentificador01() {
        return strIdentificador01;
    }

    public void setStrIdentificador01(String strIdentificador01) {
        this.strIdentificador01 = strIdentificador01;
    }

    public String getStrIdentificador02() {
        return strIdentificador02;
    }

    public void setStrIdentificador02(String strIdentificador02) {
        this.strIdentificador02 = strIdentificador02;
    }

    public String getStrIdentificador03() {
        return strIdentificador03;
    }

    public void setStrIdentificador03(String strIdentificador03) {
        this.strIdentificador03 = strIdentificador03;
    }

    public Double getDblCashAmount() {
        return dblCashAmount;
    }

    public void setDblCashAmount(Double dblCashAmount) {
        this.dblCashAmount = dblCashAmount;
    }

    public String getStrCurrency() {
        return strCurrency;
    }

    public void setStrCurrency(String strCurrency) {
        this.strCurrency = strCurrency;
    }
}
