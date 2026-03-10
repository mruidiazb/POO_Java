package dominio;

import java.util.UUID;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Estudiante {
    // Atributos privados
    private UUID idEstudiante;
    private long numeroIdentificacion; // 8. Tipo de dato long
    private String nombres;
    private String apellidos;
    private int edad;
    private boolean estaActivo; // 8. Tipo de dato boolean
    private LocalDateTime fechaHoraRegistro; // 8. Tipo de dato fecha y hora
    private Asignatura asignaturaActual; // Relación con Asignatura

    // Constructor por defecto
    public Estudiante() {
        this.idEstudiante = UUID.randomUUID();
        this.numeroIdentificacion = 9999999999L;
        this.nombres = "John";
        this.apellidos = "Doe";
        this.edad = 18;
        this.estaActivo = true;
        this.fechaHoraRegistro = LocalDateTime.now(); // Fecha y hora actuales
    }

    // Constructor parametrizado
    public Estudiante(long numeroIdentificacion, String nombres, String apellidos, int edad, boolean estaActivo,
            LocalDateTime fechaHoraRegistro) {
        this.idEstudiante = UUID.randomUUID();
        this.numeroIdentificacion = numeroIdentificacion;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.edad = edad;
        this.estaActivo = estaActivo;
        this.fechaHoraRegistro = fechaHoraRegistro;
    }

    // Encapsulamiento (Getters y Setters)
    public UUID getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(UUID idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public long getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public void setNumeroIdentificacion(long numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public boolean isEstaActivo() {
        return estaActivo;
    }

    public void setEstaActivo(boolean estaActivo) {
        this.estaActivo = estaActivo;
    }

    public LocalDateTime getFechaHoraRegistro() {
        return fechaHoraRegistro;
    }

    public void setFechaHoraRegistro(LocalDateTime fechaHoraRegistro) {
        this.fechaHoraRegistro = fechaHoraRegistro;
    }

    public Asignatura getAsignaturaActual() {
        return asignaturaActual;
    }

    public void setAsignaturaActual(Asignatura asignaturaActual) {
        this.asignaturaActual = asignaturaActual;
    }

    // 3. Métodos funciones (retornan valor)
    public String obtenerNombreCompleto() {
        return this.nombres + " " + this.apellidos;
    }

    public boolean esMayorDeEdad() {
        return this.edad >= 18;
    }

    // 2. Método void para matriculación
    public void matricularEnAsignatura(Asignatura nuevaAsignatura) {
        this.asignaturaActual = nuevaAsignatura;
        System.out.println("Estudiante " + obtenerNombreCompleto() + " matriculado en: " + nuevaAsignatura.getNombre());
    }

    // Lectura de datos desde la propia clase de dominio
    public void leerDatos(Scanner scanner) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("\n--- LECTURA DE DATOS PARA ESTUDIANTE ---");
        System.out.print("Ingrese el número de identificación (long): ");
        this.numeroIdentificacion = Long.parseLong(scanner.nextLine());

        System.out.print("Ingrese los nombres del estudiante (String): ");
        this.nombres = scanner.nextLine();

        System.out.print("Ingrese los apellidos del estudiante (String): ");
        this.apellidos = scanner.nextLine();

        System.out.print("Ingrese la edad del estudiante (int): ");
        this.edad = Integer.parseInt(scanner.nextLine());

        System.out.print("¿El estudiante está activo? (true/false) (boolean): ");
        this.estaActivo = Boolean.parseBoolean(scanner.nextLine());

        System.out.print("Ingrese fecha y hora de registro (dd/MM/yyyy HH:mm) (LocalDateTime): ");
        this.fechaHoraRegistro = LocalDateTime.parse(scanner.nextLine(), dateTimeFormatter);
    }

    // 7. Escritura de datos (metodo escribirDatos)
    public void escribirDatos() {
        System.out.println("\n==================================");
        System.out.println("       DATOS DEL ESTUDIANTE       ");
        System.out.println("==================================");
        System.out.println("ID Interno (UUID): " + this.idEstudiante);
        System.out.println("Nro. Identificación (long): " + this.numeroIdentificacion);
        System.out.println("Nombre Completo: " + obtenerNombreCompleto());
        System.out.println("Edad: " + this.edad + " (" + (esMayorDeEdad() ? "Mayor de edad" : "Menor de edad") + ")");
        System.out.println("Estado Activo: " + (this.estaActivo ? "Sí" : "No"));
        System.out.println("Fecha y Hora de Registro: " + this.fechaHoraRegistro);

        if (this.asignaturaActual != null) {
            System.out.println("\nAsignatura Actual:");
            this.asignaturaActual.escribirDatos();
        } else {
            System.out.println("El estudiante no tiene asignaturas matriculadas.");
        }
        System.out.println("==================================\n");
    }
}
