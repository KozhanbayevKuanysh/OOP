package models;

import enums.LessonType;
import users.Teacher;
import java.io.Serializable;
import java.util.Objects;

public class Lesson implements Serializable {

    private String lessonId;
    private LessonType lessonType;
    private Teacher teacher;
    private Room room;
    private String dayOfWeek;
    private String startTime;
    private String endTime;
    private String weekType; 

    public Lesson(String lessonId, LessonType lessonType, Teacher teacher, 
                  Room room, String dayOfWeek, String startTime, String endTime) {
        this.lessonId = lessonId;
        this.lessonType = lessonType;
        this.teacher = teacher;
        this.room = room;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public LessonType getLessonType() { return lessonType; }
    public Teacher getTeacher() { return teacher; }
    public Room getRoom() { return room; }
    public String getScheduleInfo() {
        return dayOfWeek + " " + startTime + "-" + endTime + " (" + lessonType + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Lesson)) return false;
        Lesson lesson = (Lesson) o;
        return Objects.equals(lessonId, lesson.lessonId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lessonId);
    }

    @Override
    public String toString() {
        return getScheduleInfo();
    }
}