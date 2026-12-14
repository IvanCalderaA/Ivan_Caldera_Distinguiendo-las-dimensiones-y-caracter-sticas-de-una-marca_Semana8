import data.GestorEntidades;
import model.*;
import service.RegistroPersonasService;

public class PruebaSemana8 {
    private static void verificar(boolean condicion) {
        if (!condicion) throw new AssertionError("Prueba fallida");
    }
    public static void main(String[] args) throws Exception {
        RegistroPersonasService servicio = new RegistroPersonasService();
        verificar(servicio.cargarDesdeCsv("data/personas.csv") == 5);
        GestorEntidades gestor = new GestorEntidades();
        for (Persona p : servicio.listarTodos()) gestor.agregar(p);
        gestor.agregar(new Vehiculo("ABCD12", "Minibus", 15));
        gestor.agregar(new ColaboradorExterno("TEST-1", "Ana", "Test", "123", "ana@example.com", new Direccion("Calle", "1", "Puerto Varas", "Los Lagos"), "Transporte", "Empresa"));
        verificar(gestor.listar().size() == 7);
        verificar(gestor.resumen("Guía").contains("Experiencia: 9"));
        verificar(gestor.resumen("Vehículo").contains("grupos grandes"));
        verificar(gestor.resumen("Colaborador").contains("Coordinar servicio externo"));
        try { gestor.agregar(new Vehiculo("abcd12", "Otro", 2)); throw new AssertionError(); } catch (IllegalArgumentException esperado) { }
        try { new Vehiculo("TEST", "Otro", 0); throw new AssertionError(); } catch (IllegalArgumentException esperado) { }
        System.out.println("Pruebas Semana 8 correctas.");
    }
}
