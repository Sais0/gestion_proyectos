package com.mycompany.gestion_proyectos.service;

import com.mycompany.gestion_proyectos.config.JPAUtil;
import com.mycompany.gestion_proyectos.modelo.Actividad;
import com.mycompany.gestion_proyectos.modelo.Proyecto;
import jakarta.persistence.EntityManager;
import java.util.List;

public class ActividadService {

    public void crear(Actividad actividad) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            
            // Relacionar el proyecto real de la base de datos con esta actividad
            if (actividad.getProyecto() != null && actividad.getProyecto().getIdProyecto() != null) {
                Proyecto proyectoReal = em.find(Proyecto.class, actividad.getProyecto().getIdProyecto());
                actividad.setProyecto(proyectoReal);
            }
            
            em.persist(actividad);
            em.getTransaction().commit();
        }
    }

    public List<Actividad> listarTodos() {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT a FROM Actividad a", Actividad.class).getResultList();
        }
    }

    public Actividad buscarPorId(Long id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.find(Actividad.class, id);
        }
    }

    public void eliminar(Long id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            Actividad actividad = em.find(Actividad.class, id);
            if (actividad != null) {
                em.remove(actividad);
            }
            em.getTransaction().commit();
        }
    }
}