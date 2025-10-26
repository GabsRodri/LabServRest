package co.edu.uniandes.csw.mueblesdelosalpes.dto;

import java.io.Serializable;

/**
 * Representa una oferta realizada por un comprador sobre un mueble.
 */
public class Oferta implements Serializable {

    private Long id;
    private String nombreMueble;
    private double precio;
    private String comprador;

    public Oferta() {}

    public Oferta(Long id, String nombreMueble, double precio, String comprador) {
        this.id = id;
        this.nombreMueble = nombreMueble;
        this.precio = precio;
        this.comprador = comprador;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreMueble() {
        return nombreMueble;
    }

    public void setNombreMueble(String nombreMueble) {
        this.nombreMueble = nombreMueble;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getComprador() {
        return comprador;
    }

    public void setComprador(String comprador) {
        this.comprador = comprador;
    }
}
