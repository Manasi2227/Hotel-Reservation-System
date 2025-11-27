package hotel;

import java.util.ArrayList;
import java.util.List;


public class RoomManagement {
    
    private List<Room> rooms = new ArrayList<>();

    // CREATE
    public void addRoom(Room room) {
        rooms.add(room);
        System.out.println("Room added successfully!");
    }

    // READ ALL
    public void viewRooms() {
        if (rooms.isEmpty()) {
            System.out.println("No rooms available!");
            return;
        }
        
        for (Room room : rooms) {
            System.out.println(room);
        }
    }

    // READ BY ID (Search)
    public Room searchRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    // UPDATE
    public boolean updateRoom(int roomNumber, String type, double price, boolean availability) {
        Room room = searchRoom(roomNumber);
        if (room == null) return false;

        room.setRoomType(type);
        room.setPricePerNight(price);
        room.setAvailable(availability);
        return true;
    }

    // DELETE
    public boolean deleteRoom(int roomNumber) {
        Room room = searchRoom(roomNumber);
        if (room != null) {
            rooms.remove(room);
            return true;
        }
        return false;
    }
}
