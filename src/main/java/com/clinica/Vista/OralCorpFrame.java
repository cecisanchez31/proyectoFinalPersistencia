package com.clinica.Vista; // Paquete Vista en MVC

import com.clinica.Controlador.ClinicaControlador; // Controlador de la aplicación
import com.clinica.Entidades.CitaMedica; // Entidad CitaMedica
import com.clinica.Entidades.HistoriaClinica; // Entidad HistoriaClinica
import com.clinica.Entidades.Odontologo; // Entidad Odontologo
import com.clinica.Entidades.Paciente; // Entidad Paciente
import com.clinica.Entidades.Tratamiento; // Entidad Tratamiento
import java.awt.BorderLayout; // Distribución por zonas (Norte, Centro, Sur)
import java.awt.Component; // Componente base de AWT/Swing
import java.awt.FlowLayout; // Distribución en fila
import java.awt.GridLayout; // Distribución en cuadrícula
import java.time.LocalDate; // Fecha local
import java.time.LocalTime; // Hora local
import java.util.List; // Lista
import javax.swing.BorderFactory; // Márgenes y bordes
import javax.swing.DefaultListCellRenderer; // Renderizador por defecto para listas/combos
import javax.swing.JButton; // Botón
import javax.swing.JComboBox; // Lista desplegable
import javax.swing.JFrame; // Ventana principal
import javax.swing.JLabel; // Etiqueta de texto
import javax.swing.JList; // Lista de Swing
import javax.swing.JOptionPane; // Cuadros de diálogo (mensajes/confirmaciones)
import javax.swing.JPanel; // Contenedor de componentes
import javax.swing.JScrollPane; // Barra de desplazamiento para tablas
import javax.swing.JTabbedPane; // Contenedor de pestañas
import javax.swing.JTable; // Tabla de datos
import javax.swing.JTextField; // Campo de texto
import javax.swing.table.DefaultTableModel; // Modelo de datos de JTable

public class OralCorpFrame extends JFrame { // Ventana principal de escritorio en Swing

    private final ClinicaControlador controlador; // Referencia al controlador MVC

    private DefaultTableModel modeloPacientes; // Modelo de tabla de pacientes
    private JTable tablaPacientes; // Tabla visual de pacientes
    private JButton btnAnteriorPaciente; // Botón página anterior de pacientes
    private JButton btnSiguientePaciente; // Botón página siguiente de pacientes

    private DefaultTableModel modeloOdontologos; // Modelo de tabla de odontólogos
    private JTable tablaOdontologos; // Tabla visual de odontólogos

    private DefaultTableModel modeloCitas; // Modelo de tabla de citas médicas
    private JTable tablaCitas; // Tabla visual de citas médicas

    private DefaultTableModel modeloHistorias; // Modelo de tabla de historias clínicas
    private JTable tablaHistorias; // Tabla visual de historias clínicas

    private DefaultTableModel modeloTratamientos; // Modelo de tabla de tratamientos
    private JTable tablaTratamientos; // Tabla visual de tratamientos

    private JComboBox<Paciente> cmbPacienteCita; // Combo de pacientes para citas
    private JComboBox<Odontologo> cmbOdontologoCita; // Combo de odontólogos para citas
    private JComboBox<Paciente> cmbPacienteHistoria; // Combo de pacientes para historias clínicas
    private JComboBox<CitaMedica> cmbCitaTratamiento; // Combo de citas para tratamientos

    private int paginaActualPacientes = 1; // Página actual mostrada en la tabla de pacientes
    private final int tamanioPaginaPacientes = 5; // Cantidad de filas por página
    private JLabel lblPaginaPacientes; // Muestra "Página X de Y"

    public OralCorpFrame(ClinicaControlador controlador) { // Constructor que recibe el controlador
        this.controlador = controlador; // Asigna controlador
        setTitle("Clínica Odontológica OralCorp"); // Título de la ventana
        setSize(1050, 680); // Dimensiones iniciales de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Cierra la aplicación al cerrar la ventana
        setLocationRelativeTo(null); // Centra la ventana en pantalla

        initComponentes(); // Construye pestañas, formularios y tablas
        refrescarTodo(); // Carga datos iniciales desde la base de datos
    }

    private void initComponentes() { // Configura el contenedor de pestañas
        JTabbedPane tabbedPane = new JTabbedPane(); // Crea el componente de pestañas
        tabbedPane.addTab("Pacientes", crearPanelPacientes()); // Agrega pestaña Pacientes
        tabbedPane.addTab("Odontólogos", crearPanelOdontologos()); // Agrega pestaña Odontólogos
        tabbedPane.addTab("Citas Médicas", crearPanelCitas()); // Agrega pestaña Citas Médicas
        tabbedPane.addTab("Historias Clínicas", crearPanelHistorias()); // Agrega pestaña Historias Clínicas
        tabbedPane.addTab("Tratamientos", crearPanelTratamientos()); // Agrega pestaña Tratamientos

        add(tabbedPane, BorderLayout.CENTER); // Agrega el JTabbedPane al centro del JFrame
    }

    // PESTAÑA 1: PACIENTES
    private JPanel crearPanelPacientes() { // Crea la pestaña de gestión de pacientes
        JPanel panel = new JPanel(new BorderLayout(10, 10)); // Panel principal con espaciado de 10px
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Margen exterior

        JPanel form = new JPanel(new GridLayout(3, 4, 8, 8)); // Cuadrícula de formulario
        JTextField txtNombres = new JTextField(); // Campo nombres
        JTextField txtApellidos = new JTextField(); // Campo apellidos
        JTextField txtFechaNac = new JTextField("1995-05-15"); // Campo fecha de nacimiento
        JTextField txtDireccion = new JTextField(); // Campo dirección
        JComboBox<String> cmbEstado = new JComboBox<>(new String[]{ // Combo estado del paciente
            "En progreso", "Tratamiento finalizado", "Pendiente"
        });
        JButton btnGuardar = new JButton("Registrar Paciente"); // Botón guardar
        JButton btnRefrescar = new JButton("Actualizar"); // Botón refrescar

        form.add(new JLabel("Nombres:")); // Etiqueta nombres
        form.add(txtNombres); // Input nombres
        form.add(new JLabel("Apellidos:")); // Etiqueta apellidos
        form.add(txtApellidos); // Input apellidos

        form.add(new JLabel("Fecha Nac. (AAAA-MM-DD):")); // Etiqueta fecha nacimiento
        form.add(txtFechaNac); // Input fecha nacimiento
        form.add(new JLabel("Dirección:")); // Etiqueta dirección
        form.add(txtDireccion); // Input dirección

        form.add(new JLabel("Estado:")); // Etiqueta estado
        form.add(cmbEstado); // Combo estado
        form.add(btnGuardar); // Botón guardar
        form.add(btnRefrescar); // Botón refrescar

        modeloPacientes = new DefaultTableModel( // Define columnas de la tabla pacientes
                new Object[]{"ID", "Nombres", "Apellidos", "Fecha Nac.", "Dirección", "Estado"}, 0
        );
        tablaPacientes = new JTable(modeloPacientes); // Crea tabla con el modelo

        tablaPacientes.getSelectionModel().addListSelectionListener(e -> { // Copia la fila seleccionada a los campos
            int fila = tablaPacientes.getSelectedRow(); // Obtiene índice de fila seleccionada
            if (!e.getValueIsAdjusting() && fila >= 0) { // Evita eventos intermedios y verifica fila válida
                txtNombres.setText(String.valueOf(modeloPacientes.getValueAt(fila, 1))); // Carga nombres
                txtApellidos.setText(String.valueOf(modeloPacientes.getValueAt(fila, 2))); // Carga apellidos
                txtFechaNac.setText(String.valueOf(modeloPacientes.getValueAt(fila, 3))); // Carga fecha
                txtDireccion.setText(String.valueOf(modeloPacientes.getValueAt(fila, 4))); // Carga dirección
                cmbEstado.setSelectedItem(String.valueOf(modeloPacientes.getValueAt(fila, 5))); // Selecciona estado
            }
        });

        JButton btnModificar = new JButton("Modificar"); // Botón modificar registro seleccionado
        JButton btnEliminar = new JButton("Eliminar"); // Botón eliminar registro seleccionado

        btnGuardar.addActionListener(e -> { // Evento al pulsar Registrar Paciente
            try {
                controlador.registrarPacienteConHistoria( // Llama al controlador para guardar paciente e historia
                        txtNombres.getText().trim(),
                        txtApellidos.getText().trim(),
                        LocalDate.parse(txtFechaNac.getText().trim()),
                        txtDireccion.getText().trim(),
                        (String) cmbEstado.getSelectedItem()
                );
                limpiarCampos(txtNombres, txtApellidos, txtDireccion); // Limpia campos de texto
                refrescarTodo(); // Actualiza tablas y combos
                JOptionPane.showMessageDialog(this, "Paciente e historia clínica registrados."); // Mensaje de éxito
            } catch (Exception ex) {
                mostrarError("Error al guardar paciente: " + ex.getMessage()); // Muestra error en diálogo
            }
        });

        btnModificar.addActionListener(e -> { // Evento al pulsar Modificar
            Integer id = obtenerIdSeleccionado(tablaPacientes, modeloPacientes, "paciente"); // Obtiene ID de la fila
            if (id == null) {
                return;
            }
            try {
                controlador.modificarPaciente( // Llama al controlador para actualizar paciente
                        id,
                        txtNombres.getText().trim(),
                        txtApellidos.getText().trim(),
                        LocalDate.parse(txtFechaNac.getText().trim()),
                        txtDireccion.getText().trim(),
                        (String) cmbEstado.getSelectedItem()
                );
                refrescarTodo(); // Refresca datos en pantalla
                JOptionPane.showMessageDialog(this, "Paciente modificado."); // Aviso de actualización
            } catch (Exception ex) {
                mostrarError("Error al modificar paciente: " + ex.getMessage()); // Muestra error
            }
        });

        btnEliminar.addActionListener(e -> { // Evento al pulsar Eliminar
            Integer id = obtenerIdSeleccionado(tablaPacientes, modeloPacientes, "paciente"); // Obtiene ID seleccionado
            if (id == null) {
                return;
            }
            if (confirmarEliminacion("¿Deseas eliminar el paciente #" + id + "?")) { // Pide confirmación al usuario
                try {
                    controlador.eliminarPaciente(id); // Llama al controlador para eliminar
                    limpiarCampos(txtNombres, txtApellidos, txtDireccion); // Limpia campos
                    refrescarTodo(); // Refresca tablas
                    JOptionPane.showMessageDialog(this, "Paciente eliminado."); // Confirma eliminación
                } catch (Exception ex) {
                    mostrarError("Error al eliminar paciente: " + ex.getMessage()); // Muestra error
                }
            }
        });

        btnRefrescar.addActionListener(e -> refrescarTodo()); // Refresca al pulsar Actualizar

        // Controles de paginación para pacientes
        btnAnteriorPaciente = new JButton("Anterior");
        btnSiguientePaciente = new JButton("Siguiente");
        lblPaginaPacientes = new JLabel("Página 1 de 1 (Total: 0)");

        btnAnteriorPaciente.addActionListener(e -> {
            if (paginaActualPacientes > 1) {
                paginaActualPacientes--; // Retrocede una página
                cargarPacientes();
            }
        });

        btnSiguientePaciente.addActionListener(e -> {
            long totalRegistros = controlador.contarPacientes();
            int totalPaginas = Math.max(1, (int) Math.ceil((double) totalRegistros / tamanioPaginaPacientes));
            if (paginaActualPacientes < totalPaginas) {
                paginaActualPacientes++; // Avanza una página
                cargarPacientes();
            }
        });

        // Barra inferior única: paginación a la izquierda y Modificar/Eliminar a la derecha
        JPanel barraInferior = new JPanel(new BorderLayout());
        JPanel panelPaginacion = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelPaginacion.add(btnAnteriorPaciente);
        panelPaginacion.add(btnSiguientePaciente);
        panelPaginacion.add(lblPaginaPacientes);

        barraInferior.add(panelPaginacion, BorderLayout.WEST);
        barraInferior.add(crearBarraAccionesTabla(btnModificar, btnEliminar), BorderLayout.EAST);

        panel.add(form, BorderLayout.NORTH); // Coloca formulario arriba
        panel.add(new JScrollPane(tablaPacientes), BorderLayout.CENTER); // Coloca tabla con scroll en el centro
        panel.add(barraInferior, BorderLayout.SOUTH); // Coloca paginación y botones abajo
        return panel; // Retorna panel de pacientes
    }

    // PESTAÑA 2: ODONTÓLOGOS
    private JPanel crearPanelOdontologos() { // Crea la pestaña de gestión de odontólogos
        JPanel panel = new JPanel(new BorderLayout(10, 10)); // Panel principal
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Margen

        JPanel form = new JPanel(new GridLayout(3, 4, 8, 8)); // Formulario en cuadrícula
        JTextField txtNombres = new JTextField(); // Campo nombres
        JTextField txtApellidos = new JTextField(); // Campo apellidos
        JTextField txtFechaNac = new JTextField("1988-03-10"); // Campo fecha nacimiento
        JTextField txtDireccion = new JTextField(); // Campo dirección
        JTextField txtEspecialidad = new JTextField("Odontólogo general"); // Campo especialidad
        JButton btnGuardar = new JButton("Registrar Odontólogo"); // Botón guardar
        JButton btnRefrescar = new JButton("Actualizar"); // Botón actualizar

        form.add(new JLabel("Nombres:")); // Etiqueta nombres
        form.add(txtNombres); // Input nombres
        form.add(new JLabel("Apellidos:")); // Etiqueta apellidos
        form.add(txtApellidos); // Input apellidos

        form.add(new JLabel("Fecha Nac. (AAAA-MM-DD):")); // Etiqueta fecha
        form.add(txtFechaNac); // Input fecha
        form.add(new JLabel("Dirección:")); // Etiqueta dirección
        form.add(txtDireccion); // Input dirección

        form.add(new JLabel("Especialidad:")); // Etiqueta especialidad
        form.add(txtEspecialidad); // Input especialidad
        form.add(btnGuardar); // Botón guardar
        form.add(btnRefrescar); // Botón actualizar

        modeloOdontologos = new DefaultTableModel( // Columnas de tabla odontólogos
                new Object[]{"ID", "Nombres", "Apellidos", "Especialidad", "Dirección"}, 0
        );
        tablaOdontologos = new JTable(modeloOdontologos); // Tabla odontólogos

        tablaOdontologos.getSelectionModel().addListSelectionListener(e -> { // Sincroniza selección con formulario
            int fila = tablaOdontologos.getSelectedRow(); // Fila seleccionada
            if (!e.getValueIsAdjusting() && fila >= 0) { // Fila válida
                txtNombres.setText(String.valueOf(modeloOdontologos.getValueAt(fila, 1))); // Nombres
                txtApellidos.setText(String.valueOf(modeloOdontologos.getValueAt(fila, 2))); // Apellidos
                txtEspecialidad.setText(String.valueOf(modeloOdontologos.getValueAt(fila, 3))); // Especialidad
                txtDireccion.setText(String.valueOf(modeloOdontologos.getValueAt(fila, 4))); // Dirección
            }
        });

        JButton btnModificar = new JButton("Modificar"); // Botón modificar
        JButton btnEliminar = new JButton("Eliminar"); // Botón eliminar

        btnGuardar.addActionListener(e -> { // Registrar odontólogo
            try {
                controlador.registrarOdontologo(
                        txtNombres.getText().trim(),
                        txtApellidos.getText().trim(),
                        LocalDate.parse(txtFechaNac.getText().trim()),
                        txtDireccion.getText().trim(),
                        txtEspecialidad.getText().trim()
                );
                limpiarCampos(txtNombres, txtApellidos, txtDireccion); // Limpia campos
                refrescarTodo(); // Refresca interfaz
                JOptionPane.showMessageDialog(this, "Odontólogo registrado."); // Aviso
            } catch (Exception ex) {
                mostrarError("Error al guardar odontólogo: " + ex.getMessage()); // Error
            }
        });

        btnModificar.addActionListener(e -> { // Modificar odontólogo
            Integer id = obtenerIdSeleccionado(tablaOdontologos, modeloOdontologos, "odontólogo"); // ID seleccionado
            if (id == null) {
                return;
            }
            try {
                controlador.modificarOdontologo(
                        id,
                        txtNombres.getText().trim(),
                        txtApellidos.getText().trim(),
                        LocalDate.parse(txtFechaNac.getText().trim()),
                        txtDireccion.getText().trim(),
                        txtEspecialidad.getText().trim()
                );
                refrescarTodo(); // Refresca interfaz
                JOptionPane.showMessageDialog(this, "Odontólogo modificado."); // Aviso
            } catch (Exception ex) {
                mostrarError("Error al modificar odontólogo: " + ex.getMessage()); // Error
            }
        });

        btnEliminar.addActionListener(e -> { // Eliminar odontólogo
            Integer id = obtenerIdSeleccionado(tablaOdontologos, modeloOdontologos, "odontólogo"); // ID seleccionado
            if (id == null) {
                return;
            }
            if (confirmarEliminacion("¿Deseas eliminar el odontólogo #" + id + "?")) { // Confirmación
                try {
                    controlador.eliminarOdontologo(id); // Elimina vía controlador
                    limpiarCampos(txtNombres, txtApellidos, txtDireccion); // Limpia campos
                    refrescarTodo(); // Refresca interfaz
                    JOptionPane.showMessageDialog(this, "Odontólogo eliminado."); // Aviso
                } catch (Exception ex) {
                    mostrarError("Error al eliminar odontólogo: " + ex.getMessage()); // Error
                }
            }
        });

        btnRefrescar.addActionListener(e -> refrescarTodo()); // Refrescar

        panel.add(form, BorderLayout.NORTH); // Formulario arriba
        panel.add(new JScrollPane(tablaOdontologos), BorderLayout.CENTER); // Tabla al centro
        panel.add(crearBarraAccionesTabla(btnModificar, btnEliminar), BorderLayout.SOUTH); // Botones abajo
        return panel; // Retorna panel
    }

    // PESTAÑA 3: CITAS MÉDICAS
    private JPanel crearPanelCitas() { // Crea la pestaña de citas médicas
        JPanel panel = new JPanel(new BorderLayout(10, 10)); // Panel principal
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Margen

        JPanel form = new JPanel(new GridLayout(3, 4, 8, 8)); // Formulario de cita
        cmbPacienteCita = new JComboBox<>(); // Combo paciente
        cmbOdontologoCita = new JComboBox<>(); // Combo odontólogo
        configurarRendererPaciente(cmbPacienteCita); // Formatea texto visible del paciente
        configurarRendererOdontologo(cmbOdontologoCita); // Formatea texto visible del odontólogo

        JTextField txtFecha = new JTextField(LocalDate.now().toString()); // Campo fecha cita
        JTextField txtHora = new JTextField("15:00"); // Campo hora cita
        JComboBox<String> cmbEstado = new JComboBox<>(new String[]{ // Combo estado cita
            "Cita confirmada", "Por confirmar", "Cita cancelada"
        });
        JComboBox<String> cmbFiltro = new JComboBox<>(new String[]{ // Combo filtro por estado
            "Todas", "Cita confirmada", "Por confirmar", "Cita cancelada"
        });
        JButton btnAgendar = new JButton("Agendar Cita"); // Botón agendar
        JButton btnFiltrar = new JButton("Filtrar / Refrescar"); // Botón filtrar

        form.add(new JLabel("Paciente:")); // Etiqueta paciente
        form.add(cmbPacienteCita); // Combo paciente
        form.add(new JLabel("Odontólogo:")); // Etiqueta odontólogo
        form.add(cmbOdontologoCita); // Combo odontólogo

        form.add(new JLabel("Fecha (AAAA-MM-DD):")); // Etiqueta fecha
        form.add(txtFecha); // Input fecha
        form.add(new JLabel("Hora (HH:MM):")); // Etiqueta hora
        form.add(txtHora); // Input hora

        form.add(new JLabel("Estado:")); // Etiqueta estado
        form.add(cmbEstado); // Combo estado
        form.add(btnAgendar); // Botón agendar

        JPanel barraFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT)); // Barra inferior del encabezado
        barraFiltro.add(new JLabel("Filtrar por estado:")); // Etiqueta filtro
        barraFiltro.add(cmbFiltro); // Combo filtro
        barraFiltro.add(btnFiltrar); // Botón filtrar

        JPanel norte = new JPanel(new BorderLayout()); // Agrupa formulario y filtro arriba
        norte.add(form, BorderLayout.CENTER); // Formulario
        norte.add(barraFiltro, BorderLayout.SOUTH); // Filtro

        modeloCitas = new DefaultTableModel( // Columnas de la tabla citas
                new Object[]{"ID", "Fecha", "Hora", "Estado", "Paciente", "Odontólogo", "ID Historia"}, 0
        );
        tablaCitas = new JTable(modeloCitas); // Tabla citas

        tablaCitas.getSelectionModel().addListSelectionListener(e -> { // Pasa datos de fila seleccionada a campos
            int fila = tablaCitas.getSelectedRow(); // Fila seleccionada
            if (!e.getValueIsAdjusting() && fila >= 0) { // Fila válida
                txtFecha.setText(String.valueOf(modeloCitas.getValueAt(fila, 1))); // Fecha
                txtHora.setText(String.valueOf(modeloCitas.getValueAt(fila, 2))); // Hora
                cmbEstado.setSelectedItem(String.valueOf(modeloCitas.getValueAt(fila, 3))); // Estado
            }
        });

        JButton btnModificar = new JButton("Modificar"); // Botón modificar
        JButton btnEliminar = new JButton("Eliminar"); // Botón eliminar

        btnAgendar.addActionListener(e -> { // Agendar cita
            try {
                Paciente selPac = (Paciente) cmbPacienteCita.getSelectedItem(); // Paciente seleccionado
                Odontologo selOd = (Odontologo) cmbOdontologoCita.getSelectedItem(); // Odontólogo seleccionado
                if (selPac == null || selOd == null) { // Valida selección
                    mostrarError("Debes seleccionar un paciente y un odontólogo.");
                    return;
                }

                controlador.agendarCita( // Llama al controlador para agendar
                        selPac.getId(),
                        selOd.getId(),
                        LocalDate.parse(txtFecha.getText().trim()),
                        LocalTime.parse(txtHora.getText().trim()),
                        (String) cmbEstado.getSelectedItem()
                );

                refrescarTodo(); // Refresca tablas y combos
                JOptionPane.showMessageDialog(this, "Cita médica agendada."); // Aviso
            } catch (Exception ex) {
                mostrarError("Error al agendar cita: " + ex.getMessage()); // Error
            }
        });

        btnModificar.addActionListener(e -> { // Modificar cita
            Integer id = obtenerIdSeleccionado(tablaCitas, modeloCitas, "cita médica"); // ID de cita
            if (id == null) {
                return;
            }
            Paciente selPac = (Paciente) cmbPacienteCita.getSelectedItem(); // Paciente seleccionado
            Odontologo selOd = (Odontologo) cmbOdontologoCita.getSelectedItem(); // Odontólogo seleccionado
            if (selPac == null || selOd == null) { // Valida selección
                mostrarError("Selecciona paciente y odontólogo.");
                return;
            }
            try {
                controlador.modificarCita( // Actualiza cita vía controlador
                        id,
                        selPac.getId(),
                        selOd.getId(),
                        LocalDate.parse(txtFecha.getText().trim()),
                        LocalTime.parse(txtHora.getText().trim()),
                        (String) cmbEstado.getSelectedItem()
                );
                refrescarTodo(); // Refresca pantalla
                JOptionPane.showMessageDialog(this, "Cita médica modificada."); // Aviso
            } catch (Exception ex) {
                mostrarError("Error al modificar cita: " + ex.getMessage()); // Error
            }
        });

        btnEliminar.addActionListener(e -> { // Eliminar cita
            Integer id = obtenerIdSeleccionado(tablaCitas, modeloCitas, "cita médica"); // ID de cita
            if (id == null) {
                return;
            }
            if (confirmarEliminacion("¿Deseas eliminar la cita #" + id + "?")) { // Confirmación
                try {
                    controlador.eliminarCita(id); // Elimina vía controlador
                    refrescarTodo(); // Refresca pantalla
                    JOptionPane.showMessageDialog(this, "Cita médica eliminada."); // Aviso
                } catch (Exception ex) {
                    mostrarError("Error al eliminar cita: " + ex.getMessage()); // Error
                }
            }
        });

        btnFiltrar.addActionListener(e -> cargarCitas((String) cmbFiltro.getSelectedItem())); // Filtra citas

        panel.add(norte, BorderLayout.NORTH); // Encabezado arriba
        panel.add(new JScrollPane(tablaCitas), BorderLayout.CENTER); // Tabla al centro
        panel.add(crearBarraAccionesTabla(btnModificar, btnEliminar), BorderLayout.SOUTH); // Botones abajo
        return panel; // Retorna panel
    }

    // PESTAÑA 4: HISTORIAS CLÍNICAS
    private JPanel crearPanelHistorias() { // Crea la pestaña de historias clínicas
        JPanel panel = new JPanel(new BorderLayout(10, 10)); // Panel principal
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Margen

        JPanel form = new JPanel(new GridLayout(2, 4, 8, 8)); // Formulario de historia clínica
        cmbPacienteHistoria = new JComboBox<>(); // Combo paciente
        configurarRendererPaciente(cmbPacienteHistoria); // Formato de texto del paciente
        JTextField txtMotivo = new JTextField(); // Campo motivo consulta
        JTextField txtDiagnostico = new JTextField(); // Campo diagnóstico
        JButton btnGuardarPorPaciente = new JButton("Guardar por Paciente"); // Botón guardar por paciente

        form.add(new JLabel("Paciente:")); // Etiqueta paciente
        form.add(cmbPacienteHistoria); // Combo paciente
        form.add(new JLabel("Motivo Consulta:")); // Etiqueta motivo
        form.add(txtMotivo); // Input motivo

        form.add(new JLabel("Diagnóstico:")); // Etiqueta diagnóstico
        form.add(txtDiagnostico); // Input diagnóstico
        form.add(new JLabel("")); // Espacio vacío de cuadrícula
        form.add(btnGuardarPorPaciente); // Botón guardar

        modeloHistorias = new DefaultTableModel( // Columnas tabla historias clínicas
                new Object[]{"ID Historia", "Paciente", "Fecha", "Motivo Consulta", "Diagnóstico"}, 0
        );
        tablaHistorias = new JTable(modeloHistorias); // Tabla historias clínicas

        tablaHistorias.getSelectionModel().addListSelectionListener(e -> { // Copia motivo y diagnóstico de la fila elegida
            int fila = tablaHistorias.getSelectedRow(); // Fila elegida
            if (!e.getValueIsAdjusting() && fila >= 0) { // Fila válida
                txtMotivo.setText(String.valueOf(modeloHistorias.getValueAt(fila, 3))); // Motivo
                txtDiagnostico.setText(String.valueOf(modeloHistorias.getValueAt(fila, 4))); // Diagnóstico
            }
        });

        JButton btnModificar = new JButton("Modificar"); // Botón modificar
        JButton btnEliminar = new JButton("Eliminar"); // Botón eliminar

        btnGuardarPorPaciente.addActionListener(e -> { // Guarda o actualiza historia del paciente elegido
            try {
                Paciente selPac = (Paciente) cmbPacienteHistoria.getSelectedItem(); // Paciente seleccionado
                if (selPac == null) { // Valida selección
                    mostrarError("Selecciona un paciente.");
                    return;
                }

                controlador.guardarOActualizarHistoria( // Llama al controlador
                        selPac.getId(),
                        txtMotivo.getText().trim(),
                        txtDiagnostico.getText().trim()
                );

                limpiarCampos(txtMotivo, txtDiagnostico); // Limpia campos
                cargarHistorias(); // Recarga tabla de historias
                JOptionPane.showMessageDialog(this, "Historia clínica guardada."); // Aviso
            } catch (Exception ex) {
                mostrarError("Error al guardar historia clínica: " + ex.getMessage()); // Error
            }
        });

        btnModificar.addActionListener(e -> { // Modifica historia clínica por ID de fila
            Integer id = obtenerIdSeleccionado(tablaHistorias, modeloHistorias, "historia clínica"); // ID historia
            if (id == null) {
                return;
            }
            try {
                controlador.modificarHistoriaClinica( // Actualiza vía controlador
                        id,
                        LocalDate.now(),
                        txtMotivo.getText().trim(),
                        txtDiagnostico.getText().trim()
                );
                limpiarCampos(txtMotivo, txtDiagnostico); // Limpia campos
                cargarHistorias(); // Recarga tabla
                JOptionPane.showMessageDialog(this, "Historia clínica modificada."); // Aviso
            } catch (Exception ex) {
                mostrarError("Error al modificar historia clínica: " + ex.getMessage()); // Error
            }
        });

        btnEliminar.addActionListener(e -> { // Elimina historia clínica seleccionada
            Integer id = obtenerIdSeleccionado(tablaHistorias, modeloHistorias, "historia clínica"); // ID historia
            if (id == null) {
                return;
            }
            if (confirmarEliminacion("¿Deseas eliminar la historia clínica #" + id + "?")) { // Confirmación
                try {
                    controlador.eliminarHistoriaClinica(id); // Elimina vía controlador
                    limpiarCampos(txtMotivo, txtDiagnostico); // Limpia campos
                    cargarHistorias(); // Recarga tabla
                    JOptionPane.showMessageDialog(this, "Historia clínica eliminada."); // Aviso
                } catch (Exception ex) {
                    mostrarError("Error al eliminar historia clínica: " + ex.getMessage()); // Error
                }
            }
        });

        panel.add(form, BorderLayout.NORTH); // Formulario arriba
        panel.add(new JScrollPane(tablaHistorias), BorderLayout.CENTER); // Tabla al centro
        panel.add(crearBarraAccionesTabla(btnModificar, btnEliminar), BorderLayout.SOUTH); // Botones abajo
        return panel; // Retorna panel
    }

    // PESTAÑA 5: TRATAMIENTOS
    private JPanel crearPanelTratamientos() { // Crea la pestaña de tratamientos
        JPanel panel = new JPanel(new BorderLayout(10, 10)); // Panel principal
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Margen

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5)); // Formulario en fila
        cmbCitaTratamiento = new JComboBox<>(); // Combo citas médicas
        configurarRendererCita(cmbCitaTratamiento); // Formatea texto de la cita
        JTextField txtDescripcion = new JTextField(20); // Campo descripción
        JTextField txtCosto = new JTextField("50.0", 7); // Campo costo
        JComboBox<String> cmbEstado = new JComboBox<>(new String[]{ // Combo estado tratamiento
            "En proceso", "Finalizado"
        });
        JButton btnGuardar = new JButton("Agregar Tratamiento"); // Botón agregar

        form.add(new JLabel("Cita:")); // Etiqueta cita
        form.add(cmbCitaTratamiento); // Combo cita
        form.add(new JLabel("Descripción:")); // Etiqueta descripción
        form.add(txtDescripcion); // Input descripción
        form.add(new JLabel("Costo:")); // Etiqueta costo
        form.add(txtCosto); // Input costo
        form.add(new JLabel("Estado:")); // Etiqueta estado
        form.add(cmbEstado); // Combo estado
        form.add(btnGuardar); // Botón guardar

        modeloTratamientos = new DefaultTableModel( // Columnas tabla tratamientos
                new Object[]{"ID", "Cita", "Descripción", "Costo", "Estado"}, 0
        );
        tablaTratamientos = new JTable(modeloTratamientos); // Tabla tratamientos

        tablaTratamientos.getSelectionModel().addListSelectionListener(e -> { // Copia fila elegida a los campos
            int fila = tablaTratamientos.getSelectedRow(); // Fila seleccionada
            if (!e.getValueIsAdjusting() && fila >= 0) { // Fila válida
                txtDescripcion.setText(String.valueOf(modeloTratamientos.getValueAt(fila, 2))); // Descripción
                txtCosto.setText(String.valueOf(modeloTratamientos.getValueAt(fila, 3))); // Costo
                cmbEstado.setSelectedItem(String.valueOf(modeloTratamientos.getValueAt(fila, 4))); // Estado
            }
        });

        JButton btnModificar = new JButton("Modificar"); // Botón modificar
        JButton btnEliminar = new JButton("Eliminar"); // Botón eliminar

        btnGuardar.addActionListener(e -> { // Guardar tratamiento
            try {
                CitaMedica selCita = (CitaMedica) cmbCitaTratamiento.getSelectedItem(); // Cita seleccionada
                if (selCita == null) { // Valida cita
                    mostrarError("Selecciona una cita médica.");
                    return;
                }

                controlador.registrarTratamiento( // Registra vía controlador
                        selCita.getId(),
                        txtDescripcion.getText().trim(),
                        Double.parseDouble(txtCosto.getText().trim()),
                        (String) cmbEstado.getSelectedItem()
                );

                limpiarCampos(txtDescripcion); // Limpia descripción
                cargarTratamientos(); // Recarga tabla
                JOptionPane.showMessageDialog(this, "Tratamiento guardado."); // Aviso
            } catch (Exception ex) {
                mostrarError("Error al guardar tratamiento: " + ex.getMessage()); // Error
            }
        });

        btnModificar.addActionListener(e -> { // Modificar tratamiento
            Integer id = obtenerIdSeleccionado(tablaTratamientos, modeloTratamientos, "tratamiento"); // ID tratamiento
            if (id == null) {
                return;
            }
            CitaMedica selCita = (CitaMedica) cmbCitaTratamiento.getSelectedItem(); // Cita seleccionada
            if (selCita == null) { // Valida cita
                mostrarError("Selecciona una cita médica.");
                return;
            }
            try {
                controlador.modificarTratamiento( // Modifica vía controlador
                        id,
                        selCita.getId(),
                        txtDescripcion.getText().trim(),
                        Double.parseDouble(txtCosto.getText().trim()),
                        (String) cmbEstado.getSelectedItem()
                );
                limpiarCampos(txtDescripcion); // Limpia descripción
                cargarTratamientos(); // Recarga tabla
                JOptionPane.showMessageDialog(this, "Tratamiento modificado."); // Aviso
            } catch (Exception ex) {
                mostrarError("Error al modificar tratamiento: " + ex.getMessage()); // Error
            }
        });

        btnEliminar.addActionListener(e -> { // Eliminar tratamiento
            Integer id = obtenerIdSeleccionado(tablaTratamientos, modeloTratamientos, "tratamiento"); // ID tratamiento
            if (id == null) {
                return;
            }
            if (confirmarEliminacion("¿Deseas eliminar el tratamiento #" + id + "?")) { // Confirmación
                try {
                    controlador.eliminarTratamiento(id); // Elimina vía controlador
                    limpiarCampos(txtDescripcion); // Limpia descripción
                    cargarTratamientos(); // Recarga tabla
                    JOptionPane.showMessageDialog(this, "Tratamiento eliminado."); // Aviso
                } catch (Exception ex) {
                    mostrarError("Error al eliminar tratamiento: " + ex.getMessage()); // Error
                }
            }
        });

        panel.add(form, BorderLayout.NORTH); // Formulario arriba
        panel.add(new JScrollPane(tablaTratamientos), BorderLayout.CENTER); // Tabla al centro
        panel.add(crearBarraAccionesTabla(btnModificar, btnEliminar), BorderLayout.SOUTH); // Botones abajo
        return panel; // Retorna panel
    }

    // AUXILIARES DE INTERFAZ
    private JPanel crearBarraAccionesTabla(JButton btnModificar, JButton btnEliminar) { // Crea barra con botones Modificar y Eliminar
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5)); // Alineada a la derecha
        barra.add(btnModificar); // Agrega botón Modificar
        barra.add(btnEliminar); // Agrega botón Eliminar
        return barra; // Retorna barra
    }

    private Integer obtenerIdSeleccionado(JTable tabla, DefaultTableModel modelo, String entidad) { // Lee el ID de la fila elegida
        int fila = tabla.getSelectedRow(); // Índice de fila seleccionada
        if (fila < 0) { // Si no hay fila seleccionada
            mostrarError("Selecciona un registro de " + entidad + " en la tabla."); // Informa al usuario
            return null; // Retorna null
        }
        Object valor = modelo.getValueAt(fila, 0); // Columna 0 contiene el ID
        return valor != null ? Integer.valueOf(valor.toString()) : null; // Convierte a Integer
    }

    private boolean confirmarEliminacion(String mensaje) { // Muestra diálogo de confirmación Sí/No
        int opcion = JOptionPane.showConfirmDialog(
                this, mensaje, "Confirmar eliminación", JOptionPane.YES_NO_OPTION
        );
        return opcion == JOptionPane.YES_OPTION; // Verdadero solo si el usuario elige Sí
    }

    private void limpiarCampos(JTextField... campos) { // Vacía uno o más campos de texto
        for (JTextField campo : campos) { // Recorre cada campo
            campo.setText(""); // Establece texto vacío
        }
    }

    private void refrescarTodo() { // Recarga todas las tablas y combos desde el controlador
        cargarPacientes(); // Actualiza pacientes paginados
        cargarOdontologos(); // Actualiza odontólogos
        cargarCitas("Todas"); // Actualiza citas
        cargarHistorias(); // Actualiza historias clínicas
        cargarTratamientos(); // Actualiza tratamientos
        cargarCombos(); // Actualiza listas desplegables
    }

    private void cargarCombos() { // Pobla los JComboBox con entidades vigentes
        cmbPacienteCita.removeAllItems(); // Limpia combo de pacientes en citas
        cmbPacienteHistoria.removeAllItems(); // Limpia combo de pacientes en historias
        cmbOdontologoCita.removeAllItems(); // Limpia combo de odontólogos
        cmbCitaTratamiento.removeAllItems(); // Limpia combo de citas en tratamientos

        try {
            for (Paciente p : controlador.listarPacientes()) { // Recorre pacientes
                cmbPacienteCita.addItem(p); // Agrega a combo de citas
                cmbPacienteHistoria.addItem(p); // Agrega a combo de historias
            }
            for (Odontologo o : controlador.listarOdontologos()) { // Recorre odontólogos
                cmbOdontologoCita.addItem(o); // Agrega a combo de citas
            }
            for (CitaMedica c : controlador.listarCitasPorEstado("Todas")) { // Recorre citas
                cmbCitaTratamiento.addItem(c); // Agrega a combo de tratamientos
            }
        } catch (Exception ex) {
            mostrarError("Error al cargar listas desplegables: " + ex.getMessage()); // Muestra error
        }
    }

    private void cargarPacientes() { // Llena modeloPacientes aplicando paginación
        modeloPacientes.setRowCount(0); // Limpia filas de la página anterior
        try {
            long totalRegistros = controlador.contarPacientes(); // Total en BD
            int totalPaginas = Math.max(1, (int) Math.ceil((double) totalRegistros / tamanioPaginaPacientes));

            // Si se eliminó el último registro de la última página, ajusta la página actual
            if (paginaActualPacientes > totalPaginas) {
                paginaActualPacientes = totalPaginas;
            }

            List<Paciente> pagina = controlador.listarPacientesPaginado(paginaActualPacientes, tamanioPaginaPacientes);
            for (Paciente p : pagina) {
                modeloPacientes.addRow(new Object[]{
                    p.getId(), p.getNombres(), p.getApellidos(),
                    p.getFechaNacimiento(), p.getDireccion(), p.getEstado()
                });
            }

            lblPaginaPacientes.setText("Página " + paginaActualPacientes + " de " + totalPaginas + " (Total: " + totalRegistros + ")");
            btnAnteriorPaciente.setEnabled(paginaActualPacientes > 1);
            btnSiguientePaciente.setEnabled(paginaActualPacientes < totalPaginas);
        } catch (Exception ex) {
            mostrarError("Error al cargar pacientes: " + ex.getMessage());
        }
    }

    private void cargarOdontologos() { // Llena modeloOdontologos
        modeloOdontologos.setRowCount(0); // Limpia filas
        try {
            for (Odontologo o : controlador.listarOdontologos()) { // Consulta odontólogos
                modeloOdontologos.addRow(new Object[]{ // Agrega fila
                    o.getId(), o.getNombres(), o.getApellidos(), o.getEspecialidad(), o.getDireccion()
                });
            }
        } catch (Exception ex) {
            mostrarError("Error al cargar odontólogos: " + ex.getMessage()); // Error
        }
    }

    private void cargarCitas(String filtroEstado) { // Llena modeloCitas según filtro
        modeloCitas.setRowCount(0); // Limpia filas
        try {
            List<CitaMedica> lista = controlador.listarCitasPorEstado(filtroEstado); // Consulta citas
            for (CitaMedica c : lista) { // Recorre citas
                String pac = c.getPaciente() != null // Formatea nombre completo del paciente
                        ? c.getPaciente().getNombres() + " " + c.getPaciente().getApellidos() : "-";
                String od = c.getOdontologo() != null // Formatea nombre completo del odontólogo
                        ? c.getOdontologo().getNombres() + " " + c.getOdontologo().getApellidos() : "-";
                Integer idHc = c.getHistoriaClinica() != null ? c.getHistoriaClinica().getId() : null; // Obtiene ID de historia
                modeloCitas.addRow(new Object[]{ // Agrega fila
                    c.getId(), c.getFecha(), c.getHora(), c.getEstado(), pac, od, idHc
                });
            }
        } catch (Exception ex) {
            mostrarError("Error al cargar citas: " + ex.getMessage()); // Error
        }
    }

    private void cargarHistorias() { // Llena modeloHistorias
        modeloHistorias.setRowCount(0); // Limpia filas
        try {
            for (HistoriaClinica h : controlador.listarHistoriasClinicas()) { // Consulta historias
                String pac = h.getPaciente() != null // Nombre completo del paciente
                        ? h.getPaciente().getNombres() + " " + h.getPaciente().getApellidos() : "-";
                modeloHistorias.addRow(new Object[]{ // Agrega fila
                    h.getId(), pac, h.getFecha(), h.getMotivoConsulta(), h.getDiagnostico()
                });
            }
        } catch (Exception ex) {
            mostrarError("Error al cargar historias clínicas: " + ex.getMessage()); // Error
        }
    }

    private void cargarTratamientos() { // Llena modeloTratamientos
        modeloTratamientos.setRowCount(0); // Limpia filas
        try {
            for (Tratamiento t : controlador.listarTratamientos()) { // Consulta tratamientos
                String citaInfo = t.getCitaMedica() != null // Texto descriptivo de la cita asociada
                        ? "#" + t.getCitaMedica().getId() + " (" + t.getCitaMedica().getFecha() + ")" : "-";
                modeloTratamientos.addRow(new Object[]{ // Agrega fila
                    t.getId(), citaInfo, t.getDescripcion(), t.getCosto(), t.getEstado()
                });
            }
        } catch (Exception ex) {
            mostrarError("Error al cargar tratamientos: " + ex.getMessage()); // Error
        }
    }

    private void configurarRendererPaciente(JComboBox<Paciente> combo) { // Muestra ID, nombres y apellidos en el combo
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Paciente p) { // Verifica tipo Paciente
                    setText(p.getId() + " - " + p.getNombres() + " " + p.getApellidos()); // Texto mostrado
                }
                return this; // Retorna celda renderizada
            }
        });
    }

    private void configurarRendererOdontologo(JComboBox<Odontologo> combo) { // Muestra ID, nombre y especialidad
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Odontologo o) { // Verifica tipo Odontologo
                    setText(o.getId() + " - " + o.getNombres() + " " + o.getApellidos() + " (" + o.getEspecialidad() + ")"); // Texto mostrado
                }
                return this; // Retorna celda
            }
        });
    }

    private void configurarRendererCita(JComboBox<CitaMedica> combo) { // Muestra ID, fecha y hora de la cita
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof CitaMedica c) { // Verifica tipo CitaMedica
                    setText("Cita #" + c.getId() + " - " + c.getFecha() + " " + c.getHora()); // Texto mostrado
                }
                return this; // Retorna celda
            }
        });
    }

    private void mostrarError(String mensaje) { // Muestra un diálogo de error
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE); // Ventana de error
    }
}