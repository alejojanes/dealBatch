package com.sumiprint.dealbatch.model.hubspot;

public class ForeignRel {

    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "{" +
                "\"id\":" + id +
                "}";
    }
}
