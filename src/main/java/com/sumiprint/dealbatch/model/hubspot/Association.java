package com.sumiprint.dealbatch.model.hubspot;

import java.util.List;

public class Association {

    private List<TypeAss> types;

    private ForeignRel to;

    public List<TypeAss> getTypes() {
        return types;
    }

    public void setTypes(List<TypeAss> types) {
        this.types = types;
    }

    public ForeignRel getTo() {
        return to;
    }

    public void setTo(ForeignRel to) {
        this.to = to;
    }

    @Override
    public String toString() {
        return "{" +
                "\"types\":" + types +
                ", \"to\":" + to +
                '}';
    }
}
