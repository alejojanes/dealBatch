package com.sumiprint.dealbatch.model.sofsin;

import java.math.BigDecimal;

public class Negocio {

    private Long id;
    private String numfactura;
    private String nombrenegocio;
    private String fechaexp;
    private BigDecimal precio;
    private String moneda;
    private String idvendedor;
    private String nombrevendedor;
    private String nitcliente;
    private String nombrecliente;
    private String tipopedi;
    private String numpedi;
    private String fechacreacion;
    private String propietario;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumfactura() {
        return numfactura;
    }

    public void setNumfactura(String numfactura) {
        this.numfactura = numfactura;
    }

    public String getNombrenegocio() {
        return nombrenegocio;
    }

    public void setNombrenegocio(String nombrenegocio) {
        this.nombrenegocio = nombrenegocio;
    }

    public String getFechaexp() {
        return fechaexp;
    }

    public void setFechaexp(String fechaexp) {
        this.fechaexp = fechaexp;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public String getMoneda() {
        return moneda;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }

    public String getIdvendedor() {
        return idvendedor;
    }

    public void setIdvendedor(String idvendedor) {
        this.idvendedor = idvendedor;
    }

    public String getNombrevendedor() {
        return nombrevendedor;
    }

    public void setNombrevendedor(String nombrevendedor) {
        this.nombrevendedor = nombrevendedor;
    }

    public String getNitcliente() {
        return nitcliente;
    }

    public void setNitcliente(String nitcliente) {
        this.nitcliente = nitcliente;
    }

    public String getNombrecliente() {
        return nombrecliente;
    }

    public void setNombrecliente(String nombrecliente) {
        this.nombrecliente = nombrecliente;
    }

    public String getTipopedi() {
        return tipopedi;
    }

    public void setTipopedi(String tipopedi) {
        this.tipopedi = tipopedi;
    }

    public String getNumpedi() {
        return numpedi;
    }

    public void setNumpedi(String numpedi) {
        this.numpedi = numpedi;
    }

    public String getFechacreacion() {
        return fechacreacion;
    }

    public void setFechacreacion(String fechacreacion) {
        this.fechacreacion = fechacreacion;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    @Override
    public String toString() {
        return "{" +
                "id=" + id +
                ", numfactura='" + numfactura + '\'' +
                ", nombrenegocio='" + nombrenegocio + '\'' +
                ", fechaexp='" + fechaexp + '\'' +
                ", precio=" + precio +
                ", moneda='" + moneda + '\'' +
                ", idvendedor='" + idvendedor + '\'' +
                ", nombrevendedor='" + nombrevendedor + '\'' +
                ", nitcliente='" + nitcliente + '\'' +
                ", nombrecliente='" + nombrecliente + '\'' +
                ", tipopedi='" + tipopedi + '\'' +
                ", numpedi='" + numpedi + '\'' +
                ", fechacreacion='" + fechacreacion + '\'' +
                ", propietario='" + propietario + '\'' +
                '}';
    }
}
