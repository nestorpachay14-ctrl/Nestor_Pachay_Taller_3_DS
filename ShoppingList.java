import java.util.ArrayList;
import java.util.Scanner;

public class ShoppingList {
  public static void main(String[] args) {
    // 1. Crear la lista llamada shoppingList
    ArrayList<String> shoppingList = new ArrayList<>();

    // 2. Agregar al menos 5 productos
    shoppingList.add("Arroz");
    shoppingList.add("Leche");
    shoppingList.add("Pan");
    shoppingList.add("Huevos");
    shoppingList.add("Café");

    Scanner scanner = new Scanner(System.in);
    int option;

    do {
      System.out.println("\n--- Lista de Compras Inteligente ---");
      System.out.println("1. Mostrar productos");
      System.out.println("2. Agregar producto");
      System.out.println("3. Eliminar producto");
      System.out.println("4. Buscar producto");
      System.out.println("5. Salir");
      System.out.print("Elige una opción: ");
      option = scanner.nextInt();
      scanner.nextLine(); // limpiar buffer

      switch (option) {
        case 1:
          // 3. Mostrar todos los productos
          System.out.println("\nProductos en la lista:");
          for (String item : shoppingList) {
            System.out.println("- " + item);
          }
          break;

        case 2:
          // 4. Agregar un nuevo producto
          System.out.print("Ingresa el producto a agregar: ");
          String newProduct = scanner.nextLine();
          shoppingList.add(newProduct);
          System.out.println(newProduct + " fue agregado a la lista.");
          break;

        case 3:
          // 5. Eliminar un producto
          System.out.print("Ingresa el producto a eliminar: ");
          String removeProduct = scanner.nextLine();
          if (shoppingList.remove(removeProduct)) {
            System.out.println(removeProduct + " fue eliminado de la lista.");
          } else {
            System.out.println(removeProduct + " no se encuentra en la lista.");
          }
          break;

        case 4:
          // 6. Buscar si un producto existe en la lista
          System.out.print("Ingresa el producto a buscar: ");
          String searchProduct = scanner.nextLine();
          if (shoppingList.contains(searchProduct)) {
            System.out.println(searchProduct + " está en la lista.");
          } else {
            System.out.println(searchProduct + " no está en la lista.");
          }
          break;

        case 5:
          System.out.println("Saliendo del programa...");
          break;

        default:
          System.out.println("Opción inválida. Intenta nuevamente.");
      }
    } while (option != 5);

    scanner.close();
  }
}