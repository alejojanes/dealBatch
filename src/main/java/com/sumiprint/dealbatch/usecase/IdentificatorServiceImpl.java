package com.sumiprint.dealbatch.usecase;

import com.sumiprint.dealbatch.model.Identificator;
import com.sumiprint.dealbatch.repository.IdentificatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class IdentificatorServiceImpl implements IdentificatorService {

    @Autowired
    private IdentificatorRepository identificatorRepository;

    @Override
    public Identificator save(Identificator identificator) {
        return identificatorRepository.save(identificator);
    }

    @Override
    public Identificator findRecord(String id) {
        return identificatorRepository.findRecord(id);
    }

}
