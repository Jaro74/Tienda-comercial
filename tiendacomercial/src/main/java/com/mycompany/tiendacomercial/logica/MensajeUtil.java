/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.logica;

import javax.swing.JTextField;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class MensajeUtil {

    public static void mostrarMensaje(String mensaje, String tipo, String titulo) {
        JOptionPane optionPane = new JOptionPane(mensaje); // ¡No olvides pasar el mensaje!
        
        switch (tipo) {
            case "Info":
                optionPane.setMessageType(JOptionPane.INFORMATION_MESSAGE);
                break;
            case "Error":
                optionPane.setMessageType(JOptionPane.ERROR_MESSAGE);
                break;
            default:
                optionPane.setMessageType(JOptionPane.PLAIN_MESSAGE);
                break;
        }

        JDialog dialog = optionPane.createDialog(titulo);
        dialog.setAlwaysOnTop(true);
        dialog.setVisible(true);
    }
    
    

    public class Utilidades {

        /**
         * Calcula el total a partir de precio y cantidad obtenidos de JTextFields,
         * y lo muestra en el JTextField de total.
         *
         * @param txtPrecio  JTextField que contiene el precio (float)
         * @param txtCantidad JTextField que contiene la cantidad (int)
         * @param txtTotal  JTextField donde se mostrará el resultado
         */
        public static void calcularTotal(JTextField txtPrecio, JTextField txtCantidad, JTextField txtTotal) {
            try {
                float precio = Float.parseFloat(txtPrecio.getText());
                int cantidad = Integer.parseInt(txtCantidad.getText());

                float total = precio * cantidad;

                txtTotal.setText(String.format("%.2f", total));
            } catch (NumberFormatException e) {
                txtTotal.setText("");
            }
        }

        /**
         * Versión genérica que calcula el total y devuelve el valor numérico.
         *
         * @param precio   Precio como float
         * @param cantidad Cantidad como int
         * @return total como float
         */
        public static float calcularTotal(float precio, int cantidad) {
            return precio * cantidad;
        }
    }
    
    /**
     * Agrega automáticamente un DocumentListener a los JTextField de precio y cantidad
     * para recalcular el total en txtTotal cada vez que cambien.
     *
     * @param txtPrecio   JTextField con el precio
     * @param txtCantidad JTextField con la cantidad
     * @param txtTotal    JTextField donde se mostrará el resultado
     */
    public static void configurarCalculoAutomatico(JTextField txtPrecio, JTextField txtCantidad, JTextField txtTotal) {
        DocumentListener listener = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { Utilidades.calcularTotal(txtPrecio, txtCantidad, txtTotal); }
            @Override
            public void removeUpdate(DocumentEvent e) { Utilidades.calcularTotal(txtPrecio, txtCantidad, txtTotal); }
            @Override
            public void changedUpdate(DocumentEvent e) { Utilidades.calcularTotal(txtPrecio, txtCantidad, txtTotal); }
        };

        txtPrecio.getDocument().addDocumentListener(listener);
        txtCantidad.getDocument().addDocumentListener(listener);
    }
    
}

