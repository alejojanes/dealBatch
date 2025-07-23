package com.sumiprint.dealbatch.usecase;

import com.sumiprint.dealbatch.model.TraceLog;
import com.sumiprint.dealbatch.model.hubspot.*;
import com.sumiprint.dealbatch.model.sofsin.Negocio;
import com.sumiprint.dealbatch.model.sofsin.Producto;
import com.sumiprint.dealbatch.repository.ProductoRepository;
import com.sumiprint.dealbatch.repository.TraceLogRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class LineItemServiceImpl implements LineItemService{

    @Value("${hubspot.service.lineitem.url}")
    private String urlHubspot;

    @Value("${hubspot.access.token}")
    private String accesToken;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private TraceLogRepository traceLogRepository;

    @Override
    public List<Producto> getLineItems(String tipopedi, String numpedi) {
        return productoRepository.getItems(tipopedi,numpedi);
    }

    @Override
    public String sendLineItemToHubspot(LineItemBatch lineItemBatch) {
        log.info("Transformando Producto a Line Item");

        log.info("Data a integrar {}",lineItemBatch);

        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        headers.set("Authorization", "Bearer "+accesToken);

        HttpEntity<LineItemBatch> entity = new HttpEntity<>(lineItemBatch, headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(urlHubspot, HttpMethod.POST, entity, String.class);
            return response.getBody();
        }catch (HttpClientErrorException h){
            log.info("{}",h.getMessage());
            traceLogRepository.save(saveTrace("lineitem-deal",lineItemBatch,h.getMessage()));
        }
        return null;
    }

    private TraceLog saveTrace(String process, LineItemBatch request, String response){
        TraceLog traceLog = new TraceLog();
        traceLog.setProcess(process);
        traceLog.setRequest(request.toString());
        traceLog.setResponse(response);
        traceLog.setDaterecord(LocalDateTime.now());
        return traceLog;
    }

}
