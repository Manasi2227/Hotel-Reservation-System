package hotel;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        RoomManagement rm = new RoomManagement();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM - ROOM MANAGEMENT =====");
            System.out.println("1. Add Room");
            System.out.println("2. View All Rooms");
            System.out.println("3. Search Room");
            System.out.println("4. Update Room");
            System.out.println("5. Delete Room");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:  
                    System.out.print("Enter room number: ");
                    int number = sc.nextInt();

                    System.out.print("Enter room type: ");
                    sc.nextLine();
                    String type = sc.nextLine();

                    System.out.print("Enter price per night: ");
                    double price = sc.nextDouble();

                    System.out.print("Is room available? (true/false): ");
                    boolean available = sc.nextBoolean();

                    rm.addRoom(new Room(number, type, price, available));
                    break;

                case 2:
                    rm.viewRooms();
                    break;

                case 3:
                    System.out.print("Enter room number to search: ");
                    int searchNum = sc.nextInt();
                    Room found = rm.searchRoom(searchNum);

                    if (found != null)
                        System.out.println("Room Found: " + found);
                    else
                        System.out.println("Room not found.");
                    break;

                case 4:
                    System.out.print("Enter room number to update: ");
                    int updateNum = sc.nextInt();

                    System.out.print("Enter new room type: ");
                    sc.nextLine();
                    String newType = sc.nextLine();

                    System.out.print("Enter new price: ");
                    double newPrice = sc.nextDouble();

                    System.out.print("Is available? (true/false): ");
                    boolean newAvail = sc.nextBoolean();

                    boolean updated = rm.updateRoom(updateNum, newType, newPrice, newAvail);

                    if (updated)
                        System.out.println("Room updated!");
                    else
                        System.out.println("Room not found!");
                    break;

                case 5:
                    System.out.print("Enter room number to delete: ");
                    int deleteNum = sc.nextInt();

                    if (rm.deleteRoom(deleteNum))
                        System.out.println("Room deleted!");
                    else
                        System.out.println("Room not found!");
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
