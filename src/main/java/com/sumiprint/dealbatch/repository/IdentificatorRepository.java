package com.sumiprint.dealbatch.repository;

import com.sumiprint.dealbatch.model.Identificator;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IdentificatorRepository extends CrudRepository<Identificator, Long> {

    @Query(value = "select *\n" +
            "from IDENTIFICATORS i where i.process = 'OWNERS' and UPPER(id) like ?1",nativeQuery = true)
    Identificator findOwner(String name);

    @Query(value = "select *\n" +
            "from IDENTIFICATORS i where i.process = 'COMPANIES' and id = ?1",nativeQuery = true)
    Identificator findCompany(String name);

    @Query(value = "select * from identificators where process = 'DEALS' and id = ?1", nativeQuery = true)
    Identificator findRecord(String id);
}
