import java.util.Scanner;

public class GradeCalculator {

  // Function to calculate the average
  public static double calculateAverage(int[] notas) {
    int suma = 0;
    for (int nota : notas) {
      suma += nota;
    }
    return (double) suma / notas.length;
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    boolean continuar = true;

    while (continuar) {
      int[] notas = new int[5]; // Fixed size: 5 grades

      // Let the user enter exactly 5 grades
      for (int i = 0; i < notas.length; i++) {
        System.out.print("Ingresa la nota " + (i + 1) + ": ");
        notas[i] = scanner.nextInt();
      }

      // Show the grades entered
      System.out.print("Notas del estudiante: ");
      for (int nota : notas) {
        System.out.print(nota + " ");
      }
      System.out.println();

      // Calculate and show the average
      double promedio = calculateAverage(notas);
      System.out.println("El promedio de notas es: " + promedio);

      // Ask if the user wants to continue
      System.out.print("¿Deseas calcular otro promedio? (s/n): ");
      String respuesta = scanner.next();

      if (respuesta.equalsIgnoreCase("n")) {
        continuar = false;
        System.out.println("¡Gracias por usar la calculadora de notas!");
      }
    }

    scanner.close();
  }
}