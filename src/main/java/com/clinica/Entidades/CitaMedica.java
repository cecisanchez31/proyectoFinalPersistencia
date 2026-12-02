package com.clinica.Entidades; // Paquete de entidades

import jakarta.persistence.Column; // Mapeo de columna
import jakarta.persistence.Entity; // Entidad JPA
import jakarta.persistence.GeneratedValue; // Generación de ID
import jakarta.persistence.GenerationType; // Estrategia de generación
import jakarta.persistence.Id; // Clave primaria
import jakarta.persistence.JoinColumn; // Clave foránea
import jakarta.persistence.ManyToOne; // Relación muchos a uno
import jakarta.persistence.OneToMany; // Relación uno a muchos
import jakarta.persistence.Table; // Nombre de tabla
import java.time.LocalDate; // Fecha sin zona horaria
import java.time.LocalTime; // Hora sin zona horaria
import java.util.ArrayList; // Lista mutable
import java.util.List; // Interfaz List
import lombok.Getter; // Getters de Lombok
//import lombok.NoArgsConstructor; // Constructor vacío de Lombok
import lombok.Setter; // Setters de Lombok

@Entity // Entidad persistente JPA
@Table(name = "tb_cita_medica") // Tabla tb_cita_medica
@Getter // Genera getters
@Setter // Genera setters
//@NoArgsConstructor // Constructor vacío requerido por JPA
public class CitaMedica { // Representa una cita médica agendada en la clínica

    @Id // Clave primaria de la cita
    @GeneratedValue(strategy = GenerationType.SEQUENCE) // Generación secuencial
    @Column(name = "id_cita", nullable = false) // Columna id_cita no nula
    private Integer id; // Identificador de la cita médica

    @Column(name = "fecha") // Columna fecha
    private LocalDate fecha; // Fecha de la cita

    @Column(name = "hora") // Columna hora
    private LocalTime hora; // Hora programada de la cita

    @Column(name = "estado") // Columna estado
    private String estado; // Estado actual de la cita (confirmada, por confirmar, cancelada)

    public Integer getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public void setOdontologo(Odontologo odontologo) {
        this.odontologo = odontologo;
    }

    public void setHistoriaClinica(HistoriaClinica historiaClinica) {
        this.historiaClinica = historiaClinica;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public Odontologo getOdontologo() {
        return odontologo;
    }

    public HistoriaClinica getHistoriaClinica() {
        return historiaClinica;
    }

    @ManyToOne // Muchas citas pueden pertenecer a un paciente
    @JoinColumn(name = "id_paciente") // FK hacia tb_paciente
    private Paciente paciente; // Paciente que agenda la cita

    @ManyToOne // Muchas citas pueden ser atendidas por un odontólogo
    @JoinColumn(name = "id_odontologo") // FK hacia tb_odontologo
    private Odontologo odontologo; // Odontólogo asignado a la cita

    @ManyToOne // Muchas citas pueden registrarse en una historia clínica
    @JoinColumn(name = "id_historia") // FK hacia tb_historia_clinica
    private HistoriaClinica historiaClinica; // Historia clínica vinculada

    @OneToMany(mappedBy = "citaMedica") // Una cita puede incluir uno o varios tratamientos
    private List<Tratamiento> tratamientos = new ArrayList<>(); // Tratamientos incluidos en la cita
    
    public CitaMedica() { 
      
    }
    public CitaMedica(LocalDate fecha, LocalTime hora, String estado) { // Constructor con fecha, hora y estado
        this.fecha = fecha; // Asigna fecha
        this.hora = hora; // Asigna hora
        this.estado = estado; // Asigna estado
    }

    public void agendarCita() { // Marca la cita como confirmada
        this.estado = "Cita confirmada"; // Actualiza estado
    }

    public void cancelarCita() { // Marca la cita como cancelada
        this.estado = "Cita cancelada"; // Actualiza estado
    }

    public void cambiarEstado(String nuevoEstado) { // Cambia el estado de la cita a uno indicado
        this.estado = nuevoEstado; // Asigna nuevo estado
    }
}
