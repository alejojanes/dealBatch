package com.sumiprint.dealbatch.model.hubspot;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Deal {

    private String consecutivo;//numinvoice
    private String dealname;//nombrenegocio
    private String description;//descripcion
    private BigDecimal amount;//precio
    private String ump;//UMP
    private int cantidad_despachada_a_cliente; //moneda
    private LocalDate closedate;//fechaexp
    private String deal_currency_code;
    private String hubspot_owner_id;
    private String pipeline;
    private String dealstage;//etapa

    public String getConsecutivo() {
        return consecutivo;
    }

    public void setConsecutivo(String consecutivo) {
        this.consecutivo = consecutivo;
    }

    public String getDealname() {
        return dealname;
    }

    public void setDealname(String dealname) {
        this.dealname = dealname;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getUmp() {
        return ump;
    }

    public void setUmp(String ump) {
        this.ump = ump;
    }

    public int getCantidad_despachada_a_cliente() {
        return cantidad_despachada_a_cliente;
    }

    public void setCantidad_despachada_a_cliente(int cantidad_despachada_a_cliente) {
        this.cantidad_despachada_a_cliente = cantidad_despachada_a_cliente;
    }

    public LocalDate getClosedate() {
        return closedate;
    }

    public void setClosedate(LocalDate closedate) {
        this.closedate = closedate;
    }

    public String getDeal_currency_code() {
        return deal_currency_code;
    }

    public void setDeal_currency_code(String deal_currency_code) {
        this.deal_currency_code = deal_currency_code;
    }

    public String getHubspot_owner_id() {
        return hubspot_owner_id;
    }

    public void setHubspot_owner_id(String hubspot_owner_id) {
        this.hubspot_owner_id = hubspot_owner_id;
    }

    public String getPipeline() {
        return pipeline;
    }

    public void setPipeline(String pipeline) {
        this.pipeline = pipeline;
    }

    public String getDealstage() {
        return dealstage;
    }

    public void setDealstage(String dealstage) {
        this.dealstage = dealstage;
    }

    @Override
    public String toString() {
        return "{" +
                "\"consecutivo\":\"" + consecutivo + "\"" +
                ", \"dealname\":\"" + dealname + "\"" +
                ", \"description\":\"" + description + "\"" +
                ", \"amount\":" + amount +
                ", \"ump\":\"" + ump + "\"" +
                ", \"cantidad_despachada_a_cliente\":\"" + cantidad_despachada_a_cliente + "\"" +
                ", \"closedate\":\"" + closedate + "\"" +
                ", \"deal_currency_code\":\"" + deal_currency_code + "\"" +
                ", \"hubspot_owner_id\":\"" + hubspot_owner_id + "\"" +
                ", \"pipeline\":\"" + pipeline + "\"" +
                ", \"dealstage\":\"" + dealstage + "\"" +
                '}';
    }
}
