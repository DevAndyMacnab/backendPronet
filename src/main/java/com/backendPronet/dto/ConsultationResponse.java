package com.backendPronet.dto;

public class ConsultationResponse {
    private String strResponseCode;
    private String strResponseMessage;
    private String strAutorizationCode;
    private Double dblCashAmount;
    private Double dblCommissionFee;
    private String strName;
    private String error;

    public String getStrResponseCode() {
        return strResponseCode;
    }

    public void setStrResponseCode(String strResponseCode) {
        this.strResponseCode = strResponseCode;
    }

    public String getStrResponseMessage() {
        return strResponseMessage;
    }

    public void setStrResponseMessage(String strResponseMessage) {
        this.strResponseMessage = strResponseMessage;
    }

    public String getStrAutorizationCode() {
        return strAutorizationCode;
    }

    public void setStrAutorizationCode(String strAutorizationCode) {
        this.strAutorizationCode = strAutorizationCode;
    }

    public Double getDblCashAmount() {
        return dblCashAmount;
    }

    public void setDblCashAmount(Double dblCashAmount) {
        this.dblCashAmount = dblCashAmount;
    }

    public Double getDblCommissionFee() {
        return dblCommissionFee;
    }

    public void setDblCommissionFee(Double dblCommissionFee) {
        this.dblCommissionFee = dblCommissionFee;
    }

    public String getStrName() {
        return strName;
    }

    public void setStrName(String strName) {
        this.strName = strName;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
