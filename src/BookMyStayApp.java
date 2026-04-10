import java.util.*;

/**
 * Book My Stay App - Hotel Booking System
 * Use Case 2: Basic Room Types & Static Availability (v2.1)
 *
 * Demonstrates abstraction, inheritance, polymorphism,
 * encapsulation, and static availability representation.
 *
 * @author Book My Stay Team
 * @version 2.1
 */

// -------------------------
// Abstract Class: Room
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

    public int getBeds() {
        return beds;
    }

    public double getPrice() {
        return price;
    }

    public void displayRoomDetails(int availability) {
        System.out.println("Room Type      : " + roomType);
        System.out.println("Beds           : " + beds);
        System.out.println("Price per Night: ₹" + price);
        System.out.println("Availability   : " + availability);
        System.out.println("-----------------------------------");
    }
}

// -------------------------
// Single Room
// -------------------------
class SingleRoom extends Room {

    public SingleRoom() {
        super("Single Room", 1, 2000);
    }
}

// -------------------------
// Double Room
// -------------------------
class DoubleRoom extends Room {

    public DoubleRoom() {
        super("Double Room", 2, 3500);
    }
}

// -------------------------
// Suite Room
// -------------------------
class SuiteRoom extends Room {

    public SuiteRoom() {
        super("Suite Room", 4, 6000);
    }
}

// -------------------------
// Main Application
// -------------------------
public class BookMyStayApp {

    public static void main(String[] args) {

        // Step 1: Create Room Objects (Polymorphism)
        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        // Step 2: Static Availability Variables (No Data Structures yet)
        int singleRoomAvailability = 5;
        int doubleRoomAvailability = 3;
        int suiteRoomAvailability = 2;

        // Step 3: Display Room Information
        System.out.println("===================================");
        System.out.println("     Book My Stay - Room Info      ");
        System.out.println("            Version 2.1            ");
        System.out.println("===================================");

        singleRoom.displayRoomDetails(singleRoomAvailability);
        doubleRoom.displayRoomDetails(doubleRoomAvailability);
        suiteRoom.displayRoomDetails(suiteRoomAvailability);
    }
}