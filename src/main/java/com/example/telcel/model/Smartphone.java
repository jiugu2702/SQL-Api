package com.example.telcel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "smartphones")
public class Smartphone {

    @Id
    @Column(name = "id_articulo")
    private Integer idArticulo; // No lleva IDENTITY porque ya tienes IDs fijos (1001, 1002...)

    @Column(name = "brand_name", nullable = false)
    private String brandName;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    private BigDecimal price;

    private BigDecimal rating;

    @Column(name = "has_5g")
    private Boolean has5g;

    @Column(name = "processor_brand")
    private String processorBrand;

    @Column(name = "processor_name")
    private String processorName;

    @Column(name = "ram_capacity")
    private Integer ramCapacity;

    @Column(name = "internal_memory")
    private Integer internalMemory;

    @Column(name = "battery_capacity")
    private Integer batteryCapacity;

    private String gama;

    @Column(name = "stock_sucursal", nullable = false)
    private Integer stockSucursal;

    @Column(name = "fecha_registro", insertable = false, updatable = false)
    private LocalDateTime fechaRegistro;

    public Integer getIdArticulo() {
        return idArticulo;
    }

    public void setIdArticulo(Integer idArticulo) {
        this.idArticulo = idArticulo;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public Boolean getHas5g() {
        return has5g;
    }

    public void setHas5g(Boolean has5g) {
        this.has5g = has5g;
    }

    public String getProcessorBrand() {
        return processorBrand;
    }

    public void setProcessorBrand(String processorBrand) {
        this.processorBrand = processorBrand;
    }

    public String getProcessorName() {
        return processorName;
    }

    public void setProcessorName(String processorName) {
        this.processorName = processorName;
    }

    public Integer getRamCapacity() {
        return ramCapacity;
    }

    public void setRamCapacity(Integer ramCapacity) {
        this.ramCapacity = ramCapacity;
    }

    public Integer getInternalMemory() {
        return internalMemory;
    }

    public void setInternalMemory(Integer internalMemory) {
        this.internalMemory = internalMemory;
    }

    public Integer getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(Integer batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public String getGama() {
        return gama;
    }

    public void setGama(String gama) {
        this.gama = gama;
    }

    public Integer getStockSucursal() {
        return stockSucursal;
    }

    public void setStockSucursal(Integer stockSucursal) {
        this.stockSucursal = stockSucursal;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return "Smartphones [idArticulo=" + idArticulo + ", brandName=" + brandName + ", model=" + model + ", price="
                + price + ", rating=" + rating + ", has5g=" + has5g + ", processorBrand=" + processorBrand
                + ", processorName=" + processorName + ", ramCapacity=" + ramCapacity + ", internalMemory="
                + internalMemory + ", batteryCapacity=" + batteryCapacity + ", gama=" + gama + ", stockSucursal="
                + stockSucursal + ", fechaRegistro=" + fechaRegistro + "]";
    }

}