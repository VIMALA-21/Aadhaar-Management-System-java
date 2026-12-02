import java.util.Scanner;

class Aadhaar {
    // Encapsulation: private variables
    private String name;
    private String address;
    private long aadhaarNo;
    private String dob;
    private long phone;

    // Constructor 1 (Polymorphism - Constructor Overloading)
    public Aadhaar(String name, String address, long aadhaarNo, String dob, long phone) {
        this.name = name;
        this.address = address;
        this.aadhaarNo = aadhaarNo;
        this.dob = dob;
        this.phone = phone;
    }

    // Constructor 2 (Without address initially)
    public Aadhaar(String name, long aadhaarNo, String dob, long phone) {
        this.name = name;
        this.address = "Not Provided";
        this.aadhaarNo = aadhaarNo;
        this.dob = dob;
        this.phone = phone;
    }

    // Getters & Setters
    public long getAadhaarNo() {
        return aadhaarNo;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public void displayDetails() {
        System.out.println("\n--- Aadhaar Details ---");
        System.out.println("Aadhaar No : " + aadhaarNo);
        System.out.println("Name       : " + name);
        System.out.println("DOB        : " + dob);
        System.out.println("Address    : " + address);
        System.out.println("Phone      : " + phone);
        System.out.println("-----------------------");
    }
}

public class AadhaarManagementSystem {
    // Simple Array to store up to 50 records
    static Aadhaar[] records = new Aadhaar[50];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== AADHAAR MANAGEMENT SYSTEM ===");
            System.out.println("1. Register New Aadhaar");
            System.out.println("2. View Aadhaar Details");
            System.out.println("3. Update Address or Phone");
            System.out.println("4. View All Records");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    registerAadhaar();
                    break;
                case 2:
                    viewAadhaar();
                    break;
                case 3:
                    updateAadhaar();
                    break;
                case 4:
                    viewAll();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    static void registerAadhaar() {
        if (count >= records.length) {
            System.out.println("Storage full!");
            return;
        }

        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Enter DOB (DD-MM-YYYY): ");
        String dob = sc.nextLine();

        long phone;
        while (true) {
            System.out.print("Enter 10-digit Phone Number: ");
            phone = sc.nextLong();
            sc.nextLine();
            if (phone >= 1000000000L && phone <= 9999999999L) {
                break;
            }
            System.out.println("Error: Please enter a valid 10-digit number.");
        }

        long aadhaarNo = 100000000000L + (long) (Math.random() * 900000000000L);

        records[count] = new Aadhaar(name, address, aadhaarNo, dob, phone);
        count++;
        System.out.println("Registration Successful! Generated Aadhaar No: " + aadhaarNo);
    }

    static void viewAadhaar() {
        System.out.print("Enter 12-digit Aadhaar Number: ");
        long searchNo = sc.nextLong();
        sc.nextLine();

        for (int i = 0; i < count; i++) {
            if (records[i].getAadhaarNo() == searchNo) {
                records[i].displayDetails();
                return;
            }
        }
        System.out.println("No record found!");
    }

    static void updateAadhaar() {
        System.out.print("Enter Aadhaar Number to update: ");
        long searchNo = sc.nextLong();
        sc.nextLine();

        for (int i = 0; i < count; i++) {
            if (records[i].getAadhaarNo() == searchNo) {
                System.out.println("1. Update Address\n2. Update Phone");
                System.out.print("Choose option: ");
                int opt = sc.nextInt();
                sc.nextLine();

                if (opt == 1) {
                    System.out.print("Enter New Address: ");
                    records[i].setAddress(sc.nextLine());
                    System.out.println("Address updated successfully!");
                } else if (opt == 2) {
                    System.out.print("Enter New 10-digit Phone: ");
                    records[i].setPhone(sc.nextLong());
                    sc.nextLine();
                    System.out.println("Phone updated successfully!");
                }
                return;
            }
        }
        System.out.println("Aadhaar Number not found.");
    }

    static void viewAll() {
        if (count == 0) {
            System.out.println("No records available.");
            return;
        }
        for (int i = 0; i < count; i++) {
            records[i].displayDetails();
        }
    }
}

