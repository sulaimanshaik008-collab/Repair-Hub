import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CustomerApp {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n========== REPAIR HUB - CUSTOMER PORTAL ==========");
            System.out.println("1. View Available Services");
            System.out.println("2. Create New Service Request");
            System.out.println("3. Check My Request Status (by Device ID)");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = readInt();
            switch (choice) {
                case 1: viewAvailableServices(); break;
                case 2: createServiceRequest(); break;
                case 3: checkMyStatus(); break;
                case 4: System.out.println("Thank you for visiting Repair Hub!"); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);
    }

    // Lets a customer browse service categories without creating a request
    static void viewAvailableServices() {
        System.out.println("\nWhich device would you like to see services for?");
        System.out.println("1. Mobile");
        System.out.println("2. Laptop");
        System.out.println("3. Both");
        int type = readInt();
        if (type == 1) new Mobile("-", "-", "-", "-").showServiceOptions();
        else if (type == 2) new Laptop("-", "-", "-", "-").showServiceOptions();
        else {
            new Mobile("-", "-", "-", "-").showServiceOptions();
            new Laptop("-", "-", "-", "-").showServiceOptions();
        }
    }

    static void createServiceRequest() {
        System.out.print("\nEnter Device ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Brand: ");
        String brand = sc.nextLine();
        System.out.print("Enter Model: ");
        String model = sc.nextLine();
        System.out.println("Select Device Type: 1. Mobile  2. Laptop");
        int type = readInt();
        Device device = (type == 1) ? new Mobile(id, brand, model, name) : new Laptop(id, brand, model, name);
        device.showServiceOptions();
        System.out.print("\nEnter the sub-category exactly as shown (e.g. Screen and Display Issue): ");
        String subCategory = sc.nextLine();
        System.out.print("Enter issue description (e.g. Cracked Glass): ");
        String description = sc.nextLine();
        System.out.print("Enter category (Hardware/Software): ");
        String category = sc.nextLine();
        double cost = device.estimateCost(subCategory);
        Issue issue = new Issue(category, subCategory, description, cost, "Pending");
        String todayDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        ServiceRequest request = new ServiceRequest(device, todayDate, "Pending");
        request.addIssue(issue);
        DataStore.saveRequest(request);
        System.out.println("\nYour service request has been submitted successfully!");
        System.out.println("Please note your Device ID (" + id + ") to check status later.");
    }

    static void checkMyStatus() {
        System.out.print("\nEnter your Device ID: ");
        String id = sc.nextLine();
        List<ServiceRequest> all = DataStore.loadAllRequests();
        boolean found = false;
        for (ServiceRequest r : all) {
            if (r.getDevice().getDeviceId().equalsIgnoreCase(id)) {
                r.displayRequest();
                found = true;
            }
        }
        if (!found) System.out.println("No request found for Device ID: " + id);
    }

    static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }
}
