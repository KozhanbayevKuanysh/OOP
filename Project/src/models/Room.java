package models;

import enums.RoomType;
import java.io.Serializable;
import java.util.Objects;

public class Room implements Serializable {

    private String roomId;
    private String number;
    private int capacity;
    private RoomType roomType;
    private String building;
    private boolean isAvailable = true;

    public Room(String roomId, String number, int capacity, RoomType roomType, String building) {
        this.roomId = roomId;
        this.number = number;
        this.capacity = capacity;
        this.roomType = roomType;
        this.building = building;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public int getCapacity() {
        return capacity;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public String getNumber() {
        return number;
    }

    public String getBuilding() {
        return building;
    }

    public String getRoomId() {
        return roomId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Room)) return false;
        Room room = (Room) o;
        return Objects.equals(roomId, room.roomId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(roomId);
    }

    @Override
    public String toString() {
        return building + " - Room " + number + " (" + roomType + ", Capacity: " + capacity + ")";
    }
}