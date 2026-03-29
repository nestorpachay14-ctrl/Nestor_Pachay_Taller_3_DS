import java.util.ArrayList;
import java.util.Scanner;

public class GestorTareas {


    static class Tarea {
        String descripcion;
        boolean completada;

        Tarea(String descripcion) {
            this.descripcion = descripcion;
            this.completada = false;
        }

        @Override
        public String toString() {
            return (completada ? "[✔] " : "[ ] ") + descripcion;
        }
    }

    
    static ArrayList<Tarea> tareas = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    
    public static void mostrarMenu() {
        System.out.println("\n--- Gestor de Tareas ---");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Mostrar tareas");
        System.out.println("3. Eliminar tarea");
        System.out.println("4. Marcar tarea como completada");
        System.out.println("5. Salir");
        System.out.print("Elige una opción: ");
    }

    
    public static void agregarTarea() {
        System.out.print("Escribe la descripción de la tarea: ");
        String desc = sc.nextLine();
        tareas.add(new Tarea(desc));
        System.out.println("Tarea agregada correctamente.");
    }

    
    public static void mostrarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
        } else {
            System.out.println("\nLista de tareas:");
            for (int i = 0; i < tareas.size(); i++) {
                System.out.println((i + 1) + ". " + tareas.get(i));
            }
        }
    }


    public static void eliminarTarea() {
        mostrarTareas();
        if (!tareas.isEmpty()) {
            System.out.print("Número de la tarea a eliminar: ");
            int num = sc.nextInt();
            sc.nextLine(); 
            if (num > 0 && num <= tareas.size()) {
                tareas.remove(num - 1);
                System.out.println("Tarea eliminada.");
            } else {
                System.out.println("Número inválido.");
            }
        }
    }


    public static void completarTarea() {
        mostrarTareas();
        if (!tareas.isEmpty()) {
            System.out.print("Número de la tarea a completar: ");
            int num = sc.nextInt();
            sc.nextLine(); // limpiar buffer
            if (num > 0 && num <= tareas.size()) {
                tareas.get(num - 1).completada = true;
                System.out.println("Tarea marcada como completada.");
            } else {
                System.out.println("Número inválido.");
            }
        }
    }

    
    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1 -> agregarTarea();
                case 2 -> mostrarTareas();
                case 3 -> eliminarTarea();
                case 4 -> completarTarea();
                case 5 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 5);
    }
}

