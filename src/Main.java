import java.time.Year;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // JAVA Car Bugatti
        Scanner scanner = new Scanner(System.in);
        String carType = null;
        Year carYear = null;

        // 1. Vraag het type Bugatti
        while (carType == null || carType.isEmpty()) {
            System.out.print("Enter a Bugatti type (e.g. Chiron, Veyron): ");
            carType = scanner.nextLine().trim();
            if (carType.isEmpty()) {
                System.out.println("Type cannot be empty.");
            }
        }

        // 2. Vraag het bouwjaar (met dezelfde try-catch stijl als je wekker)
        while (carYear == null) {
            try {
                System.out.print("Enter the manufacturing year (YYYY): ");
                String inputYear = scanner.nextLine();
                carYear = Year.parse(inputYear); // Controleert automatisch op geldig jaar (bijv. 2022)
                System.out.println("Bugatti " + carType + " (" + carYear + ") saved!");
            } catch (DateTimeParseException e) {
                System.out.println("Invalid format. Please use YYYY (e.g. 2020)");
            }
        }

        scanner.close();
    }
}

