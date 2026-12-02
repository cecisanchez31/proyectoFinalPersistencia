package com.clinica.Entidades; // Paquete de entidades

import jakarta.persistence.Column; // Mapeo de columna
import jakarta.persistence.Entity; // Entidad JPA
import jakarta.persistence.GeneratedValue; // Generación de ID
import jakarta.persistence.GenerationType; // Estrategia de ID
import jakarta.persistence.Id; // Clave primaria
import jakarta.persistence.JoinColumn; // Clave foránea
import jakarta.persistence.ManyToOne; // Relación muchos a uno
import jakarta.persistence.Table; // Nombre de tabla
import lombok.Getter; // Getters de Lombok
//import lombok.NoArgsConstructor; // Constructor vacío de Lombok
import lombok.Setter; // Setters de Lombok

@Entity // Entidad persistente JPA
@Table(name = "tb_tratamiento") // Tabla tb_tratamiento
@Getter // Genera getters
@Setter // Genera setters
//@NoArgsConstructor // Constructor vacío requerido por JPA
public class Tratamiento { // Representa un tratamiento odontológico incluido en una cita

    @Id // Clave primaria del tratamiento
    @GeneratedValue(strategy = GenerationType.SEQUENCE) // Generación secuencial
    @Column(name = "id_tratamiento", nullable = false) // Columna id_tratamiento no nula
    private Integer id; // Identificador del tratamiento

    @Column(name = "descripcion") // Columna descripcion
    private String descripcion; // Descripción del procedimiento o tratamiento

    @Column(name = "costo") // Columna costo
    private Double costo; // Costo numérico del tratamiento

    @Column(name = "estado") // Columna estado
    private String estado; // Estado del tratamiento (En proceso, Finalizado, etc.)

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getCosto() {
        return costo;
    }

    public void setCosto(Double costo) {
        this.costo = costo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @ManyToOne // Muchos tratamientos pueden asociarse a una cita médica
    @JoinColumn(name = "id_cita") // FK hacia tb_cita_medica
    private CitaMedica citaMedica; // Cita médica que incluye este tratamiento

    public CitaMedica getCitaMedica() {
        return citaMedica;
    }

    public void setCitaMedica(CitaMedica citaMedica) {
        this.citaMedica = citaMedica;
    }
    
    public Tratamiento() { // Constructor con datos principales
        
    }
    public Tratamiento(String descripcion, Double costo, String estado) { // Constructor con datos principales
        this.descripcion = descripcion; // Asigna descripción
        this.costo = costo; // Asigna costo
        this.estado = estado; // Asigna estado
    }

    public void comenzarTratamiento() { // Cambia el estado a En proceso
        this.estado = "En proceso"; // Asigna estado
    }

    public void finalizarTratamiento() { // Cambia el estado a Finalizado
        this.estado = "Finalizado"; // Asigna estado
    }

    public Double calcularCosto(Double descuento) { // Calcula el costo final aplicando un descuento opcional
        if (costo == null) { // Si el costo base es nulo
            return 0.0; // Retorna 0.0
        }
        double desc = descuento != null ? descuento : 0.0; // Usa 0.0 si el descuento es nulo
        return Math.max(0.0, costo - desc); // Evita costos negativos
    }
}
