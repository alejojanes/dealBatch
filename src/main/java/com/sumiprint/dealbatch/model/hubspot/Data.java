package com.sumiprint.dealbatch.model.hubspot;

import java.util.List;

public class Data {

    private List<Association> associations;

    private Deal properties;

    public List<Association> getAssociations() {
        return associations;
    }

    public void setAssociations(List<Association> associations) {
        this.associations = associations;
    }

    public Deal getProperties() {
        return properties;
    }

    public void setProperties(Deal properties) {
        this.properties = properties;
    }

    @Override
    public String toString() {
        return "{" +
                "\"associations\":" + associations +
                ", \"properties\":" + properties +
                "}";
    }
}
