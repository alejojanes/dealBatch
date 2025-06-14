package com.sumiprint.dealbatch.model.hubspot;

import com.sumiprint.dealbatch.model.sofsin.Producto;

import java.util.List;

public class DataLineItem {

    private List<Association> associations;

    private Producto properties;

    public List<Association> getAssociations() {
        return associations;
    }

    public void setAssociations(List<Association> associations) {
        this.associations = associations;
    }

    public Producto getProperties() {
        return properties;
    }

    public void setProperties(Producto properties) {
        this.properties = properties;
    }

    @Override
    public String toString() {
        return "{" +
                "\"associations\":" + associations +
                ", \"properties\":" + properties +
                '}';
    }
}
