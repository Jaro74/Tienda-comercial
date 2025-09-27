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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author emili
 */
//MIRAR SI SE TIENE QUE CREAR DE NUEVO EL JPA 
@Entity
public class Proveedor extends Persona implements Serializable, TablaCargar{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idProveedor;
    private String aliasProveedor;
    
     // mapear con la clase usuario de la lista de usuarios de abajo la mapeo referencio a unRol
    @OneToMany (mappedBy = "unProveedor")
    private List <Producto> listaProductos;
    
    @OneToOne (cascade = CascadeType.ALL)
    private DireccionFisica direccionFisica;

    public Proveedor() {
    }

    public Proveedor(String aliasProveedor, String nombre, String primerApellido, String segundoApellido, String telefono, String email, List <Producto> listaProductos, DireccionFisica direccionFisica) {
        super(nombre, primerApellido, segundoApellido, telefono, email);
        
        this.listaProductos = listaProductos;
        this.direccionFisica = direccionFisica;
        this.aliasProveedor = aliasProveedor;
    }

    public String getAliasProveedor() {
        return aliasProveedor;
    }

    public void setAliasProveedor(String aliasProveedor) {
        this.aliasProveedor = aliasProveedor;
    }
    
    
    public List<Producto> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(List<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public DireccionFisica getDireccionFisica() {
        return direccionFisica;
    }

    public void setDireccionFisica(DireccionFisica direccionFisica) {
        this.direccionFisica = direccionFisica;
    }
    
    

    public int getIdProveedor() {
        return idProveedor;
    }

    
      
    

    @Override
    public String obtenerInfomacion() {
        return "Proveedor: " + getNombre() + " " + getPrimerApellido() + " " + getSegundoApellido() + ", con teléfono: " + getTelefono() + " y email: " + getEmail();
        
    }

    @Override
    public Object[] obtenerDatosFila() {
        return new Object[] {
            getIdProveedor(),getAliasProveedor(), getNombre(), getPrimerApellido(), getSegundoApellido(), getTelefono(),
            getEmail(), getDireccionFisica()
        };
    }

    @Override
    public String[] obtenerTitulosColumnas() {
        return new String[] {
            "Id", "Empresa", "Nombre", "Primer Apellido","Segundo Apellido", "Teléfono", "Email", "Dirección"
        };
    }

    @Override
    public String ToString() {
        return getAliasProveedor()+ " " + getNombre()+ " " + getPrimerApellido() + " " + getSegundoApellido();
    }
    
}
