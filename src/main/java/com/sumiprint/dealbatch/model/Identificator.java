package com.sumiprint.dealbatch.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serializable;

@Entity
@Table(name = "IDENTIFICATORS")
public class Identificator implements Serializable {

    @Id
    private String id;
    private String id_hubspot;
    private String process;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId_hubspot() {
        return id_hubspot;
    }

    public void setIdHubspot(String id_hubspot) {
        this.id_hubspot = id_hubspot;
    }

    public String getProcess() {
        return process;
    }

    public void setProcess(String process) {
        this.process = process;
    }
}
