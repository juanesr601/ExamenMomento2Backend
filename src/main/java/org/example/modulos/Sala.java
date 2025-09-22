package org.example.modulos;

public class Sala {
    private Integer id;

    private Integer numero;

    private Integer capacidad;

    private String tipo;

    private String ubicacion;

    private String sistemaSonido;

    private String estado;

    private Double precio;

    private Boolean accesibilidad;

    public Sala() {
    }

    public Sala(Integer id, Integer numero, Integer capacidad, String tipo, String ubicacion, String sistemaSonido, String estado, Double precio, Boolean accesibilidad) {
        this.id = id;
        this.numero = numero;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.sistemaSonido = sistemaSonido;
        this.estado = estado;
        this.precio = precio;
        this.accesibilidad = accesibilidad;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getSistemaSonido() {
        return sistemaSonido;
    }

    public void setSistemaSonido(String sistemaSonido) {
        this.sistemaSonido = sistemaSonido;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Boolean getAccesibilidad() {
        return accesibilidad;
    }

    public void setAccesibilidad(Boolean accesibilidad) {
        this.accesibilidad = accesibilidad;
    }
}
