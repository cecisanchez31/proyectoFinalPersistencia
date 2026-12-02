package com.clinica.DAO; // Paquete DAO

import com.clinica.Entidades.CitaMedica; // Entidad CitaMedica
import jakarta.persistence.EntityManager; // Administrador de entidades
import jakarta.persistence.EntityManagerFactory; // Fábrica JPA
import java.util.List; // Lista de resultados

public class CitaMedicaDAO extends GenericoDAO { // DAO para operaciones de CitaMedica

    public CitaMedicaDAO(EntityManagerFactory emf) { // Constructor
        super(emf); // Pasa emf a GenericoDAO
    }

    public void guardar(CitaMedica cita) { // Guarda una cita médica nueva
        ejecutarEnTransaccion(em -> em.persist(cita)); // Persiste en transacción
    }

    public CitaMedica buscarPorId(Integer id) { // Busca una cita médica por ID
        try (EntityManager em = emf.createEntityManager()) { // Abre EntityManager
            return em.find(CitaMedica.class, id); // Retorna cita o null
        } // Cierra EntityManager
    }

    public void actualizar(CitaMedica cita) { // Actualiza una cita médica existente
        ejecutarEnTransaccion(em -> em.merge(cita)); // Fusiona cambios con BD
    }

    public void eliminar(Integer id) { // Elimina una cita médica por ID
        ejecutarEnTransaccion(em -> { // Inicia transacción
            CitaMedica cita = em.find(CitaMedica.class, id); // Busca cita gestionada
            if (cita != null) { // Si existe
                em.createQuery("UPDATE Tratamiento t SET t.citaMedica = null WHERE t.citaMedica.id = :id") // Desvincula tratamientos de la cita
                        .setParameter("id", id) // Asigna parámetro :id
                        .executeUpdate(); // Ejecuta JPQL
                em.remove(cita); // Elimina la cita médica
            }
        }); // Confirma transacción
    }

    public List<CitaMedica> listarPorEstado(String estado) { // Lista citas filtradas por estado o todas
        try (EntityManager em = emf.createEntityManager()) { // Abre EntityManager
            if (estado == null || "Todas".equals(estado)) { // Si se piden todas las citas
                return em.createQuery("SELECT c FROM CitaMedica c ORDER BY c.fecha DESC", CitaMedica.class) // Ordenadas por fecha descendente
                        .getResultList(); // Devuelve resultados
            }
            return em.createQuery( // Consulta filtrada por estado
                    "SELECT c FROM CitaMedica c WHERE c.estado = :estado ORDER BY c.fecha DESC",
                    CitaMedica.class
            ).setParameter("estado", estado) // Asigna estado
             .getResultList(); // Devuelve citas filtradas
        } // Cierra EntityManager
    }
}