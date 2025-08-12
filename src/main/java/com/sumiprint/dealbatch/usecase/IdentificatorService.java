package com.sumiprint.dealbatch.usecase;


import com.sumiprint.dealbatch.model.Identificator;

public interface IdentificatorService {

    Identificator save(com.sumiprint.dealbatch.model.Identificator identificator);

    Identificator findRecord(String id);
}
