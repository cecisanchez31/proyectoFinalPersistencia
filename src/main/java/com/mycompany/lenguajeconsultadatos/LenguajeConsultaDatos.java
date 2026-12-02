package com.mycompany.lenguajeconsultadatos; // Paquete principal del proyecto

import com.clinica.Controlador.ClinicaControlador; // Controlador MVC
import com.clinica.Vista.OralCorpFrame; // Ventana principal Swing
import jakarta.persistence.EntityManagerFactory; // Fábrica de persistencia JPA
import jakarta.persistence.Persistence; // Cargador de persistence.xml
import javax.swing.SwingUtilities; // Utilidades del hilo de interfaz Swing

public class LenguajeConsultaDatos { // Clase de arranque de la aplicación

    public static void main(String[] args) { // Método principal de ejecución
        EntityManagerFactory emf = Persistence.createEntityManagerFactory( // Crea fábrica JPA según persistence.xml
                "com.mycompany_LenguajeConsultaDatos_jar_1.0-SNAPSHOTPU" // Nombre de la unidad de persistencia
        );
        ClinicaControlador controlador = new ClinicaControlador(emf); // Instancia el controlador con la fábrica JPA

        SwingUtilities.invokeLater(() -> { // Ejecuta la creación y apertura de la GUI en el hilo EDT de Swing
            OralCorpFrame frame = new OralCorpFrame(controlador); // Crea la ventana principal
            frame.setVisible(true); // Muestra la ventana en pantalla
        });
    }
}