package data;

import model.*;
import java.util.ArrayList;
import java.util.List;

/** Colección polimórfica compartida por todos los formularios. */
public class GestorEntidades {
    private final ArrayList<Registrable> entidades = new ArrayList<>();

    public void agregar(Registrable entidad) {
        if (entidad == null) throw new IllegalArgumentException("Entidad obligatoria.");
        for (Registrable existente : entidades) {
            if (entidad instanceof Persona && existente instanceof Persona &&
                ((Persona) entidad).getRut().equalsIgnoreCase(((Persona) existente).getRut())) {
                throw new IllegalArgumentException("Identificador duplicado.");
            }
            if (entidad instanceof Vehiculo && existente instanceof Vehiculo &&
                ((Vehiculo) entidad).getPatente().equalsIgnoreCase(((Vehiculo) existente).getPatente())) {
                throw new IllegalArgumentException("Patente duplicada.");
            }
        }
        entidades.add(entidad);
    }

    public List<Registrable> listar() { return new ArrayList<>(entidades); }

    public String tipo(Registrable entidad) {
        if (entidad instanceof GuiaTuristico) return "Guía";
        if (entidad instanceof Vehiculo) return "Vehículo";
        if (entidad instanceof ColaboradorExterno) return "Colaborador";
        if (entidad instanceof Cliente) return "Cliente";
        if (entidad instanceof Empleado) return "Empleado";
        return "Persona";
    }

    public String resumen(String filtro) {
        StringBuilder salida = new StringBuilder();
        int cantidad = 0;
        for (Registrable entidad : entidades) {
            if (!filtro.equals("Todos") && !tipo(entidad).equals(filtro)) continue;
            cantidad++;
            // Despacho polimórfico: cada clase produce su propio resumen.
            salida.append(entidad.mostrarResumen()).append('\n');
            // instanceof permite aplicar acciones específicas a cada tipo.
            if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;
                salida.append("  Experiencia: ").append(guia.getAniosExperiencia()).append(" años\n");
            } else if (entidad instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) entidad;
                salida.append("  Transporte: ").append(vehiculo.getCapacidad() >= 10 ? "grupos grandes" : "grupos pequeños").append('\n');
            } else if (entidad instanceof ColaboradorExterno) {
                ColaboradorExterno colaborador = (ColaboradorExterno) entidad;
                salida.append("  Coordinar servicio externo: ").append(colaborador.getServicio()).append('\n');
            }
            salida.append('\n');
        }
        return "Registros: " + cantidad + "\n\n" + salida;
    }
}
