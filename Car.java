import java.io.*;
import java.util.*;

public class CarMaintenanceScheduler {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add Car  2. Schedule Maintenance  3. View Records  4. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addCar();
                case 2 -> scheduleMaintenance();
                case 3 -> viewRecords();
                case 4 -> {
                    System.out.println("Exiting... 🚗");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void addCar() {
        System.out.print("Step 1 - Enter Registration Number: ");
        String regNo = sc.nextLine();
        System.out.print("Step 2 - Enter Owner Name: ");
        String owner = sc.nextLine();
        System.out.print("Step 3 - Enter Car Model: ");
        String model = sc.nextLine();

        String entry = regNo + "," + owner + "," + model;
        try (FileWriter fw = new FileWriter("cars.txt", true)) {
            fw.write(entry + "\n");
            System.out.println("✅ Car saved to cars.txt");
        } catch (IOException e) {
            System.out.println("❌ Error saving car.");
        }
    }

    static void scheduleMaintenance() {
        System.out.print("Step 1 - Enter Registration Number: ");
        String regNo = sc.nextLine();
        System.out.print("Step 2 - Enter Maintenance Date (YYYY-MM-DD): ");
        String date = sc.nextLine();
        System.out.print("Step 3 - Enter Service Type: ");
        String serviceType = sc.nextLine();

        String entry = regNo + "," + date + "," + serviceType;
        try (FileWriter fw = new FileWriter("maintenance.txt", true)) {
            fw.write(entry + "\n");
            System.out.println("🛠️ Maintenance saved to maintenance.txt");
        } catch (IOException e) {
            System.out.println("❌ Error saving maintenance.");
        }
    }

    static void viewRecords() {
        System.out.println("\n--- Maintenance Records ---");
        try (BufferedReader br = new BufferedReader(new FileReader("maintenance.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                System.out.println("Car: " + parts[0] + " | Date: " + parts[1] + " | Service: " + parts[2]);
            }
        } catch (IOException e) {
            System.out.println("❌ No records found.");
        }
    }
}
