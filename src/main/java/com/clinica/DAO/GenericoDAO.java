package com.clinica.DAO; // Paquete de acceso a datos (DAO)

import jakarta.persistence.EntityManager; // Administra entidades y transacciones
import jakarta.persistence.EntityManagerFactory; // Crea instancias de EntityManager
import java.util.function.Consumer; // Función que recibe EntityManager sin devolver valor

public abstract class GenericoDAO { // Clase base común para todos los DAOs

    protected final EntityManagerFactory emf; // Fábrica de EntityManager compartida

    protected GenericoDAO(EntityManagerFactory emf) { // Constructor protegido para subclases DAO
        this.emf = emf; // Guarda referencia a EntityManagerFactory
    }

    protected void ejecutarEnTransaccion(Consumer<EntityManager> operacion) { // Ejecuta operaciones de escritura en transacción
        try (EntityManager em = emf.createEntityManager()) { // Abre EntityManager y lo cierra al finalizar
            em.getTransaction().begin(); // Inicia la transacción JPA
            operacion.accept(em); // Ejecuta la acción de persistencia/actualización/borrado
            em.getTransaction().commit(); // Confirma los cambios en la base de datos
        } // Cierra automáticamente el EntityManager
    }
}