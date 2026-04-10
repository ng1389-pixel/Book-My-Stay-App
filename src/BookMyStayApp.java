import java.util.*;

/**
 * Book My Stay App - Hotel Booking System
 * Use Case 3: Centralized Room Inventory Management (v3.1)
 *
 * Demonstrates HashMap-based inventory management,
 * encapsulation, and single source of truth design.
 *
 * @author Book My Stay Team
 * @version 3.1
 */

// -------------------------
// Room Domain Model (unchanged conceptually)
// -------------------------
abstract class Room {
    protected String roomType;
    protected int beds;
    protected double price;

    public Room(String roomType, int beds, double price) {
        this.roomType = roomType;
        this.beds = beds;
        this.price = price;
    }

    public String getRoomType() {
        return roomType;
    }

    public void display() {
        System.out.println(roomType + " | Beds: " + beds + " | Price: ₹" + price);
    }
}

// Concrete Rooms
class SingleRoom extends Room {
    public SingleRoom() {
        super("Single Room", 1, 2000);
    }
}

class DoubleRoom extends Room {
    public DoubleRoom() {
        super("Double Room", 2, 3500);
    }
}

class SuiteRoom extends Room {
    public SuiteRoom() {
        super("Suite Room", 4, 6000);
    }
}

// -------------------------
// Inventory Manager (Centralized State)
// -------------------------
class RoomInventory {

    private Map<String, Integer> availabilityMap;

    // Constructor initializes inventory
    public RoomInventory() {
        availabilityMap = new HashMap<>();
    }

    // Register room type
    public void addRoomType(String roomType, int count) {
        availabilityMap.put(roomType, count);
    }

    // Get availability (read-only access)
    public int getAvailability(String roomType) {
        return availabilityMap.getOrDefault(roomType, 0);
    }

    // Update availability safely
    public void updateAvailability(String roomType, int count) {
        if (count < 0) {
            System.out.println("Invalid update: count cannot be negative");
            return;
        }
        availabilityMap.put(roomType, count);
    }

    // Increase availability
    public void increase(String roomType) {
        availabilityMap.put(roomType,
                availabilityMap.getOrDefault(roomType, 0) + 1);
    }

    // Decrease availability
    public void decrease(String roomType) {
        int current = availabilityMap.getOrDefault(roomType, 0);

        if (current > 0) {
            availabilityMap.put(roomType, current - 1);
        } else {
            System.out.println("No availability left for: " + roomType);
        }
    }

    // Display inventory
    public void displayInventory() {
        System.out.println("\n===== Current Room Inventory =====");
        for (String key : availabilityMap.keySet()) {
            System.out.println(key + " -> " + availabilityMap.get(key));
        }
        System.out.println("==================================");
    }
}

// -------------------------
// Main Application
// -------------------------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("   Book My Stay - Inventory System  ");
        System.out.println("            Version 3.1            ");
        System.out.println("===================================");

        // Step 1: Create Room objects (domain layer)
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Step 2: Initialize Inventory
        RoomInventory inventory = new RoomInventory();

        inventory.addRoomType(single.getRoomType(), 5);
        inventory.addRoomType(doubleRoom.getRoomType(), 3);
        inventory.addRoomType(suite.getRoomType(), 2);

        // Step 3: Display Rooms
        System.out.println("\nAvailable Room Types:");
        single.display();
        doubleRoom.display();
        suite.display();

        // Step 4: Show Inventory
        inventory.displayInventory();

        // Step 5: Simulate updates
        inventory.decrease("Single Room");
        inventory.decrease("Suite Room");
        inventory.increase("Double Room");

        // Step 6: Display updated inventory
        inventory.displayInventory();
    }
}