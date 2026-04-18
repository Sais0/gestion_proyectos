package com.mycompany.gestion_proyectos.service;

import com.mycompany.gestion_proyectos.config.JPAUtil;
import com.mycompany.gestion_proyectos.modelo.Docente;
import jakarta.persistence.EntityManager;
import java.util.List;

public class DocenteService {

    public void crear(Docente docente) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(docente);
            em.getTransaction().commit();
        }
    }

    public List<Docente> listarTodos() {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT d FROM Docente d", Docente.class).getResultList();
        }
    }

    public Docente buscarPorId(Long id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.find(Docente.class, id);
        }
    }

    public void eliminar(Long id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            Docente docente = em.find(Docente.class, id);
            if (docente != null) {
                em.remove(docente);
            }
            em.getTransaction().commit();
        }
    }
}