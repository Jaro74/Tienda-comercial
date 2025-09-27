/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.persistencia;

import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.mycompany.tiendacomercial.logica.Proveedor;
import com.mycompany.tiendacomercial.logica.DetalleTransaccion;
import com.mycompany.tiendacomercial.logica.Producto;
import com.mycompany.tiendacomercial.persistencia.exceptions.NonexistentEntityException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author emili
 */
public class ProductoJpaController implements Serializable {

    public ProductoJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;
    
    public ProductoJpaController(){
        emf = Persistence.createEntityManagerFactory("loginPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Producto producto) {
        if (producto.getListaDetalleTrans() == null) {
            producto.setListaDetalleTrans(new ArrayList<DetalleTransaccion>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Proveedor unProveedor = producto.getUnProveedor();
            if (unProveedor != null) {
                unProveedor = em.getReference(unProveedor.getClass(), unProveedor.getIdProveedor());
                producto.setUnProveedor(unProveedor);
            }
            List<DetalleTransaccion> attachedListaDetalleTrans = new ArrayList<DetalleTransaccion>();
            for (DetalleTransaccion listaDetalleTransDetalleTransaccionToAttach : producto.getListaDetalleTrans()) {
                listaDetalleTransDetalleTransaccionToAttach = em.getReference(listaDetalleTransDetalleTransaccionToAttach.getClass(), listaDetalleTransDetalleTransaccionToAttach.getIdDetalle());
                attachedListaDetalleTrans.add(listaDetalleTransDetalleTransaccionToAttach);
            }
            producto.setListaDetalleTrans(attachedListaDetalleTrans);
            em.persist(producto);
            if (unProveedor != null) {
                unProveedor.getListaProductos().add(producto);
                unProveedor = em.merge(unProveedor);
            }
            for (DetalleTransaccion listaDetalleTransDetalleTransaccion : producto.getListaDetalleTrans()) {
                Producto oldUnProductoOfListaDetalleTransDetalleTransaccion = listaDetalleTransDetalleTransaccion.getUnProducto();
                listaDetalleTransDetalleTransaccion.setUnProducto(producto);
                listaDetalleTransDetalleTransaccion = em.merge(listaDetalleTransDetalleTransaccion);
                if (oldUnProductoOfListaDetalleTransDetalleTransaccion != null) {
                    oldUnProductoOfListaDetalleTransDetalleTransaccion.getListaDetalleTrans().remove(listaDetalleTransDetalleTransaccion);
                    oldUnProductoOfListaDetalleTransDetalleTransaccion = em.merge(oldUnProductoOfListaDetalleTransDetalleTransaccion);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Producto producto) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Producto persistentProducto = em.find(Producto.class, producto.getIdProducto());
            Proveedor unProveedorOld = persistentProducto.getUnProveedor();
            Proveedor unProveedorNew = producto.getUnProveedor();
            List<DetalleTransaccion> listaDetalleTransOld = persistentProducto.getListaDetalleTrans();
            List<DetalleTransaccion> listaDetalleTransNew = producto.getListaDetalleTrans();
            if (unProveedorNew != null) {
                unProveedorNew = em.getReference(unProveedorNew.getClass(), unProveedorNew.getIdProveedor());
                producto.setUnProveedor(unProveedorNew);
            }
            List<DetalleTransaccion> attachedListaDetalleTransNew = new ArrayList<DetalleTransaccion>();
            for (DetalleTransaccion listaDetalleTransNewDetalleTransaccionToAttach : listaDetalleTransNew) {
                listaDetalleTransNewDetalleTransaccionToAttach = em.getReference(listaDetalleTransNewDetalleTransaccionToAttach.getClass(), listaDetalleTransNewDetalleTransaccionToAttach.getIdDetalle());
                attachedListaDetalleTransNew.add(listaDetalleTransNewDetalleTransaccionToAttach);
            }
            listaDetalleTransNew = attachedListaDetalleTransNew;
            producto.setListaDetalleTrans(listaDetalleTransNew);
            producto = em.merge(producto);
            if (unProveedorOld != null && !unProveedorOld.equals(unProveedorNew)) {
                unProveedorOld.getListaProductos().remove(producto);
                unProveedorOld = em.merge(unProveedorOld);
            }
            if (unProveedorNew != null && !unProveedorNew.equals(unProveedorOld)) {
                unProveedorNew.getListaProductos().add(producto);
                unProveedorNew = em.merge(unProveedorNew);
            }
            for (DetalleTransaccion listaDetalleTransOldDetalleTransaccion : listaDetalleTransOld) {
                if (!listaDetalleTransNew.contains(listaDetalleTransOldDetalleTransaccion)) {
                    listaDetalleTransOldDetalleTransaccion.setUnProducto(null);
                    listaDetalleTransOldDetalleTransaccion = em.merge(listaDetalleTransOldDetalleTransaccion);
                }
            }
            for (DetalleTransaccion listaDetalleTransNewDetalleTransaccion : listaDetalleTransNew) {
                if (!listaDetalleTransOld.contains(listaDetalleTransNewDetalleTransaccion)) {
                    Producto oldUnProductoOfListaDetalleTransNewDetalleTransaccion = listaDetalleTransNewDetalleTransaccion.getUnProducto();
                    listaDetalleTransNewDetalleTransaccion.setUnProducto(producto);
                    listaDetalleTransNewDetalleTransaccion = em.merge(listaDetalleTransNewDetalleTransaccion);
                    if (oldUnProductoOfListaDetalleTransNewDetalleTransaccion != null && !oldUnProductoOfListaDetalleTransNewDetalleTransaccion.equals(producto)) {
                        oldUnProductoOfListaDetalleTransNewDetalleTransaccion.getListaDetalleTrans().remove(listaDetalleTransNewDetalleTransaccion);
                        oldUnProductoOfListaDetalleTransNewDetalleTransaccion = em.merge(oldUnProductoOfListaDetalleTransNewDetalleTransaccion);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = producto.getIdProducto();
                if (findProducto(id) == null) {
                    throw new NonexistentEntityException("The producto with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(int id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Producto producto;
            try {
                producto = em.getReference(Producto.class, id);
                producto.getIdProducto();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The producto with id " + id + " no longer exists.", enfe);
            }
            Proveedor unProveedor = producto.getUnProveedor();
            if (unProveedor != null) {
                unProveedor.getListaProductos().remove(producto);
                unProveedor = em.merge(unProveedor);
            }
            List<DetalleTransaccion> listaDetalleTrans = producto.getListaDetalleTrans();
            for (DetalleTransaccion listaDetalleTransDetalleTransaccion : listaDetalleTrans) {
                listaDetalleTransDetalleTransaccion.setUnProducto(null);
                listaDetalleTransDetalleTransaccion = em.merge(listaDetalleTransDetalleTransaccion);
            }
            em.remove(producto);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Producto> findProductoEntities() {
        return findProductoEntities(true, -1, -1);
    }

    public List<Producto> findProductoEntities(int maxResults, int firstResult) {
        return findProductoEntities(false, maxResults, firstResult);
    }

    private List<Producto> findProductoEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Producto.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Producto findProducto(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Producto.class, id);
        } finally {
            em.close();
        }
    }

    public int getProductoCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Producto> rt = cq.from(Producto.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
    public List<Producto> buscarPorNombreProductoFlexible(String entrada) {
        EntityManager em = getEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Producto> cq = cb.createQuery(Producto.class);
        Root<Producto> producto = cq.from(Producto.class);

        String texto = "%" + entrada.toLowerCase() + "%";
        Predicate nombreLike = cb.like(cb.lower(producto.get("nombre")), texto);

        cq.select(producto).where(nombreLike);

        List<Producto> resultados = em.createQuery(cq).getResultList();
        em.close();
        return resultados;
    }
    
    //Este método busca el producto por ID, resta la cantidad vendida y actualiza el stock.
    public void actualizarStock(int idProducto, int cantidadVendida) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Producto producto = em.find(Producto.class, idProducto);
            if (producto != null) {
                int nuevoStock = producto.getStock() - cantidadVendida;
                producto.setStock(nuevoStock);
                em.merge(producto);
            }
            em.getTransaction().commit();
        } finally {
            if (em.isOpen()) {
                em.close();
            }
        }
    }
    
}
