package com.sumiprint.dealbatch.model.hubspot;

public class DealResponseProp {

    private String amount;
    private String amount_in_home_currency;
    private String cantidad_despachada_a_cliente;
    private String consecutivo;
    private String createdate;

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getAmount_in_home_currency() {
        return amount_in_home_currency;
    }

    public void setAmount_in_home_currency(String amount_in_home_currency) {
        this.amount_in_home_currency = amount_in_home_currency;
    }

    public String getCantidad_despachada_a_cliente() {
        return cantidad_despachada_a_cliente;
    }

    public void setCantidad_despachada_a_cliente(String cantidad_despachada_a_cliente) {
        this.cantidad_despachada_a_cliente = cantidad_despachada_a_cliente;
    }

    public String getConsecutivo() {
        return consecutivo;
    }

    public void setConsecutivo(String consecutivo) {
        this.consecutivo = consecutivo;
    }

    public String getCreatedate() {
        return createdate;
    }

    public void setCreatedate(String createdate) {
        this.createdate = createdate;
    }
}
