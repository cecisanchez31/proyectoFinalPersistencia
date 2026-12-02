package com.clinica.Controlador; // Paquete Controlador en MVC

import com.clinica.DAO.CitaMedicaDAO; // DAO de CitaMedica
import com.clinica.DAO.HistoriaClinicaDAO; // DAO de HistoriaClinica
import com.clinica.DAO.OdontologoDAO; // DAO de Odontologo
import com.clinica.DAO.PacienteDAO; // DAO de Paciente
import com.clinica.DAO.TratamientoDAO; // DAO de Tratamiento
import com.clinica.Entidades.CitaMedica; // Entidad CitaMedica
import com.clinica.Entidades.HistoriaClinica; // Entidad HistoriaClinica
import com.clinica.Entidades.Odontologo; // Entidad Odontologo
import com.clinica.Entidades.Paciente; // Entidad Paciente
import com.clinica.Entidades.Tratamiento; // Entidad Tratamiento
import jakarta.persistence.EntityManagerFactory; // Fábrica JPA
import java.time.LocalDate; // Fecha local
import java.time.LocalTime; // Hora local
import java.util.List; // Lista

public class ClinicaControlador { // Coordina la Vista (OralCorpFrame) con los DAOs

    private final PacienteDAO pacienteDAO; // DAO de pacientes
    private final OdontologoDAO odontologoDAO; // DAO de odontólogos
    private final HistoriaClinicaDAO historiaClinicaDAO; // DAO de historias clínicas
    private final CitaMedicaDAO citaMedicaDAO; // DAO de citas médicas
    private final TratamientoDAO tratamientoDAO; // DAO de tratamientos

    public ClinicaControlador(EntityManagerFactory emf) { // Construye el controlador e inicializa los DAOs
        this.pacienteDAO = new PacienteDAO(emf); // Crea PacienteDAO
        this.odontologoDAO = new OdontologoDAO(emf); // Crea OdontologoDAO
        this.historiaClinicaDAO = new HistoriaClinicaDAO(emf); // Crea HistoriaClinicaDAO
        this.citaMedicaDAO = new CitaMedicaDAO(emf); // Crea CitaMedicaDAO
        this.tratamientoDAO = new TratamientoDAO(emf); // Crea TratamientoDAO
    }

    // Pacientes
    public void registrarPacienteConHistoria(String nombres, String apellidos, LocalDate fechaNacimiento,
            String direccion, String estado) { // Crea paciente y su historia clínica inicial
        Paciente paciente = new Paciente(nombres, apellidos, fechaNacimiento, direccion, estado); // Instancia Paciente
        HistoriaClinica historia = new HistoriaClinica( // Instancia historia clínica inicial
                LocalDate.now(), // Fecha actual
                "Apertura de historia clínica", // Motivo por defecto
                "Evaluación inicial" // Diagnóstico inicial
        );
        pacienteDAO.guardarConHistoria(paciente, historia); // Delega guardado al DAO
    }

    public void modificarPaciente(Integer idPaciente, String nombres, String apellidos,
            LocalDate fechaNacimiento, String direccion, String estado) { // Modifica un paciente existente
        Paciente paciente = pacienteDAO.buscarPorId(idPaciente); // Busca paciente por ID
        if (paciente != null) { // Si existe
            paciente.actualizarDatos(nombres, apellidos, fechaNacimiento, direccion); // Actualiza datos personales
            paciente.setEstado(estado); // Actualiza estado
            pacienteDAO.actualizar(paciente); // Guarda cambios vía DAO
        }
    }

    public void eliminarPaciente(Integer idPaciente) { // Elimina un paciente por ID
        pacienteDAO.eliminar(idPaciente); // Delega eliminación al DAO
    }

    public List<Paciente> listarPacientes() { // Lista pacientes
        return pacienteDAO.listarTodos(); // Consulta vía DAO
    }

    // Odontologos
    public void registrarOdontologo(String nombres, String apellidos, LocalDate fechaNacimiento,
            String direccion, String especialidad) { // Crea odontólogo
        Odontologo odontologo = new Odontologo(nombres, apellidos, fechaNacimiento, direccion, especialidad); // Instancia Odontologo
        odontologoDAO.guardar(odontologo); // Guarda vía DAO
    }

    public void modificarOdontologo(Integer idOdontologo, String nombres, String apellidos,
            LocalDate fechaNacimiento, String direccion, String especialidad) { // Modifica odontólogo
        Odontologo odontologo = odontologoDAO.buscarPorId(idOdontologo); // Busca odontólogo
        if (odontologo != null) { // Si existe
            odontologo.actualizarDatos(nombres, apellidos, fechaNacimiento, direccion); // Actualiza datos personales
            odontologo.setEspecialidad(especialidad); // Actualiza especialidad
            odontologoDAO.actualizar(odontologo); // Guarda cambios vía DAO
        }
    }

    public void eliminarOdontologo(Integer idOdontologo) { // Elimina odontólogo
        odontologoDAO.eliminar(idOdontologo); // Delega al DAO
    }

    public List<Odontologo> listarOdontologos() { // Lista odontólogos
        return odontologoDAO.listarTodos(); // Consulta vía DAO
    }

    // Citas Medicas
    public void agendarCita(Integer idPaciente, Integer idOdontologo, LocalDate fecha, LocalTime hora, String estado) { // Agenda cita médica
        Paciente paciente = pacienteDAO.buscarPorId(idPaciente); // Busca paciente
        Odontologo odontologo = odontologoDAO.buscarPorId(idOdontologo); // Busca odontólogo
        CitaMedica cita = new CitaMedica(fecha, hora, estado); // Crea cita médica
        cita.setPaciente(paciente); // Asigna paciente
        cita.setOdontologo(odontologo); // Asigna odontólogo
        if (paciente != null) { // Si el paciente existe
            cita.setHistoriaClinica(paciente.getHistoriaClinica()); // Vincula su historia clínica
        }
        citaMedicaDAO.guardar(cita); // Guarda cita vía DAO
    }

    public void modificarCita(Integer idCita, Integer idPaciente, Integer idOdontologo,
            LocalDate fecha, LocalTime hora, String estado) { // Modifica cita médica
        CitaMedica cita = citaMedicaDAO.buscarPorId(idCita); // Busca cita
        if (cita != null) { // Si existe
            Paciente paciente = pacienteDAO.buscarPorId(idPaciente); // Busca paciente
            Odontologo odontologo = odontologoDAO.buscarPorId(idOdontologo); // Busca odontólogo
            cita.setFecha(fecha); // Actualiza fecha
            cita.setHora(hora); // Actualiza hora
            cita.setEstado(estado); // Actualiza estado
            cita.setPaciente(paciente); // Reasigna paciente
            cita.setOdontologo(odontologo); // Reasigna odontólogo
            if (paciente != null) { // Si tiene paciente
                cita.setHistoriaClinica(paciente.getHistoriaClinica()); // Reasigna historia clínica
            }
            citaMedicaDAO.actualizar(cita); // Guarda cambios vía DAO
        }
    }

    public void eliminarCita(Integer idCita) { // Elimina cita médica
        citaMedicaDAO.eliminar(idCita); // Delega al DAO
    }

    public List<CitaMedica> listarCitasPorEstado(String estado) { // Lista citas por estado o todas
        return citaMedicaDAO.listarPorEstado(estado); // Consulta vía DAO
    }

    // Historias Clinicas
    public void guardarOActualizarHistoria(Integer idPaciente, String motivoConsulta, String diagnostico) { // Guarda o actualiza historia por paciente
        historiaClinicaDAO.guardarOActualizarPorPaciente(idPaciente, motivoConsulta, diagnostico); // Delega al DAO
    }

    public void modificarHistoriaClinica(Integer idHistoria, LocalDate fecha,
            String motivoConsulta, String diagnostico) { // Modifica historia clínica por ID
        HistoriaClinica historia = new HistoriaClinica(fecha, motivoConsulta, diagnostico); // Crea objeto con nuevos datos
        historia.setId(idHistoria); // Conserva ID
        historiaClinicaDAO.actualizar(historia); // Actualiza vía DAO
    }

    public void eliminarHistoriaClinica(Integer idHistoria) { // Elimina historia clínica
        historiaClinicaDAO.eliminar(idHistoria); // Delega al DAO
    }

    public List<HistoriaClinica> listarHistoriasClinicas() { // Lista historias clínicas
        return historiaClinicaDAO.listarTodas(); // Consulta vía DAO
    }

    // Tratamientos
    public void registrarTratamiento(Integer idCita, String descripcion, Double costo, String estado) { // Registra tratamiento ligado a cita
        CitaMedica cita = citaMedicaDAO.buscarPorId(idCita); // Busca cita médica
        Tratamiento tratamiento = new Tratamiento(descripcion, costo, estado); // Crea tratamiento
        tratamiento.setCitaMedica(cita); // Asocia cita médica
        tratamientoDAO.guardar(tratamiento); // Guarda vía DAO
    }

    public void modificarTratamiento(Integer idTratamiento, Integer idCita,
            String descripcion, Double costo, String estado) { // Modifica tratamiento existente
        CitaMedica cita = citaMedicaDAO.buscarPorId(idCita); // Busca cita médica
        Tratamiento tratamiento = new Tratamiento(descripcion, costo, estado); // Crea objeto con datos nuevos
        tratamiento.setId(idTratamiento); // Conserva ID
        tratamiento.setCitaMedica(cita); // Reasigna cita médica
        tratamientoDAO.actualizar(tratamiento); // Actualiza vía DAO
    }

    public void eliminarTratamiento(Integer idTratamiento) { // Elimina tratamiento
        tratamientoDAO.eliminar(idTratamiento); // Delega al DAO
    }

    public List<Tratamiento> listarTratamientos() { // Lista tratamientos
        return tratamientoDAO.listarTodos(); // Consulta vía DAO
    }

    public List<Paciente> listarPacientesPaginado(int pagina, int tamanioPagina) {
        return pacienteDAO.listarPaginado(pagina, tamanioPagina); // Delega la consulta paginada al DAO
    }

    public long contarPacientes() {
        return pacienteDAO.contarTodos(); // Delega el conteo total al DAO
    }
}
