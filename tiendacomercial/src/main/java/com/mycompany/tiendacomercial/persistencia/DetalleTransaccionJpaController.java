/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.persistencia;

import com.mycompany.tiendacomercial.logica.DetalleTransaccion;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.mycompany.tiendacomercial.logica.Transaccion;
import com.mycompany.tiendacomercial.persistencia.exceptions.NonexistentEntityException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

/**
 *
 * @author emili
 */
public class DetalleTransaccionJpaController implements Serializable {

    public DetalleTransaccionJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;
    
    public DetalleTransaccionJpaController(){
        emf = Persistence.createEntityManagerFactory("loginPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(DetalleTransaccion detalleTransaccion) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Transaccion unaTransaccion = detalleTransaccion.getUnaTransaccion();
            if (unaTransaccion != null) {
                unaTransaccion = em.getReference(unaTransaccion.getClass(), unaTransaccion.getIdTrans());
                detalleTransaccion.setUnaTransaccion(unaTransaccion);
            }
            em.persist(detalleTransaccion);
            if (unaTransaccion != null) {
                unaTransaccion.getDetalles().add(detalleTransaccion);
                unaTransaccion = em.merge(unaTransaccion);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(DetalleTransaccion detalleTransaccion) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            DetalleTransaccion persistentDetalleTransaccion = em.find(DetalleTransaccion.class, detalleTransaccion.getIdDetalle());
            Transaccion unaTransaccionOld = persistentDetalleTransaccion.getUnaTransaccion();
            Transaccion unaTransaccionNew = detalleTransaccion.getUnaTransaccion();
            if (unaTransaccionNew != null) {
                unaTransaccionNew = em.getReference(unaTransaccionNew.getClass(), unaTransaccionNew.getIdTrans());
                detalleTransaccion.setUnaTransaccion(unaTransaccionNew);
            }
            detalleTransaccion = em.merge(detalleTransaccion);
            if (unaTransaccionOld != null && !unaTransaccionOld.equals(unaTransaccionNew)) {
                unaTransaccionOld.getDetalles().remove(detalleTransaccion);
                unaTransaccionOld = em.merge(unaTransaccionOld);
            }
            if (unaTransaccionNew != null && !unaTransaccionNew.equals(unaTransaccionOld)) {
                unaTransaccionNew.getDetalles().add(detalleTransaccion);
                unaTransaccionNew = em.merge(unaTransaccionNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = detalleTransaccion.getIdDetalle();
                if (findDetalleTransaccion(id) == null) {
                    throw new NonexistentEntityException("The detalleTransaccion with id " + id + " no longer exists.");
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
            DetalleTransaccion detalleTransaccion;
            try {
                detalleTransaccion = em.getReference(DetalleTransaccion.class, id);
                detalleTransaccion.getIdDetalle();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The detalleTransaccion with id " + id + " no longer exists.", enfe);
            }
            Transaccion unaTransaccion = detalleTransaccion.getUnaTransaccion();
            if (unaTransaccion != null) {
                unaTransaccion.getDetalles().remove(detalleTransaccion);
                unaTransaccion = em.merge(unaTransaccion);
            }
            em.remove(detalleTransaccion);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<DetalleTransaccion> findDetalleTransaccionEntities() {
        return findDetalleTransaccionEntities(true, -1, -1);
    }

    public List<DetalleTransaccion> findDetalleTransaccionEntities(int maxResults, int firstResult) {
        return findDetalleTransaccionEntities(false, maxResults, firstResult);
    }

    private List<DetalleTransaccion> findDetalleTransaccionEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(DetalleTransaccion.class));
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

    public DetalleTransaccion findDetalleTransaccion(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(DetalleTransaccion.class, id);
        } finally {
            em.close();
        }
    }

    public int getDetalleTransaccionCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<DetalleTransaccion> rt = cq.from(DetalleTransaccion.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
