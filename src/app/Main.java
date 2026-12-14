package app;

import data.GestorEntidades;
import model.Persona;
import service.RegistroPersonasService;
import ui.VentanaPrincipal;
import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--consola")) {
            MainConsola.main(java.util.Arrays.copyOfRange(args, 1, args.length));
            return;
        }
        GestorEntidades gestor = new GestorEntidades();
        RegistroPersonasService servicio = new RegistroPersonasService();
        String aviso = null;
        try {
            servicio.cargarDesdeCsv(args.length > 0 ? args[0] : "data/personas.csv");
            for (Persona persona : servicio.listarTodos()) gestor.agregar(persona);
        } catch (IOException ex) {
            aviso = "No se pudo cargar el CSV. Puedes ingresar registros manualmente. " + ex.getMessage();
        }
        final String mensaje = aviso;
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal(gestor);
            ventana.setVisible(true);
            if (mensaje != null) JOptionPane.showMessageDialog(ventana, mensaje);
        });
    }
}
