package com.clinica.DAO; // Paquete DAO

import com.clinica.Entidades.HistoriaClinica; // Entidad HistoriaClinica
import com.clinica.Entidades.Paciente; // Entidad Paciente
import jakarta.persistence.EntityManager; // Administrador de entidades
import jakarta.persistence.EntityManagerFactory; // Fábrica JPA
import java.time.LocalDate; // Fecha local
import java.util.List; // Lista de resultados

public class HistoriaClinicaDAO extends GenericoDAO { // DAO para operaciones de HistoriaClinica

    public HistoriaClinicaDAO(EntityManagerFactory emf) { // Constructor
        super(emf); // Pasa emf a GenericoDAO
    }

    public void guardarOActualizarPorPaciente(Integer idPaciente, String motivoConsulta, String diagnostico) { // Crea o actualiza historia por paciente
        ejecutarEnTransaccion(em -> { // Inicia transacción
            Paciente paciente = em.find(Paciente.class, idPaciente); // Busca el paciente
            if (paciente == null) { // Si no existe
                return; // Termina sin cambios
            }
            HistoriaClinica historia = paciente.getHistoriaClinica(); // Obtiene historia actual
            if (historia == null) { // Si no tiene historia clínica
                historia = new HistoriaClinica(LocalDate.now(), motivoConsulta, diagnostico); // Crea nueva historia
                historia.setPaciente(paciente); // Asocia el paciente
                em.persist(historia); // Persiste historia
            } else { // Si ya tiene historia clínica
                historia.setFecha(LocalDate.now()); // Actualiza fecha
                historia.setMotivoConsulta(motivoConsulta); // Actualiza motivo
                historia.setDiagnostico(diagnostico); // Actualiza diagnóstico
            }
        }); // Confirma transacción
    }

    public void actualizar(HistoriaClinica historia) { // Actualiza una historia clínica existente
        ejecutarEnTransaccion(em -> em.merge(historia)); // Fusiona cambios con la BD
    }

    public void eliminar(Integer id) { // Elimina una historia clínica por ID
        ejecutarEnTransaccion(em -> { // Inicia transacción
            HistoriaClinica historia = em.find(HistoriaClinica.class, id); // Busca historia gestionada
            if (historia != null) { // Si existe
                em.createQuery("UPDATE CitaMedica c SET c.historiaClinica = null WHERE c.historiaClinica.id = :id") // Limpia FK en citas
                        .setParameter("id", id) // Asigna parámetro :id
                        .executeUpdate(); // Ejecuta JPQL
                if (historia.getPaciente() != null) { // Si tiene paciente asociado
                    historia.getPaciente().setHistoriaClinica(null); // Desvincula en memoria
                }
                em.remove(historia); // Elimina historia clínica
            }
        }); // Confirma transacción
    }

    public List<HistoriaClinica> listarTodas() { // Lista todas las historias clínicas ordenadas por ID
        try (EntityManager em = emf.createEntityManager()) { // Abre EntityManager
            return em.createQuery("SELECT h FROM HistoriaClinica h ORDER BY h.id", HistoriaClinica.class) // Consulta JPQL
                    .getResultList(); // Devuelve lista
        } // Cierra EntityManager
    }
}