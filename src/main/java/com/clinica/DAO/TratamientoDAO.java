package com.clinica.DAO; // Paquete DAO

import com.clinica.Entidades.Tratamiento; // Entidad Tratamiento
import jakarta.persistence.EntityManager; // Administrador de entidades
import jakarta.persistence.EntityManagerFactory; // Fábrica JPA
import java.util.List; // Lista de resultados

public class TratamientoDAO extends GenericoDAO { // DAO para operaciones de Tratamiento

    public TratamientoDAO(EntityManagerFactory emf) { // Constructor
        super(emf); // Pasa emf a GenericoDAO
    }

    public void guardar(Tratamiento tratamiento) { // Guarda un tratamiento nuevo
        ejecutarEnTransaccion(em -> em.persist(tratamiento)); // Persiste en transacción
    }

    public void actualizar(Tratamiento tratamiento) { // Actualiza un tratamiento existente
        ejecutarEnTransaccion(em -> em.merge(tratamiento)); // Fusiona cambios con BD
    }

    public void eliminar(Integer id) { // Elimina un tratamiento por ID
        ejecutarEnTransaccion(em -> { // Inicia transacción
            Tratamiento tratamiento = em.find(Tratamiento.class, id); // Busca tratamiento gestionado
            if (tratamiento != null) { // Si existe
                em.remove(tratamiento); // Elimina tratamiento
            }
        }); // Confirma transacción
    }

    public List<Tratamiento> listarTodos() { // Lista todos los tratamientos ordenados por ID
        try (EntityManager em = emf.createEntityManager()) { // Abre EntityManager
            return em.createQuery("SELECT t FROM Tratamiento t ORDER BY t.id", Tratamiento.class) // Consulta JPQL
                    .getResultList(); // Devuelve lista de tratamientos
        } // Cierra EntityManager
    }
}