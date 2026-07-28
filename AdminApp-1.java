import java.util.*;

public class AdminApp {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n========== REPAIR HUB - SERVICE CENTRE (ADMIN) ==========");
            System.out.println("1. View All Service Requests");
            System.out.println("2. Search Requests by Customer Name");
            System.out.println("3. Update Request Status");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = readInt();
            switch (choice) {
                case 1: viewAllRequests(); break;
                case 2: searchByCustomer(); break;
                case 3: updateStatus(); break;
                case 4: System.out.println("Service Centre session closed."); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);
    }

    static void viewAllRequests() {
        List<ServiceRequest> all = DataStore.loadAllRequests();
        if (all.isEmpty()) {
            System.out.println("\nNo service requests found.");
            return;
        }
        System.out.println("\n===== All Service Requests =====");
        for (ServiceRequest r : all) {
            r.displayRequest();
            System.out.println("--------------------------------");
        }
    }

    static void searchByCustomer() {
        System.out.print("\nEnter customer name to search: ");
        String name = sc.nextLine();
        List<ServiceRequest> all = DataStore.loadAllRequests();
        boolean found = false;
        for (ServiceRequest r : all) {
            if (r.getDevice().getCustomerName().equalsIgnoreCase(name)) {
                r.displayRequest();
                System.out.println("--------------------------------");
                found = true;
            }
        }
        if (!found) System.out.println("No records found for customer: " + name);
    }

    static void updateStatus() {
        System.out.print("\nEnter Device ID: ");
        String id = sc.nextLine();
        System.out.print("Enter new status (Pending/In Progress/Completed): ");
        String status = sc.nextLine();
        List<ServiceRequest> all = DataStore.loadAllRequests();
        boolean found = false;
        for (ServiceRequest r : all) {
            if (r.getDevice().getDeviceId().equalsIgnoreCase(id)) {
                r.setRequestStatus(status);
                r.getIssues().get(0).setStatus(status); // keeps single-issue record in sync
                found = true;
            }
        }
        if (found) {
            DataStore.saveAll(all);
            System.out.println("Status updated to: " + status);
        } else {
            System.out.println("Device ID not found.");
        }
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
