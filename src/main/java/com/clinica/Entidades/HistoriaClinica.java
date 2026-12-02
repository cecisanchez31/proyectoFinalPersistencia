package com.clinica.Entidades; // Paquete de entidades

import jakarta.persistence.Column; // Mapeo de columnas
import jakarta.persistence.Entity; // Entidad JPA
import jakarta.persistence.GeneratedValue; // Generación de ID
import jakarta.persistence.GenerationType; // Estrategia de ID
import jakarta.persistence.Id; // Clave primaria
import jakarta.persistence.JoinColumn; // Clave foránea
import jakarta.persistence.OneToMany; // Relación uno a muchos
import jakarta.persistence.OneToOne; // Relación uno a uno
import jakarta.persistence.Table; // Nombre de tabla
import java.time.LocalDate; // Tipo fecha
import java.util.ArrayList; // Lista mutable
import java.util.List; // Interfaz List
import lombok.Getter; // Getters de Lombok
//import lombok.NoArgsConstructor; // Constructor vacío de Lombok
import lombok.Setter; // Setters de Lombok

@Entity // Entidad persistente JPA
@Table(name = "tb_historia_clinica") // Tabla tb_historia_clinica
@Getter // Genera getters
@Setter // Genera setters
//@NoArgsConstructor // Constructor vacío requerido por JPA
public class HistoriaClinica { // Representa la historia clínica de un paciente

    @Id // Clave primaria de la historia clínica
    @GeneratedValue(strategy = GenerationType.SEQUENCE) // Generación secuencial en BD
    @Column(name = "id_historia", nullable = false) // Columna id_historia no nula
    private Integer id; // Identificador de la historia clínica

    @Column(name = "fecha") // Columna fecha
    private LocalDate fecha; // Fecha de apertura o última actualización

    @Column(name = "motivo_consulta") // Columna motivo_consulta
    private String motivoConsulta; // Motivo de la consulta odontológica

    @Column(name = "diagnostico") // Columna diagnostico
    private String diagnostico; // Diagnóstico clínico registrado

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getMotivoConsulta() {
        return motivoConsulta;
    }

    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    @OneToOne // Relación uno a uno con Paciente
    @JoinColumn(name = "id_paciente", unique = true) // Clave foránea propia hacia tb_paciente (evita chocar con id_historia)
    private Paciente paciente; // Paciente al que pertenece esta historia clínica

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    @OneToMany(mappedBy = "historiaClinica") // Relación 1:N con CitaMedica ("registra" en el diagrama)
    private List<CitaMedica> citas = new ArrayList<>(); // Citas registradas dentro de la historia clínica
    
    public HistoriaClinica() {
}
    public HistoriaClinica(LocalDate fecha, String motivoConsulta, String diagnostico) { // Constructor con datos clínicos
        this.fecha = fecha; // Asigna fecha
        this.motivoConsulta = motivoConsulta; // Asigna motivo de consulta
        this.diagnostico = diagnostico; // Asigna diagnóstico
    }

    public List<CitaMedica> listarCitas() { // Retorna las citas asociadas a la historia clínica
        return citas; // Devuelve lista de citas
    }
}
