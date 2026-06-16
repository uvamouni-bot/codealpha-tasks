import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;

class Room {

    int roomNumber;
    String category;
    double price;
    boolean available;
    String customerName;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.available = true;
        this.customerName = "";
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<Room>();
    static String FILE_NAME = "bookings.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Deluxe", 4000));
        rooms.add(new Room(103, "Suite", 7000));
        rooms.add(new Room(104, "Standard", 2000));
        rooms.add(new Room(105, "Deluxe", 4000));

        loadBookings();

        int choice = 0;

        while (choice != 5) {

            System.out.println("\n=================================");
            System.out.println("     HOTEL RESERVATION SYSTEM");
            System.out.println("=================================");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewAvailableRooms();
                    break;

                case 2:
                    bookRoom(sc);
                    break;

                case 3:
                    cancelReservation(sc);
                    break;

                case 4:
                    viewBookingDetails();
                    break;

                case 5:
                    System.out.println("Thank You For Using The System!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }

    public static void viewAvailableRooms() {

        System.out.println("\n----- AVAILABLE ROOMS -----");

        boolean found = false;

        for (Room room : rooms) {

            if (room.available) {

                found = true;

                System.out.println(
                        "Room Number : " + room.roomNumber +
                        "\nCategory    : " + room.category +
                        "\nPrice       : Rs." + room.price +
                        "\n----------------------------");
            }
        }

        if (!found) {
            System.out.println("No Rooms Available.");
        }
    }

    public static void bookRoom(Scanner sc) {

        System.out.print("Enter Room Number: ");
        int roomNumber = sc.nextInt();
        sc.nextLine();

        Room selectedRoom = null;

        for (Room room : rooms) {

            if (room.roomNumber == roomNumber) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Room Not Found!");
            return;
        }

        if (!selectedRoom.available) {
            System.out.println("Room Already Booked!");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        System.out.println("\n----- PAYMENT -----");
        System.out.println("Room Price : Rs." + selectedRoom.price);
        System.out.println("Processing Payment...");
        System.out.println("Payment Successful!");

        selectedRoom.available = false;
        selectedRoom.customerName = customerName;

        saveBookings();

        System.out.println("Room Booked Successfully!");
    }

    public static void cancelReservation(Scanner sc) {

        System.out.print("Enter Room Number: ");
        int roomNumber = sc.nextInt();

        Room selectedRoom = null;

        for (Room room : rooms) {

            if (room.roomNumber == roomNumber) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Room Not Found!");
            return;
        }

        if (selectedRoom.available) {
            System.out.println("This Room Is Not Reserved.");
            return;
        }

        selectedRoom.available = true;
        selectedRoom.customerName = "";

        saveBookings();

        System.out.println("Reservation Cancelled Successfully!");
    }

    public static void viewBookingDetails() {

        System.out.println("\n----- BOOKING DETAILS -----");

        boolean found = false;

        for (Room room : rooms) {

            if (!room.available) {

                found = true;

                System.out.println(
                        "Room Number : " + room.roomNumber +
                        "\nCustomer    : " + room.customerName +
                        "\nCategory    : " + room.category +
                        "\nPrice       : Rs." + room.price +
                        "\nStatus      : Booked" +
                        "\n----------------------------");
            }
        }

        if (!found) {
            System.out.println("No Active Reservations.");
        }
    }

    public static void saveBookings() {

        try {

            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME));

            for (Room room : rooms) {

                if (!room.available) {

                    writer.println(
                            room.roomNumber + "," +
                            room.customerName + "," +
                            room.category + "," +
                            room.price);
                }
            }

            writer.close();

        } catch (Exception e) {

            System.out.println("Error Saving Bookings.");
        }
    }

    public static void loadBookings() {

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return;
            }

            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {

                String line = fileScanner.nextLine();

                String[] data = line.split(",");

                int roomNumber = Integer.parseInt(data[0]);
                String customerName = data[1];

                for (Room room : rooms) {

                    if (room.roomNumber == roomNumber) {

                        room.available = false;
                        room.customerName = customerName;
                    }
                }
            }

            fileScanner.close();

        } catch (Exception e) {

            System.out.println("Error Loading Bookings.");
        }
    }
}