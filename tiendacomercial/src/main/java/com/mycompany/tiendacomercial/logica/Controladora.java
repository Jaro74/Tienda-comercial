/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.logica;

import com.mycompany.tiendacomercial.persistencia.ControladoraPersistencia;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author emili
 */
public class Controladora {
    
    ControladoraPersistencia controlPersis;
    
    public Controladora(){
        controlPersis = new ControladoraPersistencia();
    }

    public Usuario validarUsuario(String usuario, String contrasenia) {
        
        Usuario usr = null;
        List<Usuario> listaUsuarios = controlPersis.traerUsuario();
        for(Usuario uso: listaUsuarios){
            if(uso.getNombreUsuario().equals(usuario)){
                if(uso.getContrasenia().equals(contrasenia)){
                    usr = uso;
                    return usr;
                }else{
                    usr = null;
                    return null;
                }
            }
            else{
            usr = null;
                }
    }return usr;
       
    }   

    public List<Usuario> traerUsuario() {
        return controlPersis.traerUsuarios();
    }

    public void borrarUsuario(int id_usuario) {
        controlPersis.borrarUsuario(id_usuario);
    }

    public List<Rol> traerRoles() {
        return controlPersis.traerRoles();
    }

    public void crearUsuario(String usuario, String contra, String rolRecibido, String nombre, String primerApellido, String segundoApellido, String telefono, String email) {
        Usuario usu = new Usuario();
        usu.setNombreUsuario(usuario);
        usu.setContrasenia(contra);
        usu.setNombre(nombre);
        usu.setPrimerApellido(primerApellido);
        usu.setSegundoApellido(segundoApellido);
        usu.setTelefono(telefono);
        usu.setEmail(email);
        
        //tenemos un string tenemos que traer un objeto
        
        Rol rolEncontrado = new Rol();
        rolEncontrado = this.traerRol(rolRecibido);
        if (rolEncontrado != null){
            usu.setUnRol(rolEncontrado);
        }
        
        // como tenemos datos en la base de datos tenemos que crear un método para buscar el id anterior
        int id = this.buscarUltimaIdUsuarios();
        
        usu.setIdUsuario(id + 1); //sumarle uno para que no haya duplicado porque me gehera con el anterior 
        // poner en la base de datos primero a la persistencia 
        controlPersis.crearUsuario(usu);
    }
    // traer un metodo a parte para tener funciones mas atómicas
    private Rol traerRol(String rolRecibido) {
        List <Rol> listaRoles = controlPersis.traerRoles();
        
        for (Rol rol : listaRoles){
            if (rol.getNombre().equals(rolRecibido)){
                return rol;
            }
        
        }
        return null;
    }

    private int buscarUltimaIdUsuarios() {
        List <Usuario> listaUsuarios = this.traerUsuario();
        // buscamos la última posición con el size()-1
        Usuario usu = listaUsuarios.get(listaUsuarios.size()-1);
        //retornamos el id
        return usu.getIdUsuario();
    }

    public void editarUsuario(Usuario usu, String usuario, String contra, String rolRecibido, String nombre, String primerApellido, String segundoApellido, String telefono, String email) {
        usu.setNombreUsuario(usuario);
        usu.setContrasenia(contra);
        usu.setNombre(nombre);
        usu.setPrimerApellido(primerApellido);
        usu.setSegundoApellido(segundoApellido);
        usu.setTelefono(telefono);
        usu.setEmail(email);
        
        
        Rol rolEncontrado = new Rol();
        rolEncontrado = this.traerRol(rolRecibido);
        if (rolEncontrado != null){
            usu.setUnRol(rolEncontrado);   
        }
        controlPersis.editarUsuario(usu);
    }

    public Usuario traerUsuario(int id_usuario) {
        return controlPersis.traerUsuario(id_usuario);
    }
    
    public Proveedor traerProveedor(int id_proveedor) {
        return controlPersis.traerProveedor(id_proveedor);
    }

    public List<Proveedor> traerProveedor() {
        return controlPersis.traerProveedor();
    }

    public void borrarProveedor(int id_proveedor) {
        controlPersis.borrarProveedor(id_proveedor);
    }

    public void editarProveedor(String aliasProveedor, String nombre, String primerApellido, String segundoApellido, String telefono, String email, DireccionFisica direcFisica) {
        Proveedor prove = new Proveedor();
        prove.setAliasProveedor(aliasProveedor);
        prove.setNombre(nombre);
        prove.setPrimerApellido(primerApellido);
        prove.setSegundoApellido(segundoApellido);
        prove.setTelefono(telefono);
        prove.setEmail(email);
        prove.setDireccionFisica(direcFisica);
        
        controlPersis.editarProveedor(prove);
        
    }

    public void borrarCliente(int id_cliente) {
        controlPersis.borrarCliente(id_cliente);
    }

    public void editarCliente(String nombre, String primerApellido, String segundoApellido, String telefono, String email, DireccionFisica direcFisica, DireccionEnvio direcEnvio) {
        Cliente clien = new Cliente();
        clien.setNombre(nombre);
        clien.setPrimerApellido(primerApellido);
        clien.setSegundoApellido(segundoApellido);
        clien.setTelefono(telefono);
        clien.setEmail(email);
        clien.setDireccionFisica(direcFisica);
        clien.setDireccionFisica(direcFisica);
        
        controlPersis.editarCliente(clien);
    }

    public List<Cliente> traerCliente() {
        return controlPersis.traerCliente();
    }
    
    public Cliente traerCliente(int id_cliente) {
        return controlPersis.traerCliente(id_cliente);
    }

    public List<Cliente> buscarPorNombreOApellidosFlexible(String entrada) {
        return controlPersis.buscarPorNombreOApellidosFlexible(entrada);
    }

    public List<Producto> traerProducto() {
        return controlPersis.traerProducto();
    }

    public List<Producto> buscarPorNombreProductoFlexible(String entrada) {
        return controlPersis.buscarPorNombreProductoFlexible(entrada);
    }

    public void borrarProducto(int id_producto) {
        controlPersis.borrarProducto(id_producto);
    }
    
    private Proveedor traerProveedor(String proveedorRecibido) {
        List <Proveedor> listaProveedores = controlPersis.traerProveedores();
        
        for (Proveedor prove : listaProveedores){
            if (prove.getNombre().equals(proveedorRecibido)){
                return prove;
                
            }
        
        }
        return null;
    }

    public void editarProducto(Producto produc, String nombre, String descripcion, String proveedorRecibido, String precio, String stock) {
        produc.setNombre(nombre);
        produc.setDescripcion(descripcion);
        //transformar en string un float
        float precioFloat = Float.parseFloat(precio);
        produc.setPrecio(precioFloat);
        
        //transformar en string un int
        int stockInt = Integer.parseInt(stock);
        produc.setPrecio(stockInt);
        
        
        
        
        Proveedor proveEncontrado = new Proveedor ();
        proveEncontrado = this.traerProveedor(proveedorRecibido);
        
        if (proveEncontrado != null){
            produc.setUnProveedor(proveEncontrado);
        }
        controlPersis.editarProducto(produc);
        
    }
    
    public Producto traerProducto(int id_producto) {
        return controlPersis.traerProducto(id_producto);
    }

    public void crearProducto(String nombre, String descripcion, String proveedorRecibido, String precio, String stock) {
        Producto produc = new Producto();
        produc.setNombre(nombre);
        produc.setDescripcion(descripcion);
        
        float precioFloat = Float.parseFloat(precio);
        produc.setPrecio(precioFloat);
        
        //transformar en string un int
        int stockInt = Integer.parseInt(stock);
        produc.setPrecio(stockInt);
        
        Proveedor proveEncontrado = new Proveedor ();
        proveEncontrado = this.traerProveedor(proveedorRecibido);
        
        if (proveEncontrado != null){
            produc.setUnProveedor(proveEncontrado);
        }
        controlPersis.crearProducto(produc);
        
    }

    public void crearProveedor(String aliasProveedor, String nombre, String primerApellido, String segundoApellido, String telefono, String email, DireccionFisica direcFisica) {
        Proveedor prove = new Proveedor();
        
        prove.setAliasProveedor(aliasProveedor);
        prove.setNombre(nombre);
        prove.setPrimerApellido(primerApellido);
        prove.setSegundoApellido(segundoApellido);
        prove.setTelefono(telefono);
        prove.setEmail(email);
        prove.setDireccionFisica(direcFisica);
        
        controlPersis.crearProveedor(prove);
    }

    public void crearCliente(String nombre, String primerApellido, String segundoApellido, String telefono, String email, DireccionFisica direcFisica, DireccionEnvio direcEnvio) {
        Cliente clien = new Cliente ();
        
        clien.setNombre(nombre);
        clien.setPrimerApellido(primerApellido);
        clien.setSegundoApellido(segundoApellido);
        clien.setTelefono(telefono);
        clien.setEmail(email);
        clien.setDireccionFisica(direcFisica);
        clien.setDireccionEnvio(direcEnvio);
        
        controlPersis.crearCliente(clien);
    }

   

    

    public List<Transaccion> traerTransaccion() {
        return controlPersis.traerTransaccion();
    }

    public List<Transaccion> buscarPorNombreTransaccionFlexible(String entrada) {
        return controlPersis.buscarPorNombreTransaccionFlexible(entrada);
    }

    public List<Proveedor> traerProveedores() {
        return controlPersis.traerProveedores();
    }

    public List<DetalleTransaccion> traerDetalleTransaccion() {
        return controlPersis.traerDetalleTransaccion();
    }

    public void borrarTransaccion(int id_transaccion) {
        controlPersis.borrarTransaccion(id_transaccion);
    }

    public void crearTransaccion(String nombre, String primerApell, String segundoApell, String totalSinIva, String total, String detalles) {
        Transaccion trans = new Transaccion ();
        
        trans.getUnCliente();
    }

    public List<Cliente> traerClientes() {
        return controlPersis.traerClientes();
    }

    public Cliente traerClientePedido(int nombreCliente) {
        return controlPersis.traerClientePedido(nombreCliente);
    }

    public List<Producto> traerProductos() {
        return controlPersis.traerProductos();
    }

    /*public void crearAltaPedido(String nombreCliente, String producto, String cantidad, String precio, String stock) {
        DetalleTransaccion detalleTrans = new DetalleTransaccion();
        Transaccion trans = new Transaccion();
        
        int cantidadInt = Integer.parseInt(cantidad);
        detalleTrans.setCantidad(cantidadInt);
        
        Producto produc = new Producto ();
        float precioFloat = Float.parseFloat(precio);
        produc.setPrecio(precioFloat);
        
        //transformar en string un int
        int stockInt = Integer.parseInt(stock);
        produc.setPrecio(stockInt);
        
        Cliente nombreClienteEncontrado = new Cliente ();
        
        nombreClienteEncontrado = this.traerCliente(nombreCliente);
        
        if(nombreClienteEncontrado !=null){
            trans.setUnCliente(nombreClienteEncontrado);
                         
        }
        
        
        controlPersis.crearAltaPedido(detalleTrans);
        
        
        
        
    }*/
    
    /*public void crearAltaPedido(String nombreCliente, String nombreProducto, String cantidad, String precio, String stock) {
        // Buscar cliente
        Cliente cliente = this.traerCliente(nombreCliente);

        // Buscar producto (mejor que crearlo vacío)
        Producto producto = this.traerProducto(nombreProducto);

        // Crear la transacción
        Transaccion trans = new Transaccion();
        trans.setUnCliente(cliente);
        

        // Crear el detalle
        DetalleTransaccion detalle = new DetalleTransaccion();
        detalle.setCantidad(Integer.parseInt(cantidad));
        detalle.setUnProducto(producto);
        detalle.setPrecio(Float.parseFloat(precio));
        detalle.setTransaccion(trans); // Relación inversa

        // Añadir el detalle a la transacción
        List<DetalleTransaccion> detalles = new ArrayList<>();
        detalles.add(detalle);
        trans.setDetalles(detalles);

        // Guardar en persistencia
        controlPersis.crearAltaPedido(trans);
    }


        private Cliente traerCliente(String nombreCliente) {
            List <Cliente> listaClientes = controlPersis.traerClientes();

            for (Cliente clien : listaClientes){
                if (clien.getNombre().equals(nombreCliente)){
                    return clien;

                }

            }
            return null;

    }
        
        private Producto traerProducto(String nombreProducto) {
            List <Producto> listaProductos = controlPersis.traerProductos();

            for (Producto produc : listaProductos){
                if (produc.getNombre().equals(nombreProducto)){
                    return produc;

                }

            }
            return null;
}*/
    
    
    
    public void crearAltaPedido(Cliente cliente, Producto producto, int cantidad, float precio, int stock) {
        // Crear la transacción
        Transaccion trans = new Transaccion();
        trans.setUnCliente(cliente);

        // Crear el detalle
        DetalleTransaccion detalle = new DetalleTransaccion();
        detalle.setCantidad(cantidad);
        detalle.setPrecioUnitario(producto.getPrecio());
        detalle.setSubtotal(cantidad * producto.getPrecio());
        detalle.setUnProducto(producto);
        detalle.setUnaTransaccion(trans); // relación inversa

        // Añadir el detalle a la transacción
        List<DetalleTransaccion> detalles = new ArrayList<>();
        detalles.add(detalle);
        trans.setDetalles(detalles);

        // Guardar en persistencia
        controlPersis.crearAltaPedido(trans);
        
        // Actualizar stock del producto si procede
        producto.setStock(stock - cantidad);
        controlPersis.editarProducto(producto);
}

    public void editarDetalleTransaccion(DetalleTransaccion detalleTrans, Producto producto, String cantidad, String precio, String total, String stock) {
        /*/produc.setNombre(nombre);
        produc.setDescripcion(descripcion);
        //transformar en string un float
        float precioFloat = Float.parseFloat(precio);
        produc.setPrecio(precioFloat);
        
        //transformar en string un int
        int stockInt = Integer.parseInt(stock);
        produc.setPrecio(stockInt);*/
        int cantidadInt = Integer.parseInt(cantidad);
        detalleTrans.setCantidad(cantidadInt);
        float precioFloat = Float.parseFloat(precio);
        detalleTrans.setPrecioUnitario(precioFloat);
        int totalInt = Integer.parseInt(total);
        detalleTrans.setSubtotal(totalInt);
        int stockInt = Integer.parseInt(stock);
        detalleTrans.setUnProducto(producto);
        // Actualizar stock del producto si procede
        producto.setStock(stockInt - cantidadInt);
        controlPersis.editarProducto(producto);
        
        
        Producto producEncontrado = new Producto ();
        producEncontrado = this.traerProductoObjeto(producto);
        
        if (producEncontrado != null){
            detalleTrans.setUnProducto(producto);
        }
        
        controlPersis.editardetalleTransaccion(detalleTrans);
    }

    private Producto traerProductoObjeto(Producto producto) {
        List <Producto> listaProductos = controlPersis.traerProducto();
        
        for (Producto produc : listaProductos){
            if (produc.getNombre().equals(producto.getNombre())){
                return produc;
                
            }
        
        }
        return null;
    }

}

