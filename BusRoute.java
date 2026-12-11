
import java.util.*;

public class BusRoute {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList<String> stops = new LinkedList<>();

        int choice, pos;
        String name;

        do {
            System.out.println("\n--- BUS ROUTE MANAGEMENT ---");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Position");
            System.out.println("4. Remove by Name");
            System.out.println("5. Remove by Position");
            System.out.println("6. Search Stop");
            System.out.println("7. Display Route");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter stop name: ");
                    name = sc.nextLine();
                    stops.addFirst(name);
                    System.out.println("Stop added successfully");
                    break;

                case 2:
                    System.out.print("Enter stop name: ");
                    name = sc.nextLine();
                    stops.addLast(name);
                    System.out.println("Stop added successfully");
                    break;

                case 3:
                    System.out.print("Enter stop name: ");
                    name = sc.nextLine();

                    System.out.print("Enter position (1 onwards): ");
                    pos = sc.nextInt();

                    if (pos >= 1 && pos <= stops.size() + 1) {
                        stops.add(pos - 1, name);
                        System.out.println("Stop added successfully");
                    } else {
                        System.out.println("Invalid position");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name: ");
                    name = sc.nextLine();

                    if (stops.remove(name))
                        System.out.println("Stop deleted successfully");
                    else
                        System.out.println("Stop not found");
                    break;

                case 5:
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();

                    if (pos >= 1 && pos <= stops.size()) {
                        stops.remove(pos - 1);
                        System.out.println("Stop deleted successfully");
                    } else {
                        System.out.println("Invalid position");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop to search: ");
                    name = sc.nextLine();

                    if (stops.contains(name))
                        System.out.println("Stop found");
                    else
                        System.out.println("Stop not found");
                    break;

                case 7:
                    System.out.println("Bus Route: " + stops);
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 8);

        sc.close();
    }
}
