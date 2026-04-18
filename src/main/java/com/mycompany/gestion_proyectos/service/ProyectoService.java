package com.mycompany.gestion_proyectos.service;

import com.mycompany.gestion_proyectos.config.JPAUtil;
import com.mycompany.gestion_proyectos.modelo.Docente;
import com.mycompany.gestion_proyectos.modelo.Proyecto;
import jakarta.persistence.EntityManager;
import java.util.List;

public class ProyectoService {

    public void crear(Proyecto proyecto) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            
            // Relacionar el docente real de la base de datos con este proyecto
            if (proyecto.getDocente() != null && proyecto.getDocente().getIdDocente() != null) {
                Docente docenteReal = em.find(Docente.class, proyecto.getDocente().getIdDocente());
                proyecto.setDocente(docenteReal);
            }
            
            em.persist(proyecto);
            em.getTransaction().commit();
        }
    }

    public List<Proyecto> listarTodos() {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT p FROM Proyecto p", Proyecto.class).getResultList();
        }
    }

    public Proyecto buscarPorId(Long id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.find(Proyecto.class, id);
        }
    }

    public void eliminar(Long id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            Proyecto proyecto = em.find(Proyecto.class, id);
            if (proyecto != null) {
                em.remove(proyecto);
            }
            em.getTransaction().commit();
        }
    }
}