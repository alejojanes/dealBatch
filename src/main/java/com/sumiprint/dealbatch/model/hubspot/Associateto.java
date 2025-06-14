package com.sumiprint.dealbatch.model.hubspot;

public class Associateto {

    private String id;

    public Associateto(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "{" +
                "\"id\":\"" + id + "\"" +
                "}";
    }
}
