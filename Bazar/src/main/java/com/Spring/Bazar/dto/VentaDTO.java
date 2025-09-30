
package com.Spring.Bazar.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class VentaDTO {
    
    private Long codigo_venta;
    private double total;
    private int cantProd;
    private String nombre;
    private String apellido;

    public VentaDTO(Long codigo_venta, double total, int cantProd, String nombre, String apellido) {
        this.codigo_venta = codigo_venta;
        this.total = total;
        this.cantProd = cantProd;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public VentaDTO() {
    }

    public Long getCodigo_venta() {
        return codigo_venta;
    }

    public void setCodigo_venta(Long codigo_venta) {
        this.codigo_venta = codigo_venta;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public int getCantProd() {
        return cantProd;
    }

    public void setCantProd(int cantProd) {
        this.cantProd = cantProd;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    
}
