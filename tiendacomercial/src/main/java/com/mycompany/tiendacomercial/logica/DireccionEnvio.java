/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.logica;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.io.Serializable;

/**
 *
 * @author emili
 */
@Entity
public class DireccionEnvio extends Direccion implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDirecEnvio;

    public DireccionEnvio() {
    }

    public DireccionEnvio( String calle, String ciudad, String codigoPostal, String pais) {
        super(calle, ciudad, codigoPostal, pais);
        
    }

    public int getIdDirecEnvio() {
        return idDirecEnvio;
    }

    
    
    

    @Override
    public String obtenerInfomacion() {
         return "Dirección de envío. Calle : " + getCalle()+ " en " + getCiudad()+ " CP:  " + getCodigoPostal() + ", país " + getPais();
    }
    
}
