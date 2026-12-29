package com.educationalplatformbackend.Model;

public class Sheet {
    private int id;
    private String link;
    private int lessonId;

    public Sheet(int id, int lessonId, String link) {
        this.id = id;
        this.link = link;
        this.lessonId = lessonId;
    }

    public int getId() {
        return id;
    }

    public String getLink() {
        return link;
    }

    public int getLessonId() {
        return lessonId;
    }

}
