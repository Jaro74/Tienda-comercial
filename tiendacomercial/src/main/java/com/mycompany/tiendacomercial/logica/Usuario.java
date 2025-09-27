/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.logica;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.io.Serializable;

/**
 *
 * @author emili
 */

@Entity
public class Usuario extends Persona implements Serializable{
    
    @Id
    private int idUsuario;
    private String nombreUsuario;
    
    private String contrasenia;
    
    //mapear la realación bidireccional
    @ManyToOne
    @JoinColumn(name = "fk_rol")  //tener cuidado ya que si pongo id no puede generar una nueva columna con el mismo nombre
    private Rol unRol;

    public Usuario() {
    }

    public Usuario(int idUsuario, String nombreUsuario, String nombre, String primerApellido, String segundoApellido, String telefono, String email, String contrasenia, Rol unRol) {
        super(nombre, primerApellido, segundoApellido, telefono, email);
        this.idUsuario = idUsuario;
        this.contrasenia = contrasenia;
        this.unRol = unRol;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
    
    

    public Rol getUnRol() {
        return unRol;
    }

    public void setUnRol(Rol unRol) {
        this.unRol = unRol;
    }
    
    

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    
    

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
    
    

    @Override
    public String obtenerInfomacion() {
         return "Usuario: " + getNombre() + " " + getPrimerApellido() + " " + getSegundoApellido() + ", con teléfono: " + getTelefono() + " y email: " + getEmail();
    }

    @Override
    public String ToString() {
        return getNombreUsuario() + " " + getNombre()+ " " + getPrimerApellido() + " " + getSegundoApellido();
    }
    
}
