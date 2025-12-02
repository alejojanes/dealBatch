package com.sumiprint.dealbatch.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Entity
public class ControlProcess implements Serializable {

    private String lastId;
    @Id
    private String process;
    private LocalDateTime lastDate;

    public String getLastId() {
        return lastId;
    }

    public void setLastId(String lastId) {
        this.lastId = lastId;
    }

    public String getProcess() {
        return process;
    }

    public void setProcess(String process) {
        this.process = process;
    }

    public LocalDateTime getLastDate() {
        return lastDate;
    }

    public void setLastDate(LocalDateTime lastDate) {
        this.lastDate = lastDate;
    }

    @Override
    public String toString() {
        return "ControlProcess{" +
                "lastId=" + lastId +
                ", process='" + process + '\'' +
                ", lastDate=" + lastDate +
                '}';
    }
}
