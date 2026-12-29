package com.educationalplatformbackend.Model;

import java.util.ArrayList;
import java.util.List;

public class Lesson {
    private int id;
    private String lessonTitle;
    private String lessonLink;
    private String lessonDescription;
    private List<Sheet> sheets;

    public Lesson(String lessonTitle, String lessonLink, String lessonDescription, List<Sheet> sheets) {
        setLessonTitle(lessonTitle);
        setLessonLink(lessonLink);
        setLessonDescription(lessonDescription);
        setSheets(sheets);

    }

    public Lesson(int id, String lessonTitle, String lessonLink,
            String lessonDescription, List<Sheet> sheets) {

        this(lessonTitle, lessonLink, lessonDescription, sheets);
        this.id = id;
    }

    public void setLessonTitle(String lessonTitle) {
        if (lessonTitle == null || lessonTitle.isBlank()) {
            throw new IllegalArgumentException("Lesson title cannot be empty.");
        }

        this.lessonTitle = lessonTitle.trim();
    }

    public void setLessonLink(String lessonLink) {
        if (lessonLink == null || lessonLink.isBlank()) {
            throw new IllegalArgumentException("Lesson link cannot be empty.");
        }

        this.lessonLink = lessonLink.trim();
    }

    public void setLessonDescription(String lessonDescription) {
        if (lessonDescription == null || lessonDescription.isBlank()) {
            throw new IllegalArgumentException("Lesson description cannot be empty.");
        }

        this.lessonDescription = lessonDescription.trim();
    }

    public void setSheets(List<Sheet> sheets) {
        if (sheets == null) {
            this.sheets = new ArrayList<>();
        }

        else {
            this.sheets = new ArrayList<>(sheets);
        }
    }

    public String getLessonTitle() {
        return lessonTitle;
    }

    public String getLessonLink() {
        return lessonLink;
    }

    public String getLessonDescription() {
        return lessonDescription;
    }

    public List<Sheet> getSheets() {
        return new ArrayList<>(sheets);
    }

    public int getId() {
        return id;
    }

    public static class Builder {
        private String lessonTitle;
        private String lessonLink;
        private String lessonDescription;
        private List<Sheet> sheets = new ArrayList<>();;

        public Builder lessonTitle(String lessonTitle) {
            this.lessonTitle = lessonTitle;
            return this;
        }

        public Builder lessonLink(String lessonLink) {
            this.lessonLink = lessonLink;
            return this;
        }

        public Builder lessonDescription(String lessonDescription) {
            this.lessonDescription = lessonDescription;
            return this;
        }

        public Builder sheets(List<Sheet> sheets) {
            this.sheets = sheets;
            return this;
        }

        public Lesson build() {
            return new Lesson(
                    lessonTitle,
                    lessonLink,
                    lessonDescription,
                    sheets);
        }
    }

}
