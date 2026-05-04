package models;

import users.Employee;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class Message implements Serializable {

    private String messageId;
    private Employee sender;
    private Employee receiver;
    private String content;
    private String timestamp;
    private boolean isRead = false;

    public Message(Employee sender, Employee receiver, String content) {
        this.messageId = "MSG" + System.currentTimeMillis();
        this.sender = sender;
        this.receiver = receiver;
        this.content = content;
        this.timestamp = LocalDateTime.now().toString();
    }

    public void markAsRead() {
        this.isRead = true;
    }

    public Employee getSender() {
        return sender;
    }

    public Employee getReceiver() {
        return receiver;
    }

    public String getContent() {
        return content;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public boolean isRead() {
        return isRead;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Message)) return false;
        Message message = (Message) o;
        return Objects.equals(messageId, message.messageId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(messageId);
    }

    @Override
    public String toString() {
        return "From: " + sender.getFullName() + " → To: " + receiver.getFullName() +
               " | " + content.substring(0, Math.min(30, content.length())) + "...";
    }
}