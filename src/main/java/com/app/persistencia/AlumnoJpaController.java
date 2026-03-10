package com.app.persistencia;

import java.io.Serializable;
import java.util.List;

import org.hibernate.query.Query;

import com.app.errors.NonexistentEntityException;
import com.app.model.Alumno;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class AlumnoJpaController implements Serializable {
  public AlumnoJpaController(EntityManagerFactory emf) {
    this.emf = emf;
  }

  private EntityManagerFactory emf = null;

  public AlumnoJpaController() {
    emf = Persistence.createEntityManagerFactory("educentroPU");
  }

  public EntityManager getEntityManager() {
    return emf.createEntityManager();
  }

  public void create(Alumno alumno) {
    EntityManager em = null;
    try {
      em = getEntityManager();
      em.getTransaction().begin();
      em.persist(alumno);
      em.getTransaction().commit();
    } finally {
      if (em != null) {
        em.close();
      }
    }
  }

  public void edit(Alumno alumno) throws NonexistentEntityException, Exception {
    EntityManager em = null;
    try {
      em = getEntityManager();
      em.getTransaction().begin();
      alumno = em.merge(alumno);
      em.getTransaction().commit();
    } catch (Exception ex) {
      String msg = ex.getLocalizedMessage();
      if (msg == null || msg.length() == 0) {
        Long id = alumno.getId();
        if (findAlumno(id) == null) {
          throw new NonexistentEntityException("The Alumno with id " + id + " no longer exists.");
        }
      }
      throw ex;
    } finally {
      if (em != null) {
        em.close();
      }
    }
  }

  public void destroy(Long id) throws NonexistentEntityException {
    EntityManager em = null;
    try {
      em = getEntityManager();
      em.getTransaction().begin();
      Alumno alumno;
      try {
        alumno = em.getReference(Alumno.class, id);
        alumno.getId();
      } catch (EntityNotFoundException enfe) {
        throw new NonexistentEntityException("The Alumno with id " + id + " no longer exists.");
      }
      em.remove(alumno);
      em.getTransaction().commit();
    } finally {
      if (em != null) {
        em.close();
      }
    }
  }

  public Alumno findAlumno(Long id) {
    EntityManager em = getEntityManager();
    try {
      return em.find(Alumno.class, id);
    } finally {
      em.close();
    }
  }

  public List<Alumno> findAlumnoEntities() {
    return findAlumnoEntities(true, -1, -1);
  }

  public List<Alumno> findAlumnoEntities(int maxResults, int firstResult) {
    return findAlumnoEntities(false, maxResults, firstResult);
  }

  private List<Alumno> findAlumnoEntities(boolean all, int maxResults, int firstResult) {
    EntityManager em = getEntityManager();
    try {
      CriteriaQuery<Alumno> cq = em.getCriteriaBuilder().createQuery(Alumno.class);
      cq.select(cq.from(Alumno.class));
      Query q = (Query) em.createQuery(cq);
      if (!all) {
        q.setMaxResults(maxResults);
        q.setFirstResult(firstResult);
      }
      return q.getResultList();
    } finally {
      em.close();
    }
  }

  public int getAlumnoCount() {
    EntityManager em = getEntityManager();
    try {
      CriteriaQuery<Long> cq = em.getCriteriaBuilder().createQuery(Long.class);
      Root<Alumno> rt = cq.from(Alumno.class);
      cq.select(em.getCriteriaBuilder().count(rt));
      return em.createQuery(cq).getSingleResult().intValue();
    } finally {
      em.close();
    }
  }
}
