# LlanquihueTourApp — Semana 8

Aplicación Java para gestionar personas, guías, vehículos y colaboradores externos de Llanquihue Tour. Evolución del proyecto de Semana 5: conserva la carga CSV, las clases originales y el menú de consola; añade una interfaz común, colección polimórfica y formularios Swing.

## Estructura
- `model`: Persona (superclase), Cliente, Empleado y ColaboradorExterno (subclases directas), GuiaTuristico (subclase de Empleado), Direccion (composición), Vehiculo y Registrable (contrato `String mostrarResumen()`).
- `data`: GestorEntidades administra `ArrayList<Registrable>`, evita duplicados, recorre con for-each, aplica instanceof y genera resúmenes específicos.
- `ui`: VentanaPrincipal (JFrame y formularios JOptionPane para guías, vehículos y colaboradores).
- `service`: RegistroPersonasService conserva lectura CSV y búsquedas de Semana 5.
- `util`: Validaciones reutilizables.
- `app`: Main inicia la GUI; MainConsola conserva el menú anterior.
- `data/personas.csv`: cinco registros iniciales ficticios.
- `tests`: prueba de carga, polimorfismo, filtros y validaciones.

## Ejecutar en IntelliJ IDEA
1. Abrir la carpeta del proyecto y configurar JDK 11 o superior.
2. Marcar `src` como Sources Root si no se reconoce automáticamente.
3. Ejecutar `app.Main`, con directorio de trabajo en la raíz del proyecto (donde está `data`).
4. Usar los botones para agregar entidades y el selector para filtrar. Los registros nuevos se conservan en memoria durante la sesión; no se modifica el CSV.
5. Para usar el menú anterior, ejecutar `app.MainConsola` o pasar `--consola` a Main.

## Compilar desde terminal (Linux/macOS/Git Bash)
```sh
mkdir -p out
javac --release 11 -encoding UTF-8 -d out $(find src tests -name '*.java')
java -cp out app.Main
java -cp out PruebaSemana8
```

## Demostración
Registrar vehículo ABCD12, modelo Minibus, capacidad 15; filtrar Vehículo. Registrar un guía con RUT distinto de los existentes, datos de contacto y dirección, salario 900000, fecha 2026-12-01, idioma Español, especialidad Turismo lacustre, experiencia 3. Filtrar Guía. Registrar un colaborador y mostrar Todos. Intentar repetir la patente para demostrar validación.