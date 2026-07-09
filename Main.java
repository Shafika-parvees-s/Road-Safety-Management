import java.util.*;

public class RoadSafetyManagement {

    static Scanner sc = new Scanner(System.in);

    // ArrayLists to store data
    static ArrayList<Driver> drivers = new ArrayList<>();
    static ArrayList<Vehicle> vehicles = new ArrayList<>();
    static ArrayList<Violation> violations = new ArrayList<>();
    static ArrayList<Accident> accidents = new ArrayList<>();

    // ---------------- DRIVER CLASS ----------------
    static class Driver {
        int id;
        String name;
        int age;
        String license;
        String phone;

        Driver(int id, String name, int age, String license, String phone) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.license = license;
            this.phone = phone;
        }

        void display() {
            System.out.println("--------------------------------");
            System.out.println("Driver ID   : " + id);
            System.out.println("Name        : " + name);
            System.out.println("Age         : " + age);
            System.out.println("License No  : " + license);
            System.out.println("Phone       : " + phone);
        }
    }

    // ---------------- VEHICLE CLASS ----------------
    static class Vehicle {
        String vehicleNo;
        String owner;
        String model;

        Vehicle(String vehicleNo, String owner, String model) {
            this.vehicleNo = vehicleNo;
            this.owner = owner;
            this.model = model;
        }

        void display() {
            System.out.println("--------------------------------");
            System.out.println("Vehicle No : " + vehicleNo);
            System.out.println("Owner      : " + owner);
            System.out.println("Model      : " + model);
        }
    }

    // ---------------- VIOLATION CLASS ----------------
    static class Violation {
        int violationId;
        int driverId;
        String type;
        double fine;

        Violation(int violationId, int driverId, String type, double fine) {
            this.violationId = violationId;
            this.driverId = driverId;
            this.type = type;
            this.fine = fine;
        }

        void display() {
            System.out.println("--------------------------------");
            System.out.println("Violation ID : " + violationId);
            System.out.println("Driver ID    : " + driverId);
            System.out.println("Violation    : " + type);
            System.out.println("Fine         : Rs." + fine);
        }
    }

    // ---------------- ACCIDENT CLASS ----------------
    static class Accident {
        int accidentId;
        String location;
        String date;
        String vehicleNo;

        Accident(int accidentId, String location, String date, String vehicleNo) {
            this.accidentId = accidentId;
            this.location = location;
            this.date = date;
            this.vehicleNo = vehicleNo;
        }

        void display() {
            System.out.println("--------------------------------");
            System.out.println("Accident ID : " + accidentId);
            System.out.println("Location    : " + location);
            System.out.println("Date        : " + date);
            System.out.println("Vehicle No  : " + vehicleNo);
        }
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n========================================");
            System.out.println("   ROAD SAFETY MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Add Driver");
            System.out.println("2. View Drivers");
            System.out.println("3. Register Vehicle");
            System.out.println("4. View Vehicles");
            System.out.println("5. Add Traffic Violation");
            System.out.println("6. View Violations");
            System.out.println("7. Record Accident");
            System.out.println("8. View Accidents");
            System.out.println("9. Search Driver");
            System.out.println("10. Search Vehicle");
            System.out.println("11. Report");
            System.out.println("12. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addDriver();
                    break;

                case 2:
                    viewDrivers();
                    break;

                case 3:
                    addVehicle();
                    break;

                case 4:
                    viewVehicles();
                    break;

                case 5:
                    addViolation();
                    break;

                case 6:
                    viewViolations();
                    break;

                case 7:
                    addAccident();
                    break;

                case 8:
                    viewAccidents();
                    break;

                case 9:
                    searchDriver();
                    break;

                case 10:
                    searchVehicle();
                    break;

                case 11:
                    report();
                    break;

                case 12:
                    System.out.println("Thank You...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 12);
    }

    // ---------------- DRIVER METHODS ----------------

    static void addDriver() {

        System.out.print("Driver ID : ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Name : ");
        String name = sc.nextLine();

        System.out.print("Age : ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("License Number : ");
        String license = sc.nextLine();

        System.out.print("Phone : ");
        String phone = sc.nextLine();

        drivers.add(new Driver(id, name, age, license, phone));

        System.out.println("Driver Added Successfully.");
    }

    static void viewDrivers() {

        if (drivers.isEmpty()) {
            System.out.println("No Drivers Found.");
            return;
        }

        for (Driver d : drivers)
            d.display();
    }

    static void searchDriver() {

        System.out.print("Enter Driver ID : ");
        int id = sc.nextInt();

        boolean found = false;

        for (Driver d : drivers) {
            if (d.id == id) {
                d.display();
                found = true;
            }
        }

        if (!found)
            System.out.println("Driver Not Found.");
    }

    // ---------------- VEHICLE METHODS ----------------

    static void addVehicle() {

        sc.nextLine();

        System.out.print("Vehicle Number : ");
        String no = sc.nextLine();

        System.out.print("Owner Name : ");
        String owner = sc.nextLine();

        System.out.print("Model : ");
        String model = sc.nextLine();

        vehicles.add(new Vehicle(no, owner, model));

        System.out.println("Vehicle Registered.");
    }

    static void viewVehicles() {

        if (vehicles.isEmpty()) {
            System.out.println("No Vehicles Available.");
            return;
        }

        for (Vehicle v : vehicles)
            v.display();
    }

    static void searchVehicle() {

        sc.nextLine();

        System.out.print("Enter Vehicle Number : ");
        String number = sc.nextLine();

        boolean found = false;

        for (Vehicle v : vehicles) {
            if (v.vehicleNo.equalsIgnoreCase(number)) {
                v.display();
                found = true;
            }
        }

        if (!found)
            System.out.println("Vehicle Not Found.");
    }

    // ---------------- VIOLATION METHODS ----------------

    static void addViolation() {

        System.out.print("Violation ID : ");
        int id = sc.nextInt();

        System.out.print("Driver ID : ");
        int driverId = sc.nextInt();

        sc.nextLine();

        System.out.print("Violation Type : ");
        String type = sc.nextLine();

        System.out.print("Fine Amount : ");
        double fine = sc.nextDouble();

        violations.add(new Violation(id, driverId, type, fine));

        System.out.println("Violation Recorded.");
    }

    static void viewViolations() {

        if (violations.isEmpty()) {
            System.out.println("No Violations Found.");
            return;
        }

        for (Violation v : violations)
            v.display();
    }

    // ---------------- ACCIDENT METHODS ----------------

    static void addAccident() {

        System.out.print("Accident ID : ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Location : ");
        String location = sc.nextLine();

        System.out.print("Date : ");
        String date = sc.nextLine();

        System.out.print("Vehicle Number : ");
        String vehicle = sc.nextLine();

        accidents.add(new Accident(id, location, date, vehicle));

        System.out.println("Accident Recorded Successfully.");
    }

    static void viewAccidents() {

        if (accidents.isEmpty()) {
            System.out.println("No Accident Records.");
            return;
        }

        for (Accident a : accidents)
            a.display();
    }

    // ---------------- REPORT ----------------

    static void report() {

        double totalFine = 0;

        for (Violation v : violations)
            totalFine += v.fine;

        System.out.println("\n========== REPORT ==========");
        System.out.println("Total Drivers     : " + drivers.size());
        System.out.println("Total Vehicles    : " + vehicles.size());
        System.out.println("Total Violations  : " + violations.size());
        System.out.println("Total Accidents   : " + accidents.size());
        System.out.println("Total Fine (Rs.)  : " + totalFine);
        System.out.println("============================");
    }
}