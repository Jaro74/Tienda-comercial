/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.logica;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.io.Serializable;

/**
 *
 * @author emili
 */
@Entity
public class DetalleTransaccion implements Serializable, TablaCargar {
    
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int idDetalle;
    
    @ManyToOne
    @JoinColumn(name = "fk_venta")
    private Transaccion unaTransaccion;
    
    @ManyToOne
    @JoinColumn(name = "fk_producto")
    private Producto unProducto;
    
    
    private int cantidad;
    private float precioUnitario;
    private float subtotal;

    public DetalleTransaccion() {
    }

    public DetalleTransaccion(int idDetalle, Transaccion unaTransaccion, Producto unProducto, int cantidad, float precioUnitario, float subtotal) {
        this.idDetalle = idDetalle;
        this.unaTransaccion = unaTransaccion;
        this.unProducto = unProducto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = cantidad * precioUnitario;
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public Transaccion getUnaTransaccion() {
        return unaTransaccion;
    }

    public void setUnaTransaccion(Transaccion unaTransaccion) {
        this.unaTransaccion = unaTransaccion;
    }

    public Producto getUnProducto() {
        return unProducto;
    }

    public void setUnProducto(Producto unProducto) {
        this.unProducto = unProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public float getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(float precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public float getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(float subtotal) {
        this.subtotal = subtotal;
    }

    @Override
    public Object[] obtenerDatosFila() {
        return new Object []{
            getIdDetalle(),getUnaTransaccion(),getUnProducto(),getCantidad(),getPrecioUnitario(),getSubtotal()
        };
    }

    @Override
    public String[] obtenerTitulosColumnas() {
        return new String []{
            "Id", "Transaccion","Producto", "Cantidad", "Precio unidad", "Subtotal"
        };
    }
    
    
    
    
    
}
