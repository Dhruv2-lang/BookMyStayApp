import java.util.*;

abstract class Room {
    String roomType;
    int price;

    Room(String roomType, int price) {
        this.roomType = roomType;
        this.price = price;
    }

    abstract void displayDetails();
}

class SingleRoom extends Room {
    SingleRoom() { super("Single Room", 1000); }

    void displayDetails() {
        System.out.println(roomType + " | ₹" + price);
    }
}

class DoubleRoom extends Room {
    DoubleRoom() { super("Double Room", 2000); }

    void displayDetails() {
        System.out.println(roomType + " | ₹" + price);
    }
}

class SuiteRoom extends Room {
    SuiteRoom() { super("Suite Room", 4000); }

    void displayDetails() {
        System.out.println(roomType + " | ₹" + price);
    }
}

class Reservation {
    String guestName;
    String roomType;
    int roomId;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

class AddOnService {
    String name;
    int price;

    AddOnService(String name, int price) {
        this.name = name;
        this.price = price;
    }
}

public class BookMyStayApp {

    static int roomIdCounter = 100;

    public static void main(String[] args) {
        runUC8(); // change to runUC1 → runUC8
    }

    // ================= UC1 =================
    static void runUC1() {
        System.out.println("Welcome to BookMyStay v1.0");
    }

    // ================= UC2 =================
    static void runUC2() {
        new SingleRoom().displayDetails();
        new DoubleRoom().displayDetails();
        new SuiteRoom().displayDetails();
    }

    // ================= UC3 =================
    static HashMap<String, Integer> runUC3() {
        HashMap<String, Integer> inventory = new HashMap<>();
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 2);
        inventory.put("Suite Room", 1);
        return inventory;
    }

    // ================= UC4 =================
    static void runUC4(HashMap<String, Integer> inventory) {
        System.out.println("\nAvailable Rooms:");
        for (String type : inventory.keySet()) {
            if (inventory.get(type) > 0) {
                System.out.println(type + " → " + inventory.get(type));
            }
        }
    }

    // ================= UC5 =================
    static Queue<Reservation> runUC5() {
        Queue<Reservation> queue = new LinkedList<>();
        queue.add(new Reservation("Alice", "Single Room"));
        queue.add(new Reservation("Bob", "Double Room"));
        queue.add(new Reservation("Charlie", "Suite Room"));
        return queue;
    }

    // ================= UC6 =================
    static List<Reservation> runUC6() {

        HashMap<String, Integer> inventory = runUC3();
        Queue<Reservation> queue = runUC5();

        List<Reservation> confirmed = new ArrayList<>();

        while (!queue.isEmpty()) {
            Reservation r = queue.poll();

            if (inventory.get(r.roomType) > 0) {
                r.roomId = ++roomIdCounter;
                inventory.put(r.roomType, inventory.get(r.roomType) - 1);

                confirmed.add(r);

                System.out.println("Confirmed: " + r.guestName +
                        " | " + r.roomType +
                        " | RoomID: " + r.roomId);
            }
        }

        return confirmed;
    }

    // ================= UC7 =================
    static void runUC7() {

        List<Reservation> confirmed = runUC6();

        AddOnService wifi = new AddOnService("WiFi", 200);
        AddOnService breakfast = new AddOnService("Breakfast", 300);

        HashMap<Integer, List<AddOnService>> serviceMap = new HashMap<>();

        for (Reservation r : confirmed) {

            List<AddOnService> services = new ArrayList<>();
            services.add(wifi);
            services.add(breakfast);

            serviceMap.put(r.roomId, services);

            int total = 0;

            System.out.println("\nGuest: " + r.guestName);

            for (AddOnService s : services) {
                System.out.println("- " + s.name + " ₹" + s.price);
                total += s.price;
            }

            System.out.println("Add-on Cost: ₹" + total);
        }
    }

    // ================= UC8 =================
    static void runUC8() {

        System.out.println("=== Booking History & Reporting ===");

        List<Reservation> confirmed = runUC6();

        // Booking history (insertion order)
        List<Reservation> history = new ArrayList<>(confirmed);

        System.out.println("\nBooking History:");

        for (Reservation r : history) {
            System.out.println("Guest: " + r.guestName +
                    " | Room: " + r.roomType +
                    " | ID: " + r.roomId);
        }

        // Simple report
        System.out.println("\n=== Report ===");
        System.out.println("Total Bookings: " + history.size());

        HashMap<String, Integer> report = new HashMap<>();

        for (Reservation r : history) {
            report.put(r.roomType, report.getOrDefault(r.roomType, 0) + 1);
        }

        for (String type : report.keySet()) {
            System.out.println(type + " booked: " + report.get(type));
        }
    }
}