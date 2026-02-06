import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // create parking only ONCE
        Parking parking = new Parking(5, 5, 5);

        while (true) {
            System.out.println("\n--- PARKING LOT MENU ---");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Unpark Vehicle");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (choice == 1) {
                // PARK
                System.out.print("Enter vehicle type (car/bike/truck): ");
                vehicletype type =
                        vehicletype.valueOf(sc.nextLine().toLowerCase());

                System.out.print("Enter vehicle id: ");
                int id = sc.nextInt();
                sc.nextLine();

                Vehicle v = new Vehicle(type, id);
                parking.park(v);
            }

            else if (choice == 2) {
                // UNPARK
                System.out.print("Enter vehicle type (car/bike/truck): ");
                vehicletype type =
                        vehicletype.valueOf(sc.nextLine().toLowerCase());

                System.out.print("Enter vehicle id: ");
                int id = sc.nextInt();
                sc.nextLine();

                Vehicle v = new Vehicle(type, id);
                parking.unpark(v);
            }

            else if (choice == 3) {
                System.out.println("Exiting parking system...");
                break;
            }

            else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }
}
