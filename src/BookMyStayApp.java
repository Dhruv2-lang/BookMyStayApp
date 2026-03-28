import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Book My Stay - Complete System (UC1 to UC11)
 * Demonstrates Core Java + Data Structures + Concurrency
 */
 class BookMyStayFullApp {

    // ===================== UC9: ID GENERATOR =====================
    static class IdGenerator {
        private static AtomicInteger counter = new AtomicInteger(1);
        public static int generateId() {
            return counter.getAndIncrement();
        }
    }

    // ===================== UC2: ROOM =====================
    static class Room {
        private int id;
        private String type;
        private boolean available = true;

        public Room(int id, String type) {
            this.id = id;
            this.type = type;
        }

        public synchronized boolean book() {
            if (!available) return false;
            available = false;
            return true;
        }

        public int getId() { return id; }
        public boolean isAvailable() { return available; }
        public String getType() { return type; }
    }

    // ===================== UC5: GUEST =====================
    static class Guest {
        private String name;
        public Guest(String name) { this.name = name; }
        public String getName() { return name; }
    }

    // ===================== UC5: BOOKING =====================
    static class Booking {
        private int bookingId;
        private Room room;
        private Guest guest;

        public Booking(Room room, Guest guest) {
            this.bookingId = IdGenerator.generateId();
            this.room = room;
            this.guest = guest;
        }

        public void confirm() {
            System.out.println("BookingID " + bookingId +
                    " confirmed for " + guest.getName() +
                    " in Room " + room.getId());
        }
    }

    // ===================== UC3/4: ROOM SERVICE =====================
    static class RoomService {
        private List<Room> rooms = new ArrayList<>();

        public RoomService() {
            rooms.add(new Room(1, "Single"));
            rooms.add(new Room(2, "Double"));
            rooms.add(new Room(3, "Suite"));
        }

        public synchronized Room getAvailableRoom() {
            for (Room r : rooms) {
                if (r.isAvailable()) return r;
            }
            return null;
        }

        public void displayRooms() {
            for (Room r : rooms) {
                System.out.println("Room " + r.getId() +
                        " (" + r.getType() + ") Available: " + r.isAvailable());
            }
        }
    }

    // ===================== UC7: QUEUE =====================
    static class BookingQueue {
        private Queue<Guest> queue = new LinkedList<>();

        public synchronized void addGuest(Guest g) {
            queue.add(g);
            System.out.println(g.getName() + " added to queue");
        }

        public synchronized Guest getNextGuest() {
            return queue.poll();
        }
    }

    // ===================== UC6/8/10: BOOKING SERVICE =====================
    static class BookingService {
        private RoomService roomService;
        private Set<Integer> bookedRooms = new HashSet<>();

        public BookingService(RoomService roomService) {
            this.roomService = roomService;
        }

        public synchronized void processBooking(Guest guest) {

            Room room = roomService.getAvailableRoom();

            if (room == null) {
                System.out.println("No rooms available for " + guest.getName());
                return;
            }

            // Prevent double booking
            if (bookedRooms.contains(room.getId())) {
                System.out.println("Room already booked!");
                return;
            }

            boolean success = room.book();

            if (success) {
                bookedRooms.add(room.getId());
                Booking booking = new Booking(room, guest);
                booking.confirm();
            } else {
                System.out.println("Failed booking for " + guest.getName());
            }
        }
    }

    // ===================== UC11: THREAD =====================
    static class BookingProcessor extends Thread {
        private BookingQueue queue;
        private BookingService service;

        public BookingProcessor(BookingQueue queue, BookingService service) {
            this.queue = queue;
            this.service = service;
        }

        public void run() {
            while (true) {
                Guest guest = queue.getNextGuest();

                if (guest != null) {
                    service.processBooking(guest);
                }

                try {
                    Thread.sleep(500);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // ===================== UC1: MAIN =====================
    public static void main(String[] args) {

        System.out.println("===== Book My Stay v1.0 =====");

        // UC3: Setup
        RoomService roomService = new RoomService();
        BookingService bookingService = new BookingService(roomService);
        BookingQueue queue = new BookingQueue();

        // UC4: Display Rooms
        roomService.displayRooms();

        // UC7: Add Guests
        queue.addGuest(new Guest("Dhruv"));
        queue.addGuest(new Guest("Aarav"));
        queue.addGuest(new Guest("Mahathi"));
        queue.addGuest(new Guest("Krishansh"));

        // UC11: MULTI THREADING
        BookingProcessor t1 = new BookingProcessor(queue, bookingService);
        BookingProcessor t2 = new BookingProcessor(queue, bookingService);

        t1.start();
        t2.start();
    }
}