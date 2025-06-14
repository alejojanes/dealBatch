package com.sumiprint.dealbatch.model.mapper;


import com.sumiprint.dealbatch.model.hubspot.Deal;
import com.sumiprint.dealbatch.model.sofsin.Negocio;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DealMapper {

    @Mapping(source = "numfactura", target = "consecutivo")
    @Mapping(source = "nombrenegocio", target = "dealname")
    @Mapping(source = "precio", target = "amount")
    @Mapping(source = "fechaexp", target = "closedate")
    Deal fromFactura(Negocio factura);

}
