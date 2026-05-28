package com.example.telcel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "detalles_ventas")
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle")
    private Integer idDetalle;

    @ManyToOne
    @JoinColumn(name = "id_venta", nullable = false)
    private Venta venta; // Relación con la tabla Ventas

    @ManyToOne
    @JoinColumn(name = "id_articulo", nullable = false)
    private Smartphone smartphone; // Relación con la tabla Smartphones

    @Column(nullable = false)
    private Integer cantidad;

    @Column(name = "precio_unitario", nullable = false)
    private BigDecimal precioUnitario;


    public Integer getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(Integer idDetalle) {
        this.idDetalle = idDetalle;
    }

    public Venta getVentas() {
        return venta;
    }

    public void setVentas(Venta ventas) {
        this.venta = ventas;
    }

    public Smartphone getSmartphones() {
        return smartphone;
    }

    public void setSmartphones(Smartphone smartphone) {
        this.smartphone = smartphone;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    @Override
    public String toString() {
        return "DetallesVentas [idDetalle=" + idDetalle + ", ventas=" + venta + ", smartphones=" + smartphone
                + ", cantidad=" + cantidad + ", precioUnitario=" + precioUnitario + "]";
    }

    
}