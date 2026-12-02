package com.clinica.Entidades; // Paquete de entidades

import jakarta.persistence.Column; // Mapeo de columna
import jakarta.persistence.Entity; // Entidad JPA
import jakarta.persistence.OneToMany; // Relación uno a muchos
import jakarta.persistence.Table; // Nombre de tabla
import java.time.LocalDate; // Tipo fecha
import java.util.ArrayList; // Lista mutable
import java.util.List; // Interfaz List
import lombok.Getter; // Getters de Lombok
//import lombok.NoArgsConstructor; // Constructor vacío de Lombok
import lombok.Setter; // Setters de Lombok

@Entity // Entidad JPA
@Table(name = "tb_odontologo") // Tabla hija vinculada por id_persona a tb_persona
@Getter // Genera getters
@Setter // Genera setters
//@NoArgsConstructor // Constructor vacío para JPA
public class Odontologo extends Persona { // Odontologo hereda de Persona

    @Column(name = "especialidad") // Columna especialidad en tb_odontologo
    private String especialidad; // Especialidad odontológica (general, ortodoncia, etc.)
    
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @OneToMany(mappedBy = "odontologo") // Relación 1:N con CitaMedica ("+atiende" en el diagrama)
    private List<CitaMedica> citas = new ArrayList<>(); // Citas atendidas por el odontólogo
    
    public Odontologo( ) { 
        super(); 
    }

    public Odontologo(String nombres, String apellidos, LocalDate fechaNacimiento, String direccion, String especialidad) { // Constructor de Odontologo
        super(nombres, apellidos, fechaNacimiento, direccion); // Llama al constructor de Persona
        this.especialidad = especialidad; // Asigna la especialidad
    }
}