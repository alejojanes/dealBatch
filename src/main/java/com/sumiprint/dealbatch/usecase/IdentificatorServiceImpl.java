package com.sumiprint.dealbatch.usecase;

import com.sumiprint.dealbatch.model.Identificator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class IdentificatorServiceImpl implements IdentificatorService {

    @Autowired
    private com.sumiprint.dealbatch.repository.IdentificatorRepository identificatorRepository;

    @Override
    public Identificator save(Identificator identificator) {
        return identificatorRepository.save(identificator);
    }

}
