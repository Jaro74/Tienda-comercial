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
import com.mycompany.tiendacomercial.logica.Producto;
import com.mycompany.tiendacomercial.logica.Proveedor;
import com.mycompany.tiendacomercial.persistencia.exceptions.NonexistentEntityException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author emili
 */
public class ProveedorJpaController implements Serializable {

    public ProveedorJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;
    
    public ProveedorJpaController(){
        emf = Persistence.createEntityManagerFactory("loginPU");
    }
    

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Proveedor proveedor) {
        if (proveedor.getListaProductos() == null) {
            proveedor.setListaProductos(new ArrayList<Producto>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            List<Producto> attachedListaProductos = new ArrayList<Producto>();
            for (Producto listaProductosProductoToAttach : proveedor.getListaProductos()) {
                listaProductosProductoToAttach = em.getReference(listaProductosProductoToAttach.getClass(), listaProductosProductoToAttach.getIdProducto());
                attachedListaProductos.add(listaProductosProductoToAttach);
            }
            proveedor.setListaProductos(attachedListaProductos);
            em.persist(proveedor);
            for (Producto listaProductosProducto : proveedor.getListaProductos()) {
                Proveedor oldUnProveedorOfListaProductosProducto = listaProductosProducto.getUnProveedor();
                listaProductosProducto.setUnProveedor(proveedor);
                listaProductosProducto = em.merge(listaProductosProducto);
                if (oldUnProveedorOfListaProductosProducto != null) {
                    oldUnProveedorOfListaProductosProducto.getListaProductos().remove(listaProductosProducto);
                    oldUnProveedorOfListaProductosProducto = em.merge(oldUnProveedorOfListaProductosProducto);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Proveedor proveedor) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Proveedor persistentProveedor = em.find(Proveedor.class, proveedor.getIdProveedor());
            List<Producto> listaProductosOld = persistentProveedor.getListaProductos();
            List<Producto> listaProductosNew = proveedor.getListaProductos();
            List<Producto> attachedListaProductosNew = new ArrayList<Producto>();
            for (Producto listaProductosNewProductoToAttach : listaProductosNew) {
                listaProductosNewProductoToAttach = em.getReference(listaProductosNewProductoToAttach.getClass(), listaProductosNewProductoToAttach.getIdProducto());
                attachedListaProductosNew.add(listaProductosNewProductoToAttach);
            }
            listaProductosNew = attachedListaProductosNew;
            proveedor.setListaProductos(listaProductosNew);
            proveedor = em.merge(proveedor);
            for (Producto listaProductosOldProducto : listaProductosOld) {
                if (!listaProductosNew.contains(listaProductosOldProducto)) {
                    listaProductosOldProducto.setUnProveedor(null);
                    listaProductosOldProducto = em.merge(listaProductosOldProducto);
                }
            }
            for (Producto listaProductosNewProducto : listaProductosNew) {
                if (!listaProductosOld.contains(listaProductosNewProducto)) {
                    Proveedor oldUnProveedorOfListaProductosNewProducto = listaProductosNewProducto.getUnProveedor();
                    listaProductosNewProducto.setUnProveedor(proveedor);
                    listaProductosNewProducto = em.merge(listaProductosNewProducto);
                    if (oldUnProveedorOfListaProductosNewProducto != null && !oldUnProveedorOfListaProductosNewProducto.equals(proveedor)) {
                        oldUnProveedorOfListaProductosNewProducto.getListaProductos().remove(listaProductosNewProducto);
                        oldUnProveedorOfListaProductosNewProducto = em.merge(oldUnProveedorOfListaProductosNewProducto);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = proveedor.getIdProveedor();
                if (findProveedor(id) == null) {
                    throw new NonexistentEntityException("The proveedor with id " + id + " no longer exists.");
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
            Proveedor proveedor;
            try {
                proveedor = em.getReference(Proveedor.class, id);
                proveedor.getIdProveedor();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The proveedor with id " + id + " no longer exists.", enfe);
            }
            List<Producto> listaProductos = proveedor.getListaProductos();
            for (Producto listaProductosProducto : listaProductos) {
                listaProductosProducto.setUnProveedor(null);
                listaProductosProducto = em.merge(listaProductosProducto);
            }
            em.remove(proveedor);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Proveedor> findProveedorEntities() {
        return findProveedorEntities(true, -1, -1);
    }

    public List<Proveedor> findProveedorEntities(int maxResults, int firstResult) {
        return findProveedorEntities(false, maxResults, firstResult);
    }

    private List<Proveedor> findProveedorEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Proveedor.class));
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

    public Proveedor findProveedor(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Proveedor.class, id);
        } finally {
            em.close();
        }
    }

    public int getProveedorCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Proveedor> rt = cq.from(Proveedor.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
