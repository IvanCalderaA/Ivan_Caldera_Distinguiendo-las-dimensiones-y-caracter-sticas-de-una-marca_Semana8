package ui;

import data.GestorEntidades;
import model.*;
import javax.swing.*;
import java.awt.*;

/** Formularios Swing para ingresar y visualizar entidades durante la sesión. */
public class VentanaPrincipal extends JFrame {
    private final GestorEntidades gestor;
    private final JTextArea salida = new JTextArea(18, 65);
    private final JComboBox<String> filtro = new JComboBox<>(new String[]{"Todos", "Guía", "Vehículo", "Colaborador", "Cliente", "Empleado", "Persona"});

    public VentanaPrincipal(GestorEntidades gestor) {
        super("Llanquihue Tour - Gestión de entidades");
        this.gestor = gestor;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel botones = new JPanel();
        JButton guia = new JButton("Nuevo guía");
        JButton vehiculo = new JButton("Nuevo vehículo");
        JButton colaborador = new JButton("Nuevo colaborador");
        guia.addActionListener(e -> ingresarPersona(true));
        vehiculo.addActionListener(e -> ingresarVehiculo());
        colaborador.addActionListener(e -> ingresarPersona(false));
        botones.add(guia); botones.add(vehiculo); botones.add(colaborador);
        botones.add(new JLabel("Filtrar:")); botones.add(filtro);
        filtro.addActionListener(e -> actualizar());
        salida.setEditable(false);
        salida.setLineWrap(true);
        salida.setWrapStyleWord(true);
        add(botones, BorderLayout.NORTH);
        add(new JScrollPane(salida), BorderLayout.CENTER);
        add(new JLabel("  Los nuevos registros se mantienen durante esta sesión."), BorderLayout.SOUTH);
        actualizar();
        pack();
        setLocationRelativeTo(null);
    }

    private void actualizar() {
        salida.setText(gestor.resumen((String) filtro.getSelectedItem()));
        salida.setCaretPosition(0);
    }

    private String[] formulario(String titulo, String... etiquetas) {
        JPanel panel = new JPanel(new GridLayout(0, 2, 6, 4));
        JTextField[] campos = new JTextField[etiquetas.length];
        for (int i = 0; i < etiquetas.length; i++) {
            panel.add(new JLabel(etiquetas[i]));
            campos[i] = new JTextField(18);
            panel.add(campos[i]);
        }
        if (JOptionPane.showConfirmDialog(this, panel, titulo, JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return null;
        String[] datos = new String[campos.length];
        for (int i = 0; i < campos.length; i++) datos[i] = campos[i].getText().trim();
        return datos;
    }

    private void ingresarVehiculo() {
        String[] d = formulario("Registrar vehículo", "Patente", "Modelo", "Capacidad (pasajeros)");
        if (d == null) return;
        try {
            guardar(new Vehiculo(d[0], d[1], Integer.parseInt(d[2])));
        } catch (IllegalArgumentException ex) { error(ex); }
    }

    private void ingresarPersona(boolean guia) {
        String[] d = guia ? formulario("Registrar guía", "RUT", "Nombre", "Apellido", "Teléfono", "Email", "Calle", "Número", "Ciudad", "Región", "Salario", "Fecha ingreso", "Idiomas", "Especialidad", "Años experiencia")
                : formulario("Registrar colaborador", "RUT", "Nombre", "Apellido", "Teléfono", "Email", "Calle", "Número", "Ciudad", "Región", "Servicio", "Empresa");
        if (d == null) return;
        try {
            Direccion direccion = new Direccion(d[5], d[6], d[7], d[8]);
            if (guia) {
                guardar(new GuiaTuristico(d[0], d[1], d[2], d[3], d[4], direccion, Double.parseDouble(d[9]), d[10], d[11], d[12], Integer.parseInt(d[13])));
            } else {
                guardar(new ColaboradorExterno(d[0], d[1], d[2], d[3], d[4], direccion, d[9], d[10]));
            }
        } catch (IllegalArgumentException ex) { error(ex); }
    }

    private void guardar(Registrable entidad) {
        gestor.agregar(entidad);
        filtro.setSelectedItem("Todos");
        actualizar();
        JOptionPane.showMessageDialog(this, entidad.mostrarResumen(), "Registro agregado", JOptionPane.INFORMATION_MESSAGE);
    }

    private void error(IllegalArgumentException ex) {
        String mensaje = ex instanceof NumberFormatException ? "Ingresa valores numéricos válidos." : ex.getMessage();
        JOptionPane.showMessageDialog(this, mensaje, "Datos incorrectos", JOptionPane.ERROR_MESSAGE);
    }
}
