/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendacomercial.persistencia;

import com.mycompany.tiendacomercial.logica.Cliente;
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
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author emili
 */
public class ClienteJpaController implements Serializable {

    public ClienteJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;
    
    public ClienteJpaController(){
        emf = Persistence.createEntityManagerFactory("loginPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Cliente cliente) {
        if (cliente.getListaTransaccion() == null) {
            cliente.setListaTransaccion(new ArrayList<Transaccion>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            List<Transaccion> attachedListaTransaccion = new ArrayList<Transaccion>();
            for (Transaccion listaTransaccionTransaccionToAttach : cliente.getListaTransaccion()) {
                listaTransaccionTransaccionToAttach = em.getReference(listaTransaccionTransaccionToAttach.getClass(), listaTransaccionTransaccionToAttach.getIdTrans());
                attachedListaTransaccion.add(listaTransaccionTransaccionToAttach);
            }
            cliente.setListaTransaccion(attachedListaTransaccion);
            em.persist(cliente);
            for (Transaccion listaTransaccionTransaccion : cliente.getListaTransaccion()) {
                Cliente oldUnClienteOfListaTransaccionTransaccion = listaTransaccionTransaccion.getUnCliente();
                listaTransaccionTransaccion.setUnCliente(cliente);
                listaTransaccionTransaccion = em.merge(listaTransaccionTransaccion);
                if (oldUnClienteOfListaTransaccionTransaccion != null) {
                    oldUnClienteOfListaTransaccionTransaccion.getListaTransaccion().remove(listaTransaccionTransaccion);
                    oldUnClienteOfListaTransaccionTransaccion = em.merge(oldUnClienteOfListaTransaccionTransaccion);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Cliente cliente) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Cliente persistentCliente = em.find(Cliente.class, cliente.getIdCliente());
            List<Transaccion> listaTransaccionOld = persistentCliente.getListaTransaccion();
            List<Transaccion> listaTransaccionNew = cliente.getListaTransaccion();
            List<Transaccion> attachedListaTransaccionNew = new ArrayList<Transaccion>();
            for (Transaccion listaTransaccionNewTransaccionToAttach : listaTransaccionNew) {
                listaTransaccionNewTransaccionToAttach = em.getReference(listaTransaccionNewTransaccionToAttach.getClass(), listaTransaccionNewTransaccionToAttach.getIdTrans());
                attachedListaTransaccionNew.add(listaTransaccionNewTransaccionToAttach);
            }
            listaTransaccionNew = attachedListaTransaccionNew;
            cliente.setListaTransaccion(listaTransaccionNew);
            cliente = em.merge(cliente);
            for (Transaccion listaTransaccionOldTransaccion : listaTransaccionOld) {
                if (!listaTransaccionNew.contains(listaTransaccionOldTransaccion)) {
                    listaTransaccionOldTransaccion.setUnCliente(null);
                    listaTransaccionOldTransaccion = em.merge(listaTransaccionOldTransaccion);
                }
            }
            for (Transaccion listaTransaccionNewTransaccion : listaTransaccionNew) {
                if (!listaTransaccionOld.contains(listaTransaccionNewTransaccion)) {
                    Cliente oldUnClienteOfListaTransaccionNewTransaccion = listaTransaccionNewTransaccion.getUnCliente();
                    listaTransaccionNewTransaccion.setUnCliente(cliente);
                    listaTransaccionNewTransaccion = em.merge(listaTransaccionNewTransaccion);
                    if (oldUnClienteOfListaTransaccionNewTransaccion != null && !oldUnClienteOfListaTransaccionNewTransaccion.equals(cliente)) {
                        oldUnClienteOfListaTransaccionNewTransaccion.getListaTransaccion().remove(listaTransaccionNewTransaccion);
                        oldUnClienteOfListaTransaccionNewTransaccion = em.merge(oldUnClienteOfListaTransaccionNewTransaccion);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = cliente.getIdCliente();
                if (findCliente(id) == null) {
                    throw new NonexistentEntityException("The cliente with id " + id + " no longer exists.");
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
            Cliente cliente;
            try {
                cliente = em.getReference(Cliente.class, id);
                cliente.getIdCliente();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The cliente with id " + id + " no longer exists.", enfe);
            }
            List<Transaccion> listaTransaccion = cliente.getListaTransaccion();
            for (Transaccion listaTransaccionTransaccion : listaTransaccion) {
                listaTransaccionTransaccion.setUnCliente(null);
                listaTransaccionTransaccion = em.merge(listaTransaccionTransaccion);
            }
            em.remove(cliente);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Cliente> findClienteEntities() {
        return findClienteEntities(true, -1, -1);
    }

    public List<Cliente> findClienteEntities(int maxResults, int firstResult) {
        return findClienteEntities(false, maxResults, firstResult);
    }

    private List<Cliente> findClienteEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Cliente.class));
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

    public Cliente findCliente(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Cliente.class, id);
        } finally {
            em.close();
        }
    }

    public int getClienteCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Cliente> rt = cq.from(Cliente.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
      public List<Cliente> buscarPorTextoFlexible(String entrada) {
        EntityManager em = getEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Cliente> cq = cb.createQuery(Cliente.class);
        Root<Cliente> cliente = cq.from(Cliente.class);

        String patron = "%" + entrada.toLowerCase() + "%";

        Predicate nombreLike = cb.like(cb.lower(cliente.get("nombre")), patron);
        Predicate apellido1Like = cb.like(cb.lower(cliente.get("apellido1")), patron);
        Predicate apellido2Like = cb.like(cb.lower(cliente.get("apellido2")), patron);

        cq.select(cliente).where(cb.or(nombreLike, apellido1Like, apellido2Like));

        return em.createQuery(cq).getResultList();
    }
    
    /*
    Aplica LIKE con %entrada% para buscar coincidencias parciales
    Convierte todo a minúsculas para que la búsqueda no distinga mayúsculas
    Busca en los campos nombre, primerApellido y segundoApellido.
    */
    public List<Cliente> buscarPorNombreOApellidosFlexible(String entrada) {
        EntityManager em = getEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Cliente> cq = cb.createQuery(Cliente.class);
        Root<Cliente> cliente = cq.from(Cliente.class);

        String texto = "%" + entrada.toLowerCase() + "%";

        Predicate nombreLike = cb.like(cb.lower(cliente.get("nombre")), texto);
        Predicate apellido1Like = cb.like(cb.lower(cliente.get("primerApellido")), texto);
        Predicate apellido2Like = cb.like(cb.lower(cliente.get("segundoApellido")), texto);

        cq.select(cliente).where(cb.or(nombreLike, apellido1Like, apellido2Like));

        List<Cliente> resultados = em.createQuery(cq).getResultList();
        em.close();
        return resultados;
    }
    
}
