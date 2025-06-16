package com.sumiprint.dealbatch.usecase;

import com.sumiprint.dealbatch.model.Identificator;
import com.sumiprint.dealbatch.model.TraceLog;
import com.sumiprint.dealbatch.model.hubspot.*;
import com.sumiprint.dealbatch.model.mapper.DealMapper;
import com.sumiprint.dealbatch.model.sofsin.Negocio;
import com.sumiprint.dealbatch.repository.IdentificatorRepository;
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
import java.util.*;


@Service
@Slf4j
public class DealServiceImpl implements DealService {

    @Value("${hubspot.service.deal.url}")
    private String urlHubspot;

    @Value("${hubspot.access.token}")
    private String accesToken;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private TraceLogRepository traceLogRepository;

    @Autowired
    private IdentificatorRepository identificatorRepository;

    private final DealMapper invoiceMapper;

    private static final String CATEGORIES = "HUBSPOT_DEFINED";

    private static final int DEALTOCOMPANY = 341;

    private static final String IDCOMPANY = "22654596352";

    private static final String PIPELINE = "134919187";

    private static final String STAGE = "233139326";

    public DealServiceImpl(DealMapper invoiceMapper) {
        this.invoiceMapper = invoiceMapper;
    }

    @Override
    public String sendDealToHubspot(Negocio negocio) {
        log.info("Transformando Factura a Invoice");
        Data data = transform(negocio);

        log.info("Data a integrar {}",data);

        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        headers.set("Authorization", "Bearer "+accesToken);

        HttpEntity<Data> entity = new HttpEntity<>(data, headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(urlHubspot, HttpMethod.POST, entity, String.class);
            return response.getBody();
        }catch (HttpClientErrorException h){
            log.info("{}",h.getMessage());
            traceLogRepository.save(saveTrace("deal",data,h.getMessage()));
        }
        return null;
    }

    private Data transform(Negocio negocio){
        String vendedor = formatCad(negocio.getNombrevendedor());
        String huspotOwner = getHuspotOwner(negocio, vendedor);

        String compania = formatCad(negocio.getNombrecliente());
        log.info("NOMBRE COMPANIA {}",compania);
        String idCompania = getCompanyAsoc(compania);


        Deal deal = invoiceMapper.fromFactura(negocio);
        deal.setPipeline(PIPELINE);
        deal.setDealstage(STAGE);
        deal.setUmp("UN");
        deal.setDeal_currency_code("COP");
        deal.setHubspot_owner_id(huspotOwner);
        TypeAss typeAss = new TypeAss();
        typeAss.setAssociationCategory(CATEGORIES);
        typeAss.setAssociationTypeId(DEALTOCOMPANY);
        ForeignRel foreignRel = new ForeignRel();
        foreignRel.setId(idCompania);
        Association association = new Association();
        association.setTypes(List.of(typeAss));
        association.setTo(foreignRel);
        Data data = new Data();
        data.setAssociations(List.of(association));
        data.setProperties(deal);
        return data;
    }

    private String getHuspotOwner(Negocio negocio, String vendedor) {
        Identificator identificator = null;
        String huspotOwner = "";
        if(Objects.nonNull(vendedor)) {
            identificator = identificatorRepository.findOwner(formatCad(negocio.getNombrevendedor()));
        }

        if(Objects.isNull(identificator) || Objects.isNull(identificator.getId_hubspot())){
            huspotOwner = "1607230109";//Preguntar si se puede colocar un owner por defecto en caso de no existir
            return huspotOwner;
        }

        huspotOwner = identificator.getId_hubspot();

        return huspotOwner;
    }

    private String getCompanyAsoc(String nameCompany){
        Identificator identificator = null;
        String huspotCompany = "";
        if(Objects.nonNull(nameCompany)) {
            identificator = identificatorRepository.findCompany(formatCad(nameCompany));
            huspotCompany = Objects.nonNull(identificator) ? identificator.getId_hubspot() : null;
        }

        if(Objects.isNull(identificator) || Objects.isNull(identificator.getId_hubspot())){
            huspotCompany = IDCOMPANY;//Preguntar si se puede colocar un owner por defecto en caso de no existir
        }
        return huspotCompany;
    }

    private TraceLog saveTrace(String process, Data request, String response){
        TraceLog traceLog = new TraceLog();
        traceLog.setProcess(process);
        traceLog.setRequest(request.toString());
        traceLog.setResponse(response);
        traceLog.setDaterecord(LocalDateTime.now());
        return traceLog;
    }

    private String formatCad(String nombreVendedor){
        if(Objects.isNull(nombreVendedor)){
            return null;
        }
        String cad = nombreVendedor.toUpperCase().replaceAll("Ñ","N");

        return cad.replaceAll("\\s+", " ").replace(" ","%");
    }
}
