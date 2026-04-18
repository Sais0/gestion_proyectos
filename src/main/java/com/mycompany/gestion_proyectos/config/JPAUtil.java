package com.mycompany.gestion_proyectos.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {
    
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("GestionProyectosPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}