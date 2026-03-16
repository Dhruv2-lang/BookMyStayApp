import java.util.HashMap;

abstract class Room {

    String roomType;
    boolean available;
    int price;

    Room(String roomType, boolean available, int price) {
        this.roomType = roomType;
        this.available = available;
        this.price = price;
    }

    abstract void displayDetails();
}

class SingleRoom extends Room {

    SingleRoom(boolean available) {
        super("Single Room", available, 1000);
    }

    void displayDetails() {
        System.out.println(roomType + " | Price: ₹" + price + " | Available: " + available);
    }
}

class DoubleRoom extends Room {

    DoubleRoom(boolean available) {
        super("Double Room", available, 2000);
    }

    void displayDetails() {
        System.out.println(roomType + " | Price: ₹" + price + " | Available: " + available);
    }
}

class SuiteRoom extends Room {

    SuiteRoom(boolean available) {
        super("Suite Room", available, 4000);
    }

    void displayDetails() {
        System.out.println(roomType + " | Price: ₹" + price + " | Available: " + available);
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        // Change this to run UC1, UC2, UC3, or UC4
        runUC4();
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

    // ================= UC3 =================
    static void runUC3() {

        System.out.println("=================================");
        System.out.println("Use Case 3: Centralized Room Inventory Management");
        System.out.println("=================================");

        HashMap<String, Integer> inventory = new HashMap<>();

        // Register room types
        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 2);

        System.out.println("\nCurrent Room Inventory:");

        for (String roomType : inventory.keySet()) {
            System.out.println(roomType + " → " + inventory.get(roomType) + " rooms available");
        }

        System.out.println("\nApplication terminated.");
    }

    // ================= UC4 =================
    static void runUC4() {

        System.out.println("=================================");
        System.out.println("Use Case 4: Room Search & Availability Check");
        System.out.println("=================================");

        // Inventory from UC3
        HashMap<String, Integer> inventory = new HashMap<>();
        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 0);

        // Room objects (details)
        Room r1 = new SingleRoom(true);
        Room r2 = new DoubleRoom(true);
        Room r3 = new SuiteRoom(false);

        Room[] rooms = {r1, r2, r3};

        System.out.println("\nAvailable Rooms:\n");

        for (Room room : rooms) {

            int count = inventory.get(room.roomType);

            if (count > 0) {
                room.displayDetails();
                System.out.println("Rooms Available: " + count + "\n");
            }
        }

        System.out.println("Search completed. System state unchanged.");
    }
}