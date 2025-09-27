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
import com.mycompany.tiendacomercial.logica.DetalleTransaccion;
import com.mycompany.tiendacomercial.logica.Transaccion;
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
public class TransaccionJpaController implements Serializable {

    public TransaccionJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;
    public TransaccionJpaController(){
        emf = Persistence.createEntityManagerFactory("loginPU");
    }
    

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Transaccion transaccion) {
        if (transaccion.getDetalles() == null) {
            transaccion.setDetalles(new ArrayList<DetalleTransaccion>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            List<DetalleTransaccion> attachedDetalles = new ArrayList<DetalleTransaccion>();
            for (DetalleTransaccion detallesDetalleTransaccionToAttach : transaccion.getDetalles()) {
                detallesDetalleTransaccionToAttach = em.getReference(detallesDetalleTransaccionToAttach.getClass(), detallesDetalleTransaccionToAttach.getIdDetalle());
                attachedDetalles.add(detallesDetalleTransaccionToAttach);
            }
            transaccion.setDetalles(attachedDetalles);
            em.persist(transaccion);
            for (DetalleTransaccion detallesDetalleTransaccion : transaccion.getDetalles()) {
                Transaccion oldUnaTransaccionOfDetallesDetalleTransaccion = detallesDetalleTransaccion.getUnaTransaccion();
                detallesDetalleTransaccion.setUnaTransaccion(transaccion);
                detallesDetalleTransaccion = em.merge(detallesDetalleTransaccion);
                if (oldUnaTransaccionOfDetallesDetalleTransaccion != null) {
                    oldUnaTransaccionOfDetallesDetalleTransaccion.getDetalles().remove(detallesDetalleTransaccion);
                    oldUnaTransaccionOfDetallesDetalleTransaccion = em.merge(oldUnaTransaccionOfDetallesDetalleTransaccion);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Transaccion transaccion) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Transaccion persistentTransaccion = em.find(Transaccion.class, transaccion.getIdTrans());
            List<DetalleTransaccion> detallesOld = persistentTransaccion.getDetalles();
            List<DetalleTransaccion> detallesNew = transaccion.getDetalles();
            List<DetalleTransaccion> attachedDetallesNew = new ArrayList<DetalleTransaccion>();
            for (DetalleTransaccion detallesNewDetalleTransaccionToAttach : detallesNew) {
                detallesNewDetalleTransaccionToAttach = em.getReference(detallesNewDetalleTransaccionToAttach.getClass(), detallesNewDetalleTransaccionToAttach.getIdDetalle());
                attachedDetallesNew.add(detallesNewDetalleTransaccionToAttach);
            }
            detallesNew = attachedDetallesNew;
            transaccion.setDetalles(detallesNew);
            transaccion = em.merge(transaccion);
            for (DetalleTransaccion detallesOldDetalleTransaccion : detallesOld) {
                if (!detallesNew.contains(detallesOldDetalleTransaccion)) {
                    detallesOldDetalleTransaccion.setUnaTransaccion(null);
                    detallesOldDetalleTransaccion = em.merge(detallesOldDetalleTransaccion);
                }
            }
            for (DetalleTransaccion detallesNewDetalleTransaccion : detallesNew) {
                if (!detallesOld.contains(detallesNewDetalleTransaccion)) {
                    Transaccion oldUnaTransaccionOfDetallesNewDetalleTransaccion = detallesNewDetalleTransaccion.getUnaTransaccion();
                    detallesNewDetalleTransaccion.setUnaTransaccion(transaccion);
                    detallesNewDetalleTransaccion = em.merge(detallesNewDetalleTransaccion);
                    if (oldUnaTransaccionOfDetallesNewDetalleTransaccion != null && !oldUnaTransaccionOfDetallesNewDetalleTransaccion.equals(transaccion)) {
                        oldUnaTransaccionOfDetallesNewDetalleTransaccion.getDetalles().remove(detallesNewDetalleTransaccion);
                        oldUnaTransaccionOfDetallesNewDetalleTransaccion = em.merge(oldUnaTransaccionOfDetallesNewDetalleTransaccion);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = transaccion.getIdTrans();
                if (findTransaccion(id) == null) {
                    throw new NonexistentEntityException("The transaccion with id " + id + " no longer exists.");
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
            Transaccion transaccion;
            try {
                transaccion = em.getReference(Transaccion.class, id);
                transaccion.getIdTrans();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The transaccion with id " + id + " no longer exists.", enfe);
            }
            List<DetalleTransaccion> detalles = transaccion.getDetalles();
            for (DetalleTransaccion detallesDetalleTransaccion : detalles) {
                detallesDetalleTransaccion.setUnaTransaccion(null);
                detallesDetalleTransaccion = em.merge(detallesDetalleTransaccion);
            }
            em.remove(transaccion);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Transaccion> findTransaccionEntities() {
        return findTransaccionEntities(true, -1, -1);
    }

    public List<Transaccion> findTransaccionEntities(int maxResults, int firstResult) {
        return findTransaccionEntities(false, maxResults, firstResult);
    }

    private List<Transaccion> findTransaccionEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Transaccion.class));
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

    public Transaccion findTransaccion(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Transaccion.class, id);
        } finally {
            em.close();
        }
    }

    public int getTransaccionCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Transaccion> rt = cq.from(Transaccion.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    List<Transaccion> buscarPorNombreTransaccionFlexible(String entrada) {
        EntityManager em = getEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Transaccion> cq = cb.createQuery(Transaccion.class);
        Root<Transaccion> transaccion = cq.from(Transaccion.class);

        String texto = "%" + entrada.toLowerCase() + "%";
        Predicate nombreLike = cb.like(cb.lower(transaccion.get("nombre")), texto);

        cq.select(transaccion).where(nombreLike);

        List<Transaccion> resultados = em.createQuery(cq).getResultList();
        em.close();
        return resultados;
    }
}
    
    
    

