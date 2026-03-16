abstract class Room {

    String roomType;
    boolean available;

    Room(String roomType, boolean available) {
        this.roomType = roomType;
        this.available = available;
    }

    abstract void displayDetails();
}

class SingleRoom extends Room {

    SingleRoom(boolean available) {
        super("Single Room", available);
    }

    void displayDetails() {
        System.out.println(roomType + " | Available: " + available);
    }
}

class DoubleRoom extends Room {

    DoubleRoom(boolean available) {
        super("Double Room", available);
    }

    void displayDetails() {
        System.out.println(roomType + " | Available: " + available);
    }
}

class SuiteRoom extends Room {

    SuiteRoom(boolean available) {
        super("Suite Room", available);
    }

    void displayDetails() {
        System.out.println(roomType + " | Available: " + available);
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        // Change this to run UC1 or UC2
        runUC2();
    }

    // ================= UC1 =================
    static void runUC1() {

        System.out.println("=================================");
        System.out.println("Welcome to BookMyStay - Hotel Booking System");
        System.out.println("Version 1.0");
        System.out.println("System initialized successfully.");
        System.out.println("=================================");

        System.out.println("\nApplication terminated.");
    }

    // ================= UC2 =================
    static void runUC2() {

        System.out.println("=================================");
        System.out.println("Use Case 2: Basic Room Types & Static Availability");
        System.out.println("=================================\n");

        Room r1 = new SingleRoom(true);
        Room r2 = new DoubleRoom(true);
        Room r3 = new SuiteRoom(false);

        r1.displayDetails();
        r2.displayDetails();
        r3.displayDetails();

        System.out.println("\nApplication terminated.");
    }
}