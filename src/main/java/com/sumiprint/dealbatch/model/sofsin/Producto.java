package com.sumiprint.dealbatch.model.sofsin;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class Producto {

    @Id
    private String hs_sku;
    private String name;
    private double quantity;
    private BigDecimal price;
    private String currency;

    public String getHs_sku() {
        return hs_sku;
    }

    public void setHs_sku(String hs_sku) {
        this.hs_sku = hs_sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    @Override
    public String toString() {
        return "{" +
                "\"hs_sku\":\"" + hs_sku + "\"" +
                ", \"name\":\"" + name + "\"" +
                ", \"quantity\":" + quantity +
                ", \"price\":" + price +
                ", \"currency\":" + currency + "\"" +
                '}';
    }
}
