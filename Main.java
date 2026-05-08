import java.util.ArrayList;
import java.util.Scanner;

class Estudiante {

    int id;
    String nombre;
    int edad;

    public Estudiante(int id, String nombre, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }

    public void mostrarEstudiante() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("----------------------");
    }
}

public class Main {

    static ArrayList<Estudiante> estudiantes = new ArrayList<>();
    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {

        boolean salir = false;

        while (!salir) {

            System.out.println("\n===== SISTEMA DE GESTIÓN DE ESTUDIANTES =====");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Mostrar estudiantes");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = entrada.nextInt();

            switch (opcion) {

                case 1:
                    agregarEstudiante();
                    break;

                case 2:
                    mostrarEstudiantes();
                    break;

                case 3:
                    buscarEstudiante();
                    break;

                case 4:
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    public static void agregarEstudiante() {

        System.out.print("Ingrese ID: ");
        int id = entrada.nextInt();

        entrada.nextLine();

        System.out.print("Ingrese nombre: ");
        String nombre = entrada.nextLine();

        System.out.print("Ingrese edad: ");
        int edad = entrada.nextInt();

        Estudiante nuevo = new Estudiante(id, nombre, edad);

        estudiantes.add(nuevo);

        System.out.println("Estudiante agregado correctamente");
    }

    public static void mostrarEstudiantes() {

        if (estudiantes.isEmpty()) {

            System.out.println("No hay estudiantes registrados");

        } else {

            for (Estudiante e : estudiantes) {
                e.mostrarEstudiante();
            }
        }
    }

    public static void buscarEstudiante() {

        System.out.print("Ingrese ID a buscar: ");
        int idBuscar = entrada.nextInt();

        boolean encontrado = false;

        for (Estudiante e : estudiantes) {

            if (e.id == idBuscar) {

                System.out.println("Estudiante encontrado:");
                e.mostrarEstudiante();

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Estudiante no encontrado");
        }
    }
}