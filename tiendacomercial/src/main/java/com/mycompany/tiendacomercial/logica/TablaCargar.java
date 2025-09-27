/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.tiendacomercial.logica;

/**
 *
 * @author emili
 */
/* Creo interfaz para mas adelante incorporala para evitar repetición de codigo
   Reutilizable para cualquier entidad que implemente TablaCargar
   
*/

public interface TablaCargar {
   Object[] obtenerDatosFila();
   String[] obtenerTitulosColumnas(); 
}
