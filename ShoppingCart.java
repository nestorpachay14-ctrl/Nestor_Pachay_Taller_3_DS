import java.util.ArrayList;
import java.util.Scanner;

public class ShoppingCart {

  // Función que recibe una lista de precios y retorna el total
  public static double calculateTotal(ArrayList<Double> prices) {
    double total = 0;
    for (double price : prices) {
      total += price; // sumando cada precio
    }
    return total;
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    ArrayList<Double> prices = new ArrayList<>();

    System.out.println("Carrito de Compras");
    System.out.println("Ingrese al menos 5 precios de productos:");

    for (int i = 1; i <= 5; i++) {
      System.out.print("Precio del producto " + i + ": ");
      double price = scanner.nextDouble();
      prices.add(price);
    }

    System.out.println("¿Desea agregar más productos? (s/n)");
    String respuesta = scanner.next();

    while (respuesta.equalsIgnoreCase("s")) {
      System.out.print("Ingrese el precio del producto adicional: ");
      double price = scanner.nextDouble();
      prices.add(price);

      System.out.println("¿Desea agregar otro producto? (s/n)");
      respuesta = scanner.next();
    }

    double total = calculateTotal(prices);

    System.out.println("\nEl total de la compra es: $" + total);

    scanner.close();
  }
}