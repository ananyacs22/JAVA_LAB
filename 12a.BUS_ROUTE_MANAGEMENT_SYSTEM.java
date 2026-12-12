import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteManagementSystem {
    private LinkedList<String> route;

    public BusRouteManagementSystem() {
        this.route = new LinkedList<>();
    }

    public void addStopAtBeginning(String stopName) {
        route.addFirst(stopName);
        System.out.println("Success: Added '" + stopName + "' at the beginning of the route.");
    }

    public void addStopAtEnd(String stopName) {
        route.addLast(stopName);
        System.out.println("Success: Added '" + stopName + "' at the end of the route.");
    }

    public void addStopAtPosition(String stopName, int position) {
        if (position < 1 || position > route.size() + 1) {
            System.out.println("Error: Invalid position. Please enter a position between 1 and " + (route.size() + 1) + ".");
            return;
        }
        route.add(position - 1, stopName);
        System.out.println("Success: Added '" + stopName + "' at position " + position + ".");
    }

    public void removeStopByName(String stopName) {
        int index = findStopIndex(stopName);
        if (index != -1) {
            String removed = route.remove(index);
            System.out.println("Success: Removed bus stop '" + removed + "' from the route.");
        } else {
            System.out.println("Not Found: Bus stop '" + stopName + "' does not exist in the route.");
        }
    }

    public void removeStopByPosition(int position) {
        if (route.isEmpty()) {
            System.out.println("Error: The route is currently empty.");
            return;
        }
        if (position < 1 || position > route.size()) {
            System.out.println("Error: Invalid position. Please enter a position between 1 and " + route.size() + ".");
            return;
        }
        String removed = route.remove(position - 1);
        System.out.println("Success: Removed bus stop '" + removed + "' from position " + position + ".");
    }

    public void searchStop(String stopName) {
        int index = findStopIndex(stopName);
        if (index != -1) {
            System.out.println("Found: '" + route.get(index) + "' is at stop #" + (index + 1) + " in the route.");
        } else {
            System.out.println("Not Found: Bus stop '" + stopName + "' is not on this route.");
        }
    }

    private int findStopIndex(String stopName) {
        for (int i = 0; i < route.size(); i++) {
            if (route.get(i).equalsIgnoreCase(stopName.trim())) {
                return i;
            }
        }
        return -1;
    }

    public void displayRoute() {
        if (route.isEmpty()) {
            System.out.println("The bus route currently has no stops.");
            return;
        }
        System.out.println("\n--- Current Bus Route (" + route.size() + " stops) ---");
        for (int i = 0; i < route.size(); i++) {
            System.out.print((i + 1) + ". " + route.get(i));
            if (i < route.size() - 1) {
                System.out.print("  -->  ");
            }
        }
        System.out.println("\n----------------------------------------");
    }

    public static void main(String[] args) {
        BusRouteManagementSystem system = new BusRouteManagementSystem();
        Scanner scanner = new Scanner(System.in);

        system.addStopAtEnd("Majestic Bus Station");
        system.addStopAtEnd("Lalbagh West Gate");
        system.addStopAtEnd("Jayanagar 4th Block");
        system.addStopAtEnd("Banashankari TTMC");

        while (true) {
            System.out.println("\n=== Bus Route Management System ===");
            System.out.println("1. Add Stop at Beginning");
            System.out.println("2. Add Stop at End");
            System.out.println("3. Add Stop at Specific Position");
            System.out.println("4. Remove Stop by Name");
            System.out.println("5. Remove Stop by Position");
            System.out.println("6. Search for a Bus Stop");
            System.out.println("7. Display Complete Route");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 8.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter bus stop name: ");
                    system.addStopAtBeginning(scanner.nextLine().trim());
                    break;
                case 2:
                    System.out.print("Enter bus stop name: ");
                    system.addStopAtEnd(scanner.nextLine().trim());
                    break;
                case 3:
                    System.out.print("Enter bus stop name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Enter position (1 to " + (system.route.size() + 1) + "): ");
                    if (scanner.hasNextInt()) {
                        int pos = scanner.nextInt();
                        scanner.nextLine();
                        system.addStopAtPosition(name, pos);
                    } else {
                        System.out.println("Invalid position format.");
                        scanner.nextLine();
                    }
                    break;
                case 4:
                    System.out.print("Enter bus stop name to remove: ");
                    system.removeStopByName(scanner.nextLine().trim());
                    break;
                case 5:
                    System.out.print("Enter position to remove (1 to " + system.route.size() + "): ");
                    if (scanner.hasNextInt()) {
                        int pos = scanner.nextInt();
                        scanner.nextLine();
                        system.removeStopByPosition(pos);
                    } else {
                        System.out.println("Invalid position format.");
                        scanner.nextLine();
                    }
                    break;
                case 6:
                    System.out.print("Enter bus stop name to search: ");
                    system.searchStop(scanner.nextLine().trim());
                    break;
                case 7:
                    system.displayRoute();
                    break;
                case 8:
                    System.out.println("Exiting Bus Route Management System. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please select an option from 1 to 8.");
            }
        }
    }
    System.out.println("ANANYA");
        System.out.println("1WA25CS033");
}
