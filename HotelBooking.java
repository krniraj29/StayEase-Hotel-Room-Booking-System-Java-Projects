import java.util.ArrayList;
import java.util.Scanner;

public class HotelBooking {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        hotel.addRoom(new StandardRoom(101));
        hotel.addRoom(new StandardRoom(102));
        hotel.addRoom(new DeluxeRoom(201));

        while (true) {
            System.out.println("\n1.Show rooms  2.Book  3.Cancel  4.Exit");
            String choice = sc.nextLine();
            if (choice.equals("1")) {
                hotel.showAvailable();
            } else if (choice.equals("2")) {
                System.out.print("Guest name: ");
                String guest = sc.nextLine();
                int room = readNumber("Room number: ");
                int nights = readNumber("Nights: ");
                hotel.book(guest, room, nights);
            } else if (choice.equals("3")) {
                hotel.cancel(readNumber("Room number: "));
            } else if (choice.equals("4")) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    // Returns -1 if the input isn't a number.
    static int readNumber(String message) {
        System.out.print(message);
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

abstract class Room {
    private int number;
    private boolean available = true;

    Room(int number) { this.number = number; }

    int getNumber() { return number; }
    boolean isAvailable() { return available; }
    void setAvailable(boolean value) { available = value; }

    abstract double getPricePerNight();
    abstract String getType();
}

class StandardRoom extends Room {
    StandardRoom(int number) { super(number); }
    double getPricePerNight() { return 1500; }
    String getType() { return "Standard"; }
}

class DeluxeRoom extends Room {
    DeluxeRoom(int number) { super(number); }
    double getPricePerNight() { return 3000; }
    String getType() { return "Deluxe"; }
}

class Booking {
    String guest;
    Room room;
    int nights;

    Booking(String guest, Room room, int nights) {
        this.guest = guest;
        this.room = room;
        this.nights = nights;
    }

       double calculateBill() { return room.getPricePerNight() * nights; }
}

class Hotel {
    private ArrayList<Room> rooms = new ArrayList<>();
    private ArrayList<Booking> bookings = new ArrayList<>();

    void addRoom(Room r) { rooms.add(r); }

    void showAvailable() {
        for (Room r : rooms) {
            if (r.isAvailable()) {
                System.out.println(r.getNumber() + " " + r.getType() + " Rs." + r.getPricePerNight());
            }
        }
    }

    void book(String guest, int roomNumber, int nights) {
        if (nights <= 0) {
            System.out.println("Nights must be at least 1.");
            return;
        }
        for (Room r : rooms) {
            if (r.getNumber() == roomNumber && r.isAvailable()) {
                Booking b = new Booking(guest, r, nights);
                bookings.add(b);
                r.setAvailable(false);
                System.out.println("Booked! Total bill: Rs." + b.calculateBill());
                return;
            }
        }
        System.out.println("Room not available.");
    }

    void cancel(int roomNumber) {
        for (Booking b : bookings) {
            if (b.room.getNumber() == roomNumber) {
                b.room.setAvailable(true);
                bookings.remove(b);
                System.out.println("Booking cancelled.");
                return; // its stop the Program right after removing
            }
        }
        System.out.println("No booking found.");
    }
}