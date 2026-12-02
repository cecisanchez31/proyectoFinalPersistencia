package com.clinica.Entidades; // Paquete de entidades del modelo de dominio

import jakarta.persistence.Column; // Mapea atributos a columnas de tabla
import jakarta.persistence.Entity; // Marca la clase como entidad persistente JPA
import jakarta.persistence.GeneratedValue; // Configura la generación automática de la clave primaria
import jakarta.persistence.GenerationType; // Estrategias de generación de ID (SEQUENCE, IDENTITY, etc.)
import jakarta.persistence.Id; // Identifica la clave primaria de la entidad
import jakarta.persistence.Inheritance; // Define estrategia de herencia en JPA
import jakarta.persistence.InheritanceType; // Tipo de herencia (JOINED usa tabla base y tablas hijas)
import jakarta.persistence.Table; // Especifica el nombre de la tabla en la base de datos
import java.time.LocalDate; // Representa fechas sin zona horaria
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import lombok.Getter; // Genera getters automáticamente en compilación
//import lombok.NoArgsConstructor; // Genera constructor vacío exigido por JPA
import lombok.Setter; // Genera setters automáticamente en compilación

@Entity // Declara que Persona es una entidad JPA
@Table(name = "tb_persona") // Mapea a la tabla tb_persona en PostgreSQL
@Inheritance(strategy = InheritanceType.JOINED) // Mantiene atributos comunes en tb_persona y específicos en tablas hijas
@Getter // Genera métodos get*
@Setter // Genera métodos set*
//@NoArgsConstructor // Genera constructor sin argumentos
public class Persona { // Superclase de Paciente y Odontologo

    @Id // Clave primaria de la jerarquía
    @GeneratedValue(strategy = GenerationType.SEQUENCE) // Obtiene IDs desde una secuencia de base de datos
    @Column(name = "id_persona", nullable = false) // Columna id_persona no nula
    private Integer id; // Identificador único de la persona

    @Column(name = "nombres") // Columna nombres
    private String nombres; // Nombres de la persona

    @Column(name = "apellidos") // Columna apellidos
    private String apellidos; // Apellidos de la persona

    @Column(name = "fecha_nacimiento") // Columna fecha_nacimiento
    private LocalDate fechaNacimiento; // Fecha de nacimiento

    @Column(name = "direccion") // Columna direccion
    private String direccion; // Dirección domiciliaria

    public Integer getId() {
        return id;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public Persona() { 
       
    }

    public Persona(String nombres, String apellidos, LocalDate fechaNacimiento, String direccion) { // Constructor con datos básicos
        this.nombres = nombres; // Asigna nombres
        this.apellidos = apellidos; // Asigna apellidos
        this.fechaNacimiento = fechaNacimiento; // Asigna fecha de nacimiento
        this.direccion = direccion; // Asigna dirección
    }

    public String obtenerDatos() { // Devuelve un resumen legible de la persona
        return nombres + " " + apellidos + " (" + direccion + ")"; // Concatena nombre, apellido y dirección
    }

    public void actualizarDatos(String nombres, String apellidos, LocalDate fechaNacimiento, String direccion) { // Actualiza atributos comunes
        this.nombres = nombres; // Actualiza nombres
        this.apellidos = apellidos; // Actualiza apellidos
        this.fechaNacimiento = fechaNacimiento; // Actualiza fecha de nacimiento
        this.direccion = direccion; // Actualiza dirección
    }

    public void persist(Object object) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("com.mycompany_ProyectoFinal_jar_1.0-SNAPSHOTPU");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        try {
            em.persist(object);
            em.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }
}
