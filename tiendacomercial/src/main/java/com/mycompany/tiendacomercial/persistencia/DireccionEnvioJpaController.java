/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.persistencia;

import com.mycompany.tiendacomercial.logica.DireccionEnvio;
import com.mycompany.tiendacomercial.persistencia.exceptions.NonexistentEntityException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.List;

/**
 *
 * @author emili
 */
public class DireccionEnvioJpaController implements Serializable {

    public DireccionEnvioJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;
    
    public DireccionEnvioJpaController(){
        emf = Persistence.createEntityManagerFactory("loginPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(DireccionEnvio direccionEnvio) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(direccionEnvio);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(DireccionEnvio direccionEnvio) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            direccionEnvio = em.merge(direccionEnvio);
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = direccionEnvio.getIdDirecEnvio();
                if (findDireccionEnvio(id) == null) {
                    throw new NonexistentEntityException("The direccionEnvio with id " + id + " no longer exists.");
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
            DireccionEnvio direccionEnvio;
            try {
                direccionEnvio = em.getReference(DireccionEnvio.class, id);
                direccionEnvio.getIdDirecEnvio();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The direccionEnvio with id " + id + " no longer exists.", enfe);
            }
            em.remove(direccionEnvio);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<DireccionEnvio> findDireccionEnvioEntities() {
        return findDireccionEnvioEntities(true, -1, -1);
    }

    public List<DireccionEnvio> findDireccionEnvioEntities(int maxResults, int firstResult) {
        return findDireccionEnvioEntities(false, maxResults, firstResult);
    }

    private List<DireccionEnvio> findDireccionEnvioEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(DireccionEnvio.class));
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

    public DireccionEnvio findDireccionEnvio(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(DireccionEnvio.class, id);
        } finally {
            em.close();
        }
    }

    public int getDireccionEnvioCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<DireccionEnvio> rt = cq.from(DireccionEnvio.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
