package com.sumiprint.dealbatch.repository;

import com.sumiprint.dealbatch.model.sofsin.Producto;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends CrudRepository<Producto, String> {

    @Query(value = "select ip.pedcodiitem as hs_sku,ii.itedesclarg as name,ip.pedump,ip.pedcantpediump as quantity,ip.pedprectotabrutmenodescarti/ip.pedcantpediump as price, 'COP' as currency " +
            "from in_pediddetal ip join in_items ii on ip.pedcodiitem = ii.itecodigo " +
            "where ip.pedtipocons = ?1 and ip.pedconsecutivo=?2",nativeQuery = true)
    List<Producto> getItems(String tipopedi, String numpedi);

}
