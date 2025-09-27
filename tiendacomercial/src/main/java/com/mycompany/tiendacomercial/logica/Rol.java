/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.logica;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author emili
 */

@Entity
public class Rol implements Serializable {
    // no indico que la genere el sistema porque necesito crear una SuperAdmin
    @Id
    private int idRol;
    private String nombre;
    private String descripcion; 
    
     // mapear con la clase usuario de la lista de usuarios de abajo la mapeo referencio a unRol
    @OneToMany (mappedBy = "unRol")
    private List <Usuario> listaUsuarios;

    public Rol() {
    }

    public Rol(int idRol, String nombre, String descripcion,List <Usuario> listaUsuarios) {
        this.idRol = idRol;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.listaUsuarios = listaUsuarios;
    }

    public List<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public void setListaUsuarios(List<Usuario> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }
    
    

    public int getIdRol() {
        return idRol;
    }
    
    

    public void setIdRol(int idRol) {
        this.idRol = idRol;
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
    
    
    
}
