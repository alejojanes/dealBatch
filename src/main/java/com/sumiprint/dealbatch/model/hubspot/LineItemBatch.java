package com.sumiprint.dealbatch.model.hubspot;

import java.util.List;

public class LineItemBatch {

    private List<DataLineItem> inputs;

    public List<DataLineItem> getInputs() {
        return inputs;
    }

    public void setInputs(List<DataLineItem> inputs) {
        this.inputs = inputs;
    }

    @Override
    public String toString() {
        return "{" +
                "\"inputs\":" + inputs +
                '}';
    }
}
