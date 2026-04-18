package com.mycompany.gestion_proyectos.config;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class InicioAppListener implements ServletContextListener {

    private static EntityManagerFactory emf;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("=====================================================");
        System.out.println("⏳ Despertando a JPA y conectando a MySQL...");
        
        try {
            // El nombre "GestionProyectosPU" debe ser EXACTAMENTE el que pusimos en persistence.xml
            emf = Persistence.createEntityManagerFactory("GestionProyectosPU");
            System.out.println("✅ ¡JPA inicializado! Revisa phpMyAdmin, las tablas deberían estar ahí.");
        } catch (Exception e) {
            System.out.println("❌ Error al iniciar JPA: " + e.getMessage());
        }
        System.out.println("=====================================================");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Apagamos JPA limpiamente cuando apagues Tomcat
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("🛑 JPA cerrado correctamente.");
        }
    }
}