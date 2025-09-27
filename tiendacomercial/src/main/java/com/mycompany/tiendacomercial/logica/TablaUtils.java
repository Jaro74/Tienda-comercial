/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.logica;

import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author emili
 */
/*
Creo esta clase para utlizarla con interfaz TablaCargar. Tengo que implementar en cada clase la interfaz
y luego quietar la tabla cargar que se repite (codigo duplicado) e implementar esta clase,se podria implementar
no se muy bien como implementarlo

*/
public class TablaUtils {
    public static <T extends TablaCargar> void cargarTablaGenerica(List<T> lista, JTable tabla) {
        DefaultTableModel modeloTabla = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        if (lista != null && !lista.isEmpty()) {
            modeloTabla.setColumnIdentifiers(lista.get(0).obtenerTitulosColumnas());

            for (T elemento : lista) {
                modeloTabla.addRow(elemento.obtenerDatosFila());
            }
        }

        tabla.setModel(modeloTabla);
        
        // Activar ordenamiento por columnas
        tabla.setAutoCreateRowSorter(true);
    }
    
  
}

