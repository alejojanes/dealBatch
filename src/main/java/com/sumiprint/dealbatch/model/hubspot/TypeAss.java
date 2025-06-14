package com.sumiprint.dealbatch.model.hubspot;

public class TypeAss {

    private String associationCategory;
    private int associationTypeId;

    public String getAssociationCategory() {
        return associationCategory;
    }

    public void setAssociationCategory(String associationCategory) {
        this.associationCategory = associationCategory;
    }

    public int getAssociationTypeId() {
        return associationTypeId;
    }

    public void setAssociationTypeId(int associationTypeId) {
        this.associationTypeId = associationTypeId;
    }

    @Override
    public String toString() {
        return "{" +
                "\"associationCategory\":\"" + associationCategory + "\"" +
                ", \"associationTypeId\":" + associationTypeId +
                '}';
    }
}

