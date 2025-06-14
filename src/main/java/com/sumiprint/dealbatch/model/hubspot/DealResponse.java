package com.sumiprint.dealbatch.model.hubspot;

public class DealResponse {

    private String id;
    private DealResponseProp properties;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public DealResponseProp getProperties() {
        return properties;
    }

    public void setProperties(DealResponseProp properties) {
        this.properties = properties;
    }
}
