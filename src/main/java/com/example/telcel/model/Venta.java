package com.example.telcel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventas")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_venta")
    private Integer idVenta;

    @ManyToOne
    @JoinColumn(name = "id_cliente", referencedColumnName = "id_cliente")
    private Cliente clientes; // Vinculación con el objeto de tipo Clientes

    @Column(name = "fecha_venta", insertable = false, updatable = false)
    private LocalDateTime fechaVenta;

    @Column(name = "total_venta", nullable = false)
    private BigDecimal totalVenta;

    // Getters y Setters
    public Integer getIdVenta() { return idVenta; }
    public void setIdVenta(Integer idVenta) { this.idVenta = idVenta; }

    public Cliente getClientes() { return clientes; }
    public void setClientes(Cliente clientes) { this.clientes = clientes; }

    public LocalDateTime getFechaVenta() { return fechaVenta; }
    public void setFechaVenta(LocalDateTime fechaVenta) { this.fechaVenta = fechaVenta; }

    public BigDecimal getTotalVenta() { return totalVenta; }
    public void setTotalVenta(BigDecimal totalVenta) { this.totalVenta = totalVenta; }


    @Override
    public String toString() {
        return "Ventas [idVenta=" + idVenta + ", clientes=" + clientes + ", fechaVenta=" + fechaVenta + ", totalVenta="
                + totalVenta + "]";
    }
    
}