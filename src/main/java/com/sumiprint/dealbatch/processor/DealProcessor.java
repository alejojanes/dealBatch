package com.sumiprint.dealbatch.processor;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.sumiprint.dealbatch.model.ControlProcess;
import com.sumiprint.dealbatch.model.Identificator;
import com.sumiprint.dealbatch.model.hubspot.*;
import com.sumiprint.dealbatch.model.sofsin.Negocio;
import com.sumiprint.dealbatch.model.sofsin.Producto;
import com.sumiprint.dealbatch.usecase.DealService;
import com.sumiprint.dealbatch.usecase.IdentificatorService;
import com.sumiprint.dealbatch.usecase.LineItemService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DealProcessor implements ItemProcessor<Negocio, com.sumiprint.dealbatch.model.ControlProcess> {

    private static final Logger log = LoggerFactory.getLogger(DealProcessor.class);
    private static final String PROCESS = "DEALS";

    @Autowired
    private DealService dealService;
    @Autowired
    private LineItemService lineItemService;
    @Autowired
    private IdentificatorService identificatorService;

    private static final String CATEGORIES = "HUBSPOT_DEFINED";

    private static final int LINEITEMTODEAL = 20;

    ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public ControlProcess process(Negocio item) throws Exception {
        String res = "";
        List<Producto> products = new ArrayList<>();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        List<Producto> lineItems = lineItemService.getLineItems(item.getTipopedi(), item.getNumpedi());

        transformList(lineItems, products);

        lineItems.clear();

        if (!products.isEmpty()) {

            Identificator iden = identificatorService.findRecord(item.getNombrenegocio());

            if (Objects.isNull(iden) || Objects.isNull(iden.getId_hubspot())) {

                log.info("Integrando negocio {}", item);
                res = dealService.sendDealToHubspot(item);
                log.info("Response deal {}", res);

                if (Objects.nonNull(res)) {

                    DealResponse dealResponse = objectMapper.readValue(res, DealResponse.class);

                    if (products.size() > 100) log.info("Mas de 100");
                    else log.info("Size: {}", products.size());

                    List<List<Producto>> chunks = splitList(products, 100);

                    for (List<Producto> chunk : chunks) {
                        String lineItemResponse = lineItemService.sendLineItemToHubspot(createInputBatch(dealResponse.getId(), chunk));
                        log.info("Response lineItem {}", lineItemResponse);
                    }

                    Gson gson = new Gson();
                    DealResponse response = gson.fromJson(res, DealResponse.class);

                    if (Objects.nonNull(response) && Objects.nonNull(response.getProperties().getConsecutivo())) {
                        Identificator identificator = new Identificator();
                        identificator.setId(item.getNombrenegocio());
                        identificator.setIdHubspot(response.getId());
                        identificator.setProcess(PROCESS);
                        identificatorService.save(identificator);
                    }
                }
            }
        }

        log.info("Item procesado {}",item);
        ControlProcess controlProcessCursor = new ControlProcess();
        controlProcessCursor.setProcess(PROCESS);
        controlProcessCursor.setLastId(item.getFechacreacion());
        controlProcessCursor.setLastDate(LocalDateTime.now());

        return controlProcessCursor;
    }


private List<Producto> transformList(List<Producto> in, List<Producto> out) {
    for (Producto p : in) {
        Producto pr = new Producto();
        pr.setHs_sku(p.getHs_sku());
        pr.setName(p.getName());
        pr.setPrice(p.getPrice());
        pr.setQuantity(p.getQuantity());
        pr.setCurrency(p.getCurrency());
        out.add(pr);
    }

    return out;
}

private LineItemBatch createInputBatch(String idDeal, List<Producto> productos) {
    List<DataLineItem> inputs = new ArrayList<>();

    for (Producto p : productos) {
        DataLineItem dataLineItem = new DataLineItem();
        dataLineItem.setProperties(p);

        TypeAss typeAss = new TypeAss();
        typeAss.setAssociationCategory(CATEGORIES);
        typeAss.setAssociationTypeId(LINEITEMTODEAL);
        ForeignRel foreignRel = new ForeignRel();
        foreignRel.setId(idDeal);
        Association association = new Association();
        association.setTypes(List.of(typeAss));
        association.setTo(foreignRel);
        dataLineItem.setAssociations(List.of(association));

        inputs.add(dataLineItem);
    }

    LineItemBatch lineItemBatch = new LineItemBatch();
    lineItemBatch.setInputs(inputs);

    return lineItemBatch;
}

public static <T> List<List<T>> splitList(List<T> list, int chunkSize) {
    List<List<T>> result = new ArrayList<>();
    for (int i = 0; i < list.size(); i += chunkSize) {
        int end = Math.min(i + chunkSize, list.size());
        result.add(list.subList(i, end));
    }
    return result;
}
}
