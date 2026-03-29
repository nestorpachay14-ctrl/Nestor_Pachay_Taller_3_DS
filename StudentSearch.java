 import java.util.Scanner;

public class StudentSearch {
    public static void main(String[] args) {
       
        String[] students = {"Carlos", "María", "José", "Ana", "Luis", "Sofía"};

       
        Scanner scanner = new Scanner(System.in);

       
        String option;
        do {
            System.out.print("Ingrese el nombre del estudiante a buscar: ");
            String name = scanner.nextLine();

            
            boolean found = false;
            for (String student : students) {
                if (student.equalsIgnoreCase(name)) { // 
                    found = true;
                    break;
                }
            }

            
            if (found) {
                System.out.println("Student found");
            } else {
                System.out.println("Student not found");
            }

           
            System.out.print("¿Desea buscar otro estudiante? (s/n): ");
            option = scanner.nextLine();

        } while (option.equalsIgnoreCase("s"));

        System.out.println("Programa finalizado.");
        scanner.close();
    }
}
