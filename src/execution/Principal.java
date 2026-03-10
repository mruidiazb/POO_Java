package execution;

import dominio.Asignatura;
import dominio.Estudiante;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== BIENVENIDO AL SISTEMA ACADÉMICO ===");

        demostrarConstructorPorDefecto();

        // 1. Instanciación explícita (NEW) desde el main
        Estudiante nuevoEstudiante = new Estudiante();
        // Llamada al método propio para leer los datos
        nuevoEstudiante.leerDatos(scanner);

        Asignatura nuevaAsignatura = new Asignatura();
        // Llamada al método propio para leer los datos
        nuevaAsignatura.leerDatos(scanner);

        // 4. Procesamiento
        System.out.println("\n--- 4. ASIGNACIÓN Y SALIDA DE DATOS ---");
        nuevoEstudiante.matricularEnAsignatura(nuevaAsignatura);

        System.out.println("\nImprimiendo los datos completos almacenados...");
        // Llamada al método propio para escribir (mostrar) los datos
        nuevoEstudiante.escribirDatos();

        scanner.close();
        System.out.println("--- Ejecución finalizada ---");
    }

    private static void demostrarConstructorPorDefecto() {
        System.out.println("\n--- 1. USO DE CONSTRUCTOR POR DEFECTO ---");
        System.out.println("Creando estudiante anónimo...");
        Estudiante estudianteAnonimo = new Estudiante();
        estudianteAnonimo.escribirDatos();
    }
}
