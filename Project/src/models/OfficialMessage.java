package models;

import users.Employee;
import java.io.Serializable;
import java.time.LocalDateTime;

public class OfficialMessage implements Serializable {

    private String messageId;
    private Employee sender;
    private String content;
    private String eventType;
    private Room room;
    private String eventDate;
    private String timestamp;

    public OfficialMessage(Employee sender, String content, String eventType, Room room, String eventDate) {
        this.messageId = "OFF" + System.currentTimeMillis();
        this.sender = sender;
        this.content = content;
        this.eventType = eventType;
        this.room = room;
        this.eventDate = eventDate;
        this.timestamp = LocalDateTime.now().toString();
    }

    public Employee getSender() {
        return sender;
    }

    public String getEventType() {
        return eventType;
    }

    public Room getRoom() {
        return room;
    }

    public String getEventDate() {
        return eventDate;
    }

    public String getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "[OFFICIAL] " + eventType + " | " + content + 
               " | Room: " + (room != null ? room.getNumber() : "N/A") +
               " | Date: " + eventDate;
    }
}