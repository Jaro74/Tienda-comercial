/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.persistencia;

import com.mycompany.tiendacomercial.logica.DireccionFisica;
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
public class DireccionFisicaJpaController implements Serializable {

    public DireccionFisicaJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;
    
    public DireccionFisicaJpaController(){
        emf = Persistence.createEntityManagerFactory("loginPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(DireccionFisica direccionFisica) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(direccionFisica);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(DireccionFisica direccionFisica) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            direccionFisica = em.merge(direccionFisica);
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = direccionFisica.getIdDirecFisica();
                if (findDireccionFisica(id) == null) {
                    throw new NonexistentEntityException("The direccionFisica with id " + id + " no longer exists.");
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
            DireccionFisica direccionFisica;
            try {
                direccionFisica = em.getReference(DireccionFisica.class, id);
                direccionFisica.getIdDirecFisica();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The direccionFisica with id " + id + " no longer exists.", enfe);
            }
            em.remove(direccionFisica);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<DireccionFisica> findDireccionFisicaEntities() {
        return findDireccionFisicaEntities(true, -1, -1);
    }

    public List<DireccionFisica> findDireccionFisicaEntities(int maxResults, int firstResult) {
        return findDireccionFisicaEntities(false, maxResults, firstResult);
    }

    private List<DireccionFisica> findDireccionFisicaEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(DireccionFisica.class));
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

    public DireccionFisica findDireccionFisica(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(DireccionFisica.class, id);
        } finally {
            em.close();
        }
    }

    public int getDireccionFisicaCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<DireccionFisica> rt = cq.from(DireccionFisica.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
