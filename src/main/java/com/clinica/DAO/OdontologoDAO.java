package com.clinica.DAO; // Paquete DAO

import com.clinica.Entidades.Odontologo; // Entidad Odontologo
import jakarta.persistence.EntityManager; // Administrador de entidades
import jakarta.persistence.EntityManagerFactory; // Fábrica JPA
import java.util.List; // Lista de resultados

public class OdontologoDAO extends GenericoDAO { // DAO para operaciones de Odontologo

    public OdontologoDAO(EntityManagerFactory emf) { // Constructor
        super(emf); // Pasa emf a GenericoDAO
    }

    public void guardar(Odontologo odontologo) { // Guarda un nuevo odontólogo
        ejecutarEnTransaccion(em -> em.persist(odontologo)); // Inserta en transacción
    }

    public Odontologo buscarPorId(Integer id) { // Busca un odontólogo por ID
        try (EntityManager em = emf.createEntityManager()) { // Abre EntityManager
            return em.find(Odontologo.class, id); // Retorna odontólogo o null
        } // Cierra EntityManager
    }

    public void actualizar(Odontologo odontologo) { // Actualiza un odontólogo existente
        ejecutarEnTransaccion(em -> em.merge(odontologo)); // Fusiona cambios en BD
    }

    public void eliminar(Integer id) { // Elimina un odontólogo por ID
        ejecutarEnTransaccion(em -> { // Inicia transacción
            Odontologo odontologo = em.find(Odontologo.class, id); // Busca odontólogo gestionado
            if (odontologo != null) { // Si existe
                em.createQuery("UPDATE CitaMedica c SET c.odontologo = null WHERE c.odontologo.id = :id") // Limpia referencia en citas
                        .setParameter("id", id) // Asigna parámetro :id
                        .executeUpdate(); // Ejecuta JPQL
                em.remove(odontologo); // Elimina el odontólogo
            }
        }); // Confirma transacción
    }

    public List<Odontologo> listarTodos() { // Lista todos los odontólogos ordenados por ID
        try (EntityManager em = emf.createEntityManager()) { // Abre EntityManager
            return em.createQuery("SELECT o FROM Odontologo o ORDER BY o.id", Odontologo.class) // Consulta JPQL
                    .getResultList(); // Devuelve resultados
        } // Cierra EntityManager
    }
}