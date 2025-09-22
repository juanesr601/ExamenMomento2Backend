package org.example.modulos;

public class Asiento {
    private Integer id;

    private String fila;

    private Integer numero;

    private Boolean esVip;

    private String estado;

    private String ubicacion;

    private String material;

    private Boolean accesibilidad;

    private Double precioExtra;

    public Asiento() {
    }

    public Asiento(Integer id, String fila, Integer numero, Boolean esVip, String estado, String ubicacion, String material, Boolean accesibilidad, Double precioExtra) {
        this.id = id;
        this.fila = fila;
        this.numero = numero;
        this.esVip = esVip;
        this.estado = estado;
        this.ubicacion = ubicacion;
        this.material = material;
        this.accesibilidad = accesibilidad;
        this.precioExtra = precioExtra;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFila() {
        return fila;
    }

    public void setFila(String fila) {
        this.fila = fila;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Boolean getEsVip() {
        return esVip;
    }

    public void setEsVip(Boolean esVip) {
        this.esVip = esVip;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public Boolean getAccesibilidad() {
        return accesibilidad;
    }

    public void setAccesibilidad(Boolean accesibilidad) {
        this.accesibilidad = accesibilidad;
    }

    public Double getPrecioExtra() {
        return precioExtra;
    }

    public void setPrecioExtra(Double precioExtra) {
        this.precioExtra = precioExtra;
    }
}
