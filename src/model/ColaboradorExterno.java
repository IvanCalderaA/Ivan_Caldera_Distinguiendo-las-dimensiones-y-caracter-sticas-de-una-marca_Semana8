package model;

import util.Validaciones;

/** Tercera subclase directa de Persona, junto a Cliente y Empleado. */
public class ColaboradorExterno extends Persona {
    private final String servicio;
    private final String empresa;

    public ColaboradorExterno(String rut, String nombre, String apellido, String telefono,
                              String email, Direccion direccion, String servicio, String empresa) {
        super(rut, nombre, apellido, telefono, email, direccion);
        this.servicio = Validaciones.textoObligatorio(servicio, "servicio");
        this.empresa = Validaciones.textoObligatorio(empresa, "empresa");
    }
    public String getServicio() { return servicio; }
    public String getEmpresa() { return empresa; }
    @Override
    public String mostrarResumen() {
        return "Colaborador: " + getNombre() + " " + getApellido() + " | " + empresa + " | " + servicio;
    }
    @Override
    public String toString() { return mostrarResumen() + " | " + super.toString(); }
}
