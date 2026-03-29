import java.util.ArrayList;
import java.util.Scanner;

public class GameInventory {

    static ArrayList<String> inventory = new ArrayList<>();

    public static void showInventory() {
        if (inventory.isEmpty()) {
            System.out.println("El inventario está vacío.");
        } else {
            System.out.println("\n--- Inventario del jugador ---");
            for (int i = 0; i < inventory.size(); i++) {
                System.out.println((i + 1) + ". " + inventory.get(i));
            }
            System.out.println("------------------------------\n");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("Menú de Inventario");
            System.out.println("1. Agregar objeto");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Eliminar objeto");
            System.out.println("4. Buscar objeto");
            System.out.println("5. Regresar al menú principal");
            System.out.println("6. Salir del programa");
            System.out.print("Selecciona una opción (1-6): ");

            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    System.out.print("Ingresa el nombre del objeto (o escribe 'salir' para cancelar): ");
                    String objeto = sc.nextLine();
                    if (objeto.equalsIgnoreCase("salir")) {
                        System.out.println("Operación cancelada.\n");
                        break;
                    }
                    inventory.add(objeto);
                    System.out.println("'" + objeto + "' agregado al inventario.\n");
                    break;

                case "2":
                    showInventory();
                    break;

                case "3":
                    System.out.print("Ingresa el objeto a eliminar (o escribe 'salir' para cancelar): ");
                    String eliminar = sc.nextLine();
                    if (eliminar.equalsIgnoreCase("salir")) {
                        System.out.println("Operación cancelada.\n");
                        break;
                    }
                    if (inventory.contains(eliminar)) {
                        inventory.remove(eliminar);
                        System.out.println("'" + eliminar + "' eliminado del inventario.\n");
                    } else {
                        System.out.println("'" + eliminar + "' no está en el inventario.\n");
                    }
                    break;

                case "4":
                    System.out.print("Ingresa el objeto a buscar (o escribe 'salir' para cancelar): ");
                    String buscar = sc.nextLine();
                    if (buscar.equalsIgnoreCase("salir")) {
                        System.out.println("Operación cancelada.\n");
                        break;
                    }
                    if (inventory.contains(buscar)) {
                        System.out.println("'" + buscar + "' SÍ está en el inventario.\n");
                    } else {
                        System.out.println("'" + buscar + "' NO está en el inventario.\n");
                    }
                    break;

                case "5":
                    System.out.println("Regresando al menú principal...\n");
                    // No hacemos nada, simplemente vuelve al menú
                    break;

                case "6":
                    System.out.println("Saliendo del programa...");
                    running = false;
                    break;

                default:
                    System.out.println("Opción inválida, intenta de nuevo.\n");
                    break;
            }
        }

        sc.close();
    }
}