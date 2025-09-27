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
import jakarta.persistence.OneToMany;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author emili
 */

@Entity
public class Producto implements Serializable, TablaCargar {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idProducto; 
    private String nombre;
    private String descripcion;
    private float precio;
    private int stock;
    
    
    //mapear la realación bidireccional
    @ManyToOne
    @JoinColumn(name = "fk_proveedor")  //tener cuidado ya que si pongo id no puede generar una nueva columna con el mismo nombre
    private Proveedor unProveedor;
    
     // mapear con la clase usuario de la lista de usuarios de abajo la mapeo referencio a unProducto
    @OneToMany (mappedBy = "unProducto")
    private List <DetalleTransaccion> listaDetalleTrans;
    
     // mapear con la clase usuario de la lista de usuarios de abajo la mapeo referencio a unRol
    @OneToMany (mappedBy = "unProducto")
    private List <Categoria> listaCategorias;

    public Producto() {
    }

    public Producto( String nombre, String descripcion, float precio, Proveedor unProveedor, int stock) {
        
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.unProveedor = unProveedor;
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public List<DetalleTransaccion> getListaDetalleTrans() {
        return listaDetalleTrans;
    }

    public void setListaDetalleTrans(List<DetalleTransaccion> listaDetalleTrans) {
        this.listaDetalleTrans = listaDetalleTrans;
    }

    

    public List<Categoria> getListaCategorias() {
        return listaCategorias;
    }

    public void setListaCategorias(List<Categoria> listaCategorias) {
        this.listaCategorias = listaCategorias;
    }
    
    

    public Proveedor getUnProveedor() {
        return unProveedor;
    }

    public void setUnProveedor(Proveedor unProveedor) {
        this.unProveedor = unProveedor;
    }

    
    
    public int getIdProducto() {
        return idProducto;
    }

    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }
    
    public String obetenerInformacion(){
        return "Nombre del producto: " + getNombre() + " descrición: " + getDescripcion() + " precio: " + getPrecio() + "stock" + getStock();
    }

    @Override
    public Object[] obtenerDatosFila() {
        return new Object [] {
        getNombre(),getDescripcion(),getPrecio(),getStock(),getUnProveedor()
        };
    }

    @Override
    public String[] obtenerTitulosColumnas() {
        return new String []{
            "Id", "Nombre", "Descripción", "Precio", "Stock","Proveedor"
        };
    }
    
    
    public String ToString() {
        return getNombre();
    }
    
}
