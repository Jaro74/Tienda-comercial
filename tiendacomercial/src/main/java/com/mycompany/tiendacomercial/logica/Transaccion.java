/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.logica;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author emili
 */

@Entity
public class Transaccion implements Serializable,TablaCargar {
    
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int idTrans;
    
    private float totalSinIva;
    private float total;
    
    @ManyToOne
    @JoinColumn(name = "fk_cliente")  //tener cuidado ya que si pongo id no puede generar una nueva columna con el mismo nombre
    private Cliente unCliente;
    
    @OneToMany(mappedBy = "unaTransaccion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List <DetalleTransaccion> detalles = new ArrayList<>();

    public Transaccion() {
    }

    public Transaccion(int idTrans, float totalSinIva, float total, Cliente unCliente) {
        this.idTrans = idTrans;
        this.totalSinIva = totalSinIva;
        this.total = total;
        this.unCliente = unCliente;
    }

    public int getIdTrans() {
        return idTrans;
    }

    public void setIdTrans(int idTrans) {
        this.idTrans = idTrans;
    }

    public float getTotalSinIva() {
        return totalSinIva;
    }

    public void setTotalSinIva(float totalSinIva) {
        this.totalSinIva = totalSinIva;
    }

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public Cliente getUnCliente() {
        return unCliente;
    }

    public void setUnCliente(Cliente unCliente) {
        this.unCliente = unCliente;
    }

    public List<DetalleTransaccion> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleTransaccion> detalles) {
        this.detalles = detalles;
    }
    
    //valorar si se abre solo con la IGUI esta tabla incluir los datos cliente y detalles
    /*@Override
    public Object[] obtenerDatosFila() {
        return new Object [] {
            getIdTrans(),getTotalSinIva(),getTotal(),getUnCliente(),getDetalles()
        };
    }

    @Override
    public String[] obtenerTitulosColumnas() {
        return new String []{
            "Id", "Total sin iva", "Total", "Cliente", "Detalles"
        };
    }
    */
    @Override
    public Object[] obtenerDatosFila() {
        return new Object [] {
            getIdTrans(),getUnCliente().getNombre(), getUnCliente().getPrimerApellido(), getUnCliente().getSegundoApellido()
                ,getTotalSinIva(),getTotal(),getDetalles()
        };
    }

    @Override
    public String[] obtenerTitulosColumnas() {
        return new String []{
            "Id","Nombre", "Primer apellido", " Segundo apellido", "Total sin iva", "Total", "Detalles"
        };
    }
    
    
    
}
