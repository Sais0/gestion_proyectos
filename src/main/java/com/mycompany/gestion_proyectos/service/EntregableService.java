package com.mycompany.gestion_proyectos.service;

import com.mycompany.gestion_proyectos.config.JPAUtil;
import com.mycompany.gestion_proyectos.modelo.Entregable;
import com.mycompany.gestion_proyectos.modelo.Actividad;
import com.mycompany.gestion_proyectos.modelo.Estudiante;
import jakarta.persistence.EntityManager;
import java.util.List;

public class EntregableService {

    public void crear(Entregable entregable) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            
            // Relacionar la Actividad
            if (entregable.getActividad() != null && entregable.getActividad().getIdActividad() != null) {
                Actividad act = em.find(Actividad.class, entregable.getActividad().getIdActividad());
                entregable.setActividad(act);
            }
            
            // Relacionar el Estudiante
            if (entregable.getEstudiante() != null && entregable.getEstudiante().getIdEstudiante() != null) {
                Estudiante est = em.find(Estudiante.class, entregable.getEstudiante().getIdEstudiante());
                entregable.setEstudiante(est);
            }
            
            em.persist(entregable);
            em.getTransaction().commit();
        }
    }

    public List<Entregable> listarTodos() {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT e FROM Entregable e", Entregable.class).getResultList();
        }
    }

    public Entregable buscarPorId(Long id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.find(Entregable.class, id);
        }
    }

    public void eliminar(Long id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            em.getTransaction().begin();
            Entregable entregable = em.find(Entregable.class, id);
            if (entregable != null) {
                em.remove(entregable);
            }
            em.getTransaction().commit();
        }
    }
}