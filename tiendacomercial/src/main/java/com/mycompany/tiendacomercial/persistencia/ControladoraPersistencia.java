/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.persistencia;

import com.mycompany.tiendacomercial.logica.Cliente;
import com.mycompany.tiendacomercial.logica.DetalleTransaccion;
import com.mycompany.tiendacomercial.logica.Producto;
import com.mycompany.tiendacomercial.logica.Proveedor;
import com.mycompany.tiendacomercial.logica.Rol;
import com.mycompany.tiendacomercial.logica.Transaccion;
import com.mycompany.tiendacomercial.logica.Usuario;

import com.mycompany.tiendacomercial.persistencia.exceptions.NonexistentEntityException;
import java.util.List;

/**
 *
 * @author emili
 */
public class ControladoraPersistencia {
    
    //crear instancias para tener accesos a los CRUD
    //UsuarioJpaController usuJpa = new UsuarioJpaController();
    UsuarioJpaController usuJpa = new UsuarioJpaController();
    RolJpaController rolJpa = new RolJpaController();
    ProveedorJpaController proveJpa = new ProveedorJpaController();
    ClienteJpaController clienJpa = new ClienteJpaController();
    ProductoJpaController producJpa = new ProductoJpaController();
    DetalleTransaccionJpaController detalleJpa = new DetalleTransaccionJpaController();
    
    TransaccionJpaController transJpa = new TransaccionJpaController ();

    public List<Usuario> traerUsuario() {
        List<Usuario> listaUsuario = usuJpa.findUsuarioEntities();
        return listaUsuario;
    }

    public List<Usuario> traerUsuarios() {
        List<Usuario> listaUsuario = usuJpa.findUsuarioEntities();
        return listaUsuario;
    }

    public void borrarUsuario(int id_usuario) {
        try {
            usuJpa.destroy(id_usuario);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        
        
        
        
        
        
    }

    public List<Rol> traerRoles() {
        return rolJpa.findRolEntities();
    }

    public void crearUsuario(Usuario usu) {
        try {
            usuJpa.create(usu);
        } catch (Exception ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void editarUsuario(Usuario usu) {
        try {
            usuJpa.edit(usu);
        } catch (Exception ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public Usuario traerUsuario(int id_usuario) {
        return usuJpa.findUsuario(id_usuario);
    }
    
    public Proveedor traerProveedor(int id_proveedor) {
        return proveJpa.findProveedor(id_proveedor);
        
    }

    public List<Proveedor> traerProveedor() {
        List<Proveedor> listaProveedor = proveJpa.findProveedorEntities();
        return listaProveedor;
    }

    public void borrarProveedor(int id_proveedor) {
        try {
            proveJpa.destroy(id_proveedor);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }

    public void editarProveedor(Proveedor prove) {
        try{
            proveJpa.edit(prove);
        } catch (Exception ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }

    public void borrarCliente(int id_cliente) {
        try {
            clienJpa.destroy(id_cliente);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }

    public void editarCliente(Cliente clien) {
        try {
            clienJpa.edit(clien);
        } catch (Exception ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }

    public List<Cliente> traerCliente() {
        List <Cliente> listaCliente = clienJpa.findClienteEntities();
        return listaCliente;
    }
    
    public Cliente traerCliente(int id_cliente) {
        return clienJpa.findCliente(id_cliente);
        
        
    }
    // ver si funciona
    public List<Cliente> buscarPorNombreOApellidosFlexible(String entrada) {
        List <Cliente> listaCliente = clienJpa.buscarPorNombreOApellidosFlexible(entrada);
        return listaCliente;
    }

    public List<Producto> traerProducto() {
        return producJpa.findProductoEntities();
    }

    public List<Producto> buscarPorNombreProductoFlexible(String entrada) {
        List <Producto> listaProducto = producJpa.buscarPorNombreProductoFlexible(entrada);
        return listaProducto;
    }

    public void borrarProducto(int id_producto) {
        try {
            producJpa.destroy(id_producto);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public List<Proveedor> traerProveedores() {
        return proveJpa.findProveedorEntities();
    }

    public void editarProducto(Producto produc) {
        try {
            producJpa.edit(produc);
        } catch (Exception ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public Producto traerProducto(int id_producto) {
        return producJpa.findProducto(id_producto);
    }

    public void crearProducto(Producto produc) {
        producJpa.create(produc);
        
    }

    public void crearProveedor(Proveedor prove) {
        proveJpa.create(prove);
        
    }

    public void crearCliente(Cliente clien) {
        clienJpa.create(clien);
        
    }

    
    
    //Aquí se recorre cada producto vendido y se actualiza su stock antes de guardar la venta.
    
    public void procesarVenta(Transaccion trans) {
        for (DetalleTransaccion detalle : trans.getDetalles()) {
            Producto producto = detalle.getUnProducto();
            int cantidad = detalle.getCantidad();
            producJpa.actualizarStock(producto.getIdProducto(), cantidad);
        }

        transJpa.create(trans); // Guarda la venta
    }

    public List<Transaccion> traerTransaccion() {
        List <Transaccion> listaTransaccion = transJpa.findTransaccionEntities();
        return listaTransaccion;
    }

    public List<Transaccion> buscarPorNombreTransaccionFlexible(String entrada) {
        List <Transaccion> listaTransaccion = transJpa.buscarPorNombreTransaccionFlexible (entrada);
        return listaTransaccion;
    }

    public List<DetalleTransaccion> traerDetalleTransaccion() {
        List <DetalleTransaccion> listaDetalleTrans = detalleJpa.findDetalleTransaccionEntities();
        return listaDetalleTrans;
    }

    public void borrarTransaccion(int id_transaccion) {
        try {
            transJpa.destroy(id_transaccion);
        } catch (NonexistentEntityException ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public List<Cliente> traerClientes() {
        List <Cliente> listaClientes = clienJpa.findClienteEntities();
        return listaClientes;
    }

    public Cliente traerClientePedido(int nombreCliente) {
        return clienJpa.findCliente(nombreCliente);
    }

    public List<Producto> traerProductos() {
        List <Producto> listaProductos = producJpa.findProductoEntities();
        return listaProductos;
    }

    public void crearAltaPedido(Transaccion Trans) {
        transJpa.create(Trans);
        
    }

    public void editardetalleTransaccion(DetalleTransaccion detalleTrans) {
        try {
            detalleJpa.edit(detalleTrans);
        } catch (Exception ex) {
            System.getLogger(ControladoraPersistencia.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }


    
    
}
