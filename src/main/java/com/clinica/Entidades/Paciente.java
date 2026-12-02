package com.clinica.Entidades; // Paquete de entidades

import jakarta.persistence.Column; // Mapeo de columna
import jakarta.persistence.Entity; // Entidad JPA
import jakarta.persistence.OneToMany; // Relación uno a muchos
import jakarta.persistence.OneToOne; // Relación uno a uno
import jakarta.persistence.Table; // Nombre de tabla
import java.time.LocalDate; // Tipo fecha
import java.util.ArrayList; // Implementación de lista
import java.util.List; // Interfaz lista
import lombok.Getter; // Getters de Lombok
//import lombok.NoArgsConstructor; // Constructor vacío de Lombok
import lombok.Setter; // Setters de Lombok

@Entity // Entidad persistente JPA
@Table(name = "tb_paciente") // Tabla hija vinculada por id_persona a tb_persona
@Getter // Genera getters
@Setter // Genera setters
//@NoArgsConstructor // Constructor vacío requerido por JPA
public class Paciente extends Persona { // Paciente hereda los atributos y métodos de Persona

    
    @Column(name = "estado") // Columna estado en tb_paciente
    private String estado; // Estado del tratamiento o seguimiento del paciente

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @OneToOne(mappedBy = "paciente") // Relación 1:1 administrada por el campo "paciente" en HistoriaClinica
    private HistoriaClinica historiaClinica; // Historia clínica perteneciente al paciente

    public HistoriaClinica getHistoriaClinica() {
        return historiaClinica;
    }

    public void setHistoriaClinica(HistoriaClinica historiaClinica) {
        this.historiaClinica = historiaClinica;
    }
    
    public Paciente() {
        super();
    }

    @OneToMany(mappedBy = "paciente") // Relación 1:N administrada por el campo "paciente" en CitaMedica
    private List<CitaMedica> citas = new ArrayList<>(); // Citas médicas agendadas por el paciente
    
    
    public Paciente(String nombres, String apellidos, LocalDate fechaNacimiento, String direccion, String estado) { // Constructor completo de Paciente
        super(nombres, apellidos, fechaNacimiento, direccion); // Inicializa campos heredados de Persona
        this.estado = estado; // Asigna estado del paciente
    }
}
