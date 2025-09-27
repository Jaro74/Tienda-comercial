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
public class Cliente extends Persona implements Serializable, TablaCargar{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCliente;
    
     // mapear con la clase usuario de la lista de usuarios de abajo la mapeo referencio a unRol
    @OneToMany (mappedBy = "unCliente")
    private List <Transaccion> listaTransaccion;
    
    @OneToOne (cascade = CascadeType.ALL)  //Cada cliente tiene una única dirección física y una única dirección de envío.
    //cascade = CascadeType.ALL permite que al guardar el cliente, también se guarden sus direcciones automáticamente
    private DireccionEnvio direccionEnvio;
    
    @OneToOne (cascade = CascadeType.ALL)
    private DireccionFisica direccionFisica;

    public Cliente() {
    }

    public Cliente( String nombre, String primerApellido, String segundoApellido, String telefono, String email, DireccionEnvio direccionEnvio, DireccionFisica direccionFisica) {
        super(nombre, primerApellido, segundoApellido, telefono, email);
        this.direccionEnvio = direccionEnvio;
        this.direccionFisica = direccionFisica;
    }

    public List<Transaccion> getListaTransaccion() {
        return listaTransaccion;
    }

    public void setListaTransaccion(List<Transaccion> listaTransaccion) {
        this.listaTransaccion = listaTransaccion;
    }
    
    

   

    public DireccionEnvio getDireccionEnvio() {
        return direccionEnvio;
    }

    public void setDireccionEnvio(DireccionEnvio direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }

    public DireccionFisica getDireccionFisica() {
        return direccionFisica;
    }

    public void setDireccionFisica(DireccionFisica direccionFisica) {
        this.direccionFisica = direccionFisica;
    }
    
    

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    
    

    @Override
    public String obtenerInfomacion() {
        return "Cliente: " + getNombre() + " " + getPrimerApellido() + " " + getSegundoApellido() + ", con teléfono: " + getTelefono() + " y email: " + getEmail();
    }
    
    


    //implementar interfaz, de momento me falta hacerla en la IGU
    @Override
    public Object[] obtenerDatosFila() {
        return new Object[] {
            getIdCliente(), getNombre(), getPrimerApellido(), getSegundoApellido(),
            getTelefono(), getEmail(), getDireccionFisica(), getDireccionEnvio()
        };
    }

    @Override
    public String[] obtenerTitulosColumnas() {
          return new String[] {
            "Id", "Nombre", "Primer apellido", "Segundo apellido",
            "Teléfono", "Email", "Dirección física", "Dirección de envío"
        };
    }

    @Override
    public String ToString() {
        return getNombre()+ " " + getPrimerApellido() + " " + getSegundoApellido();
    }
    
    public String getNombreCompleto() {
        return getNombre() + " " + getPrimerApellido () + " " + getSegundoApellido ();
}
    
}
