package dominio;

import java.util.UUID;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Asignatura {
    // 1. Atributos con 4. Modificadores de acceso (private)
    private UUID idAsignatura; // 8. Tipo de dato UUID
    private String nombre; // 8. Tipo de dato String
    private int creditos; // 8. Tipo de dato int
    private double notaPromedio; // 8. Tipo de dato double
    private boolean esObligatoria; // 8. Tipo de dato boolean
    private Object materialExtra; // 8. Tipo de dato Object
    private LocalDate fechaInicio; // 8. Tipo de dato LocalDate (Fecha)

    // 9. Constructor por defecto
    public Asignatura() {
        // Inicialización con valores por defecto
        this.idAsignatura = UUID.randomUUID();
        this.nombre = "Sin asignar";
        this.creditos = 0;
        this.notaPromedio = 0.0;
        this.esObligatoria = false;
        this.materialExtra = "Sin material extra";
        this.fechaInicio = LocalDate.now(); // Fecha actual
    }

    // Constructor parametrizado (uso de 10. this)
    public Asignatura(String nombre, int creditos, double notaPromedio, boolean esObligatoria, Object materialExtra,
            LocalDate fechaInicio) {
        this.idAsignatura = UUID.randomUUID(); // Autogenerado
        this.nombre = nombre;
        this.creditos = creditos;
        this.notaPromedio = notaPromedio;
        this.esObligatoria = esObligatoria;
        this.materialExtra = materialExtra;
        this.fechaInicio = fechaInicio;
    }

    // 5. Encapsulamiento (set/get)
    public UUID getIdAsignatura() {
        return idAsignatura;
    }

    public void setIdAsignatura(UUID idAsignatura) {
        this.idAsignatura = idAsignatura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public double getNotaPromedio() {
        return notaPromedio;
    }

    public void setNotaPromedio(double notaPromedio) {
        this.notaPromedio = notaPromedio;
    }

    public boolean isEsObligatoria() {
        return esObligatoria;
    }

    public void setEsObligatoria(boolean esObligatoria) {
        this.esObligatoria = esObligatoria;
    }

    public Object getMaterialExtra() {
        return materialExtra;
    }

    public void setMaterialExtra(Object materialExtra) {
        this.materialExtra = materialExtra;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    // Lectura de datos desde la propia clase de dominio
    public void leerDatos(Scanner scanner) {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("\n--- LECTURA DE DATOS PARA ASIGNATURA ---");
        System.out.print("Ingrese el nombre de la asignatura (String): ");
        this.nombre = scanner.nextLine();

        System.out.print("Ingrese los créditos de la asignatura (int): ");
        this.creditos = Integer.parseInt(scanner.nextLine());

        System.out.print("Ingrese la nota promedio actual (double): ");
        this.notaPromedio = Double.parseDouble(scanner.nextLine());

        System.out.print("¿Es una asignatura obligatoria? (true/false) (boolean): ");
        this.esObligatoria = Boolean.parseBoolean(scanner.nextLine());

        System.out.print("Ingrese nombre del material extra o presione enter para null (Object): ");
        String objInput = scanner.nextLine();
        this.materialExtra = objInput.isEmpty() ? null : objInput;

        System.out.print("Ingrese fecha de inicio de la asignatura (dd/MM/yyyy) (LocalDate): ");
        this.fechaInicio = LocalDate.parse(scanner.nextLine(), dateFormatter);
    }

    // 2. Métodos void y 7. Escritura de datos (metodo escribirDatos)
    public void escribirDatos() {
        System.out.println("--- Datos de la Asignatura ---");
        System.out.println("ID: " + this.idAsignatura);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Créditos: " + this.creditos);
        System.out.println("Nota Promedio: " + this.notaPromedio);
        System.out.println("Es Obligatoria: " + (this.esObligatoria ? "Sí" : "No"));
        System.out.println("Material Extra: " + (this.materialExtra != null ? this.materialExtra.toString() : "null"));
        System.out.println("Fecha de Inicio: " + this.fechaInicio);
        System.out.println("------------------------------");
    }
}
