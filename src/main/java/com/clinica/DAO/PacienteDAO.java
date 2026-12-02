package com.clinica.DAO; // Paquete DAO

import com.clinica.Entidades.HistoriaClinica; // Entidad HistoriaClinica
import com.clinica.Entidades.Paciente; // Entidad Paciente
import jakarta.persistence.EntityManager; // Administrador de entidades
import jakarta.persistence.EntityManagerFactory; // Fábrica JPA
import java.util.List; // Lista de resultados

public class PacienteDAO extends GenericoDAO { // DAO para operaciones CRUD y consultas de Paciente

    public PacienteDAO(EntityManagerFactory emf) { // Constructor
        super(emf); // Pasa emf a GenericoDAO
    }

    public void guardarConHistoria(Paciente paciente, HistoriaClinica historia) { // Guarda paciente y su historia clínica
        ejecutarEnTransaccion(em -> { // Abre transacción
            historia.setPaciente(paciente); // Vincula la historia clínica al paciente
            em.persist(paciente); // Inserta el paciente en la BD
            em.persist(historia); // Inserta la historia clínica en la BD
        }); // Confirma transacción
    }

    public Paciente buscarPorId(Integer id) { // Busca un paciente por su ID
        try (EntityManager em = emf.createEntityManager()) { // Crea EntityManager de lectura
            return em.find(Paciente.class, id); // Retorna el paciente encontrado o null
        } // Cierra EntityManager
    }

    public void actualizar(Paciente paciente) { // Actualiza un paciente existente
        ejecutarEnTransaccion(em -> em.merge(paciente)); // Fusiona los cambios con la BD
    }

    public void eliminar(Integer id) { // Elimina un paciente por ID liberando referencias
        ejecutarEnTransaccion(em -> { // Inicia transacción
            Paciente paciente = em.find(Paciente.class, id); // Busca paciente gestionado
            if (paciente != null) { // Verifica existencia
                em.createQuery("UPDATE CitaMedica c SET c.paciente = null, c.historiaClinica = null WHERE c.paciente.id = :id") // Desvincula citas del paciente
                        .setParameter("id", id) // Asigna parámetro :id
                        .executeUpdate(); // Ejecuta actualización JPQL
                if (paciente.getHistoriaClinica() != null) { // Si el paciente tiene historia clínica
                    HistoriaClinica hc = em.find(HistoriaClinica.class, paciente.getHistoriaClinica().getId()); // Carga historia gestionada
                    if (hc != null) { // Si existe la historia
                        em.remove(hc); // Elimina la historia clínica
                    }
                }
                em.remove(paciente); // Elimina el paciente
            }
        }); // Confirma transacción
    }

    // Devuelve una página concreta de pacientes ordenada por ID
    public List<Paciente> listarPaginado(int pagina, int tamanioPagina) {
        int paginaSegura = Math.max(1, pagina); // Evita páginas menores a 1
        int tamanioSeguro = Math.max(1, tamanioPagina); // Evita tamaños de página inválidos
        int primerResultado = (paginaSegura - 1) * tamanioSeguro; // Calcula el índice inicial (0, 5, 10...)

        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT p FROM Paciente p ORDER BY p.id", Paciente.class)
                    .setFirstResult(primerResultado) // Desde qué registro empieza la página
                    .setMaxResults(tamanioSeguro) // Cuántos registros como máximo devuelve
                    .getResultList();
        }
    }

// Cuenta el total de pacientes para calcular el total de páginas
    public long contarTodos() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT COUNT(p) FROM Paciente p", Long.class)
                    .getSingleResult();
        }
    }

    public List<Paciente> listarTodos() { // Lista todos los pacientes ordenados por ID
        try (EntityManager em = emf.createEntityManager()) { // Abre EntityManager
            return em.createQuery("SELECT p FROM Paciente p ORDER BY p.id", Paciente.class) // Consulta JPQL
                    .getResultList(); // Devuelve lista de pacientes
        } // Cierra EntityManager
    }
}
