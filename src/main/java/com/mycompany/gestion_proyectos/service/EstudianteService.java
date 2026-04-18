package com.mycompany.gestion_proyectos.service;

import com.mycompany.gestion_proyectos.config.JPAUtil;
import com.mycompany.gestion_proyectos.modelo.Estudiante;
import jakarta.persistence.EntityManager;
import java.util.List;

public class EstudianteService {

    public void crear(Estudiante estudiante) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(estudiante);
            em.getTransaction().commit();
        }
    }

    public List<Estudiante> listarTodos() {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT e FROM Estudiante e", Estudiante.class).getResultList();
        }
    }

    public Estudiante buscarPorId(Long id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.find(Estudiante.class, id);
        }
    }

    public void eliminar(Long id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            Estudiante estudiante = em.find(Estudiante.class, id);
            if (estudiante != null) {
                em.remove(estudiante);
            }
            em.getTransaction().commit();
        }
    }
}