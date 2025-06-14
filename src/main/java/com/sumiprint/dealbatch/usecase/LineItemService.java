package com.sumiprint.dealbatch.usecase;

import com.sumiprint.dealbatch.model.hubspot.LineItemBatch;
import com.sumiprint.dealbatch.model.sofsin.Producto;

import java.util.List;

public interface LineItemService {

    List<Producto> getLineItems(String tipopedi, String numpedi);

    String sendLineItemToHubspot(LineItemBatch lineItemBatch);
}
