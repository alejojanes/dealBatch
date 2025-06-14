package com.sumiprint.dealbatch.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "TRACE_LOG")
public class TraceLog implements Serializable {

    @Id
    @GeneratedValue(generator="TRACE_SEQ")
    @SequenceGenerator(name="TRACE_SEQ",sequenceName="TRACE_SEQ", allocationSize=1)
    private Long id;
    private String process;
    private String request;
    private String response;
    private LocalDateTime daterecord;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProcess() {
        return process;
    }

    public void setProcess(String process) {
        this.process = process;
    }

    public String getRequest() {
        return request;
    }

    public void setRequest(String request) {
        this.request = request;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public LocalDateTime getDaterecord() {
        return daterecord;
    }

    public void setDaterecord(LocalDateTime daterecord) {
        this.daterecord = daterecord;
    }

    @Override
    public String toString() {
        return "{" +
                "id=" + id +
                ", process='" + process + '\'' +
                ", request='" + request + '\'' +
                ", logResponse='" + response + '\'' +
                ", dateRecord=" + daterecord +
                '}';
    }
}
