import java.util.*;
import java.io.*;
interface Serviceable{
    double estimateCost(String subCategory);
}
class Issue{
    private String category;
    private String subCategory;
    private String description;
    private double estimatedCost;
    private String status;
    public Issue(String category, String subCategory, String description, double estimatedCost, String status) {
        this.category = category;
        this.subCategory = subCategory;
        this.description = description;
        this.estimatedCost = estimatedCost;
        this.status = status;
    }
    public String getCategory() { return category; }
    public String getSubCategory() { return subCategory; }
    public String getDescription() { return description; }
    public double getEstimatedCost() { return estimatedCost; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    @Override
    public String toString() {
        return "[" + category + " > " + subCategory + "] " + description +
                " | Cost: Rs." + estimatedCost + " | Status: " + status;
    }
}
abstract class Device implements Serviceable {
    protected String deviceType;
    protected String deviceId;
    protected String brand;
    protected String model;
    protected String customerName;
    public Device(String deviceType, String deviceId, String brand, String model, String customerName) {
        this.deviceType = deviceType;
        this.deviceId = deviceId;
        this.brand = brand;
        this.model = model;
        this.customerName = customerName;
    }
    public String getDeviceType() { return deviceType; }
    public String getDeviceId() { return deviceId; }
    public String getCustomerName() { return customerName; }
    public abstract void showServiceOptions();
    @Override
    public String toString() {
        return deviceId + " - " + brand + " " + model + " (Owner: " + customerName + ")";
    }
}
class Mobile extends Device {
    public Mobile(String deviceId, String brand, String model, String customerName) {
        super("Mobile", deviceId, brand, model, customerName);
    }
    @Override
    public void showServiceOptions() {
        System.out.println("\n--- Mobile Service Options ---");
        System.out.println("Hardware Services:");
        System.out.println("  1. Screen and Display Issue (Cracked Glass, Unresponsive Touch, Display Lines)");
        System.out.println("  2. Power and Battery Fault (Rapid Drain, Swelling, Dead Phone)");
        System.out.println("  3. Charging and Port Problem (Loose Connection, No Charging)");
        System.out.println("  4. Audio and Connectivity (Muffled Sound, No Network)");
        System.out.println("Software Services:");
        System.out.println("  5. Frequent App Crashes");
        System.out.println("  6. System Lag and Freezing");
        System.out.println("  7. Fast Battery Drain");
        System.out.println("  8. Operating System Errors");
    }
    @Override
    public double estimateCost(String subCategory) {
        switch (subCategory) {
            case "Screen and Display Issue": return 2500.0;
            case "Power and Battery Fault": return 1200.0;
            case "Charging and Port Problem": return 700.0;
            case "Audio and Connectivity": return 900.0;
            default: return 500.0;
        }
    }
}
class Laptop extends Device {
    public Laptop(String deviceId, String brand, String model, String customerName) {
        super("Laptop", deviceId, brand, model, customerName);
    }
    @Override
    public void showServiceOptions() {
        System.out.println("\n--- Laptop Service Options ---");
        System.out.println("Hardware Services:");
        System.out.println("  1. Power and Battery Issues (Won't Turn On, Not Charging, Sudden Shutdowns)");
        System.out.println("  2. Heat and Performance Problems (Loud Fans, Overheating, Slow Speed/Freezes)");
        System.out.println("  3. Screen and Input Faults (Display Lines, Keys Not Working, Broken USB Ports)");
        System.out.println("Software Services:");
        System.out.println("  4. Slow Performance");
        System.out.println("  5. App Crashes and Freezing");
        System.out.println("  6. Virus and Malware");
        System.out.println("  7. New OS Install");
    }
    @Override
    public double estimateCost(String subCategory) {
        switch (subCategory) {
            case "Power and Battery Issues": return 3000.0;
            case "Heat and Performance Problems": return 1800.0;
            case "Screen and Input Faults": return 3500.0;
            default: return 1000.0;
        }
    }
}
class ServiceRequest {
    private Device device;
    private List<Issue> issues;
    private String requestDate;
    private String requestStatus;
    public ServiceRequest(Device device, String requestDate, String requestStatus) {
        this.device = device;
        this.issues = new ArrayList<>();
        this.requestDate = requestDate;
        this.requestStatus = requestStatus;
    }
    public void addIssue(Issue issue) { issues.add(issue); }
    public Device getDevice() { return device; }
    public List<Issue> getIssues() { return issues; }
    public String getRequestDate() { return requestDate; }
    public String getRequestStatus() { return requestStatus; }
    public void setRequestStatus(String requestStatus) { this.requestStatus = requestStatus; }
    public double getTotalCost() {
        double total = 0;
        for (Issue i : issues) total += i.getEstimatedCost();
        return total;
    }
    public void displayRequest() {
        System.out.println("\nDevice: " + device);
        System.out.println("Request Date: " + requestDate + " | Overall Status: " + requestStatus);
        System.out.println("Issues Reported:");
        for (Issue i : issues) System.out.println("   -> " + i);
        System.out.println("Estimated Total Cost: Rs." + getTotalCost());
    }
}
class DataStore {
    private static final String FILE_NAME = "requests.txt";
    private static final String DELIM = "~";
    public static void saveRequest(ServiceRequest r) {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(FILE_NAME, true)))) {
            Issue issue = r.getIssues().get(0);
            Device d = r.getDevice();
            String line = String.join(DELIM,
                    d.getDeviceType(), d.getDeviceId(), d.brand, d.model, d.getCustomerName(),
                    r.getRequestDate(), r.getRequestStatus(),
                    issue.getCategory(), issue.getSubCategory(), issue.getDescription(),
                    String.valueOf(issue.getEstimatedCost()), issue.getStatus());
            pw.println(line);
        } catch (IOException e) {
            System.out.println("Error saving request: " + e.getMessage());
        }
    }
    public static List<ServiceRequest> loadAllRequests() {
        List<ServiceRequest> list = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(DELIM, -1);
                Device d = p[0].equals("Mobile") ? new Mobile(p[1], p[2], p[3], p[4]) : new Laptop(p[1], p[2], p[3], p[4]);
                ServiceRequest r = new ServiceRequest(d, p[5], p[6]);
                r.addIssue(new Issue(p[7], p[8], p[9], Double.parseDouble(p[10]), p[11]));
                list.add(r);
            }
        } catch (IOException e) {
            System.out.println("Error loading requests: " + e.getMessage());
        }
        return list;
    }
    public static void saveAll(List<ServiceRequest> requests) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME, false))) {
            for (ServiceRequest r : requests) {
                Issue issue = r.getIssues().get(0);
                Device d = r.getDevice();
                String line = String.join(DELIM,
                        d.getDeviceType(), d.getDeviceId(), d.brand, d.model, d.getCustomerName(),
                        r.getRequestDate(), r.getRequestStatus(),
                        issue.getCategory(), issue.getSubCategory(), issue.getDescription(),
                        String.valueOf(issue.getEstimatedCost()), issue.getStatus());
                pw.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error updating requests: " + e.getMessage());
        }
    }
}
