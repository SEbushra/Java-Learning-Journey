package com.educationalplatformbackend.Service;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

import com.educationalplatformbackend.Model.Lesson;
import com.educationalplatformbackend.Model.Sheet;
import com.educationalplatformbackend.Repository.LessonRepository;

public class LessonService {

    private final LessonRepository lessonRepository;

    public LessonService(LessonRepository lessonRepository) {
        this.lessonRepository = lessonRepository;
    }

    public void addLesson(String title, String link, String description, List<Sheet> sheets) {

        Lesson lesson = new Lesson.Builder()
                .lessonTitle(title)
                .lessonLink(link)
                .lessonDescription(description)
                .sheets(sheets)
                .build();

        lessonRepository.save(lesson);
    }

    public void editLesson(int id, String title, String link,
            String description, List<Sheet> sheets) {

        Optional<Lesson> result = lessonRepository.findLessonById(id);

        if (result.isEmpty()) {
            throw new IllegalArgumentException("Lesson not found.");
        }

        Lesson lesson = result.get();

        lesson.setLessonTitle(title);
        lesson.setLessonLink(link);
        lesson.setLessonDescription(description);
        lesson.setSheets(sheets);

        lessonRepository.update(lesson);
    }

    public void deleteLesson(int id) {
        if (lessonRepository.findLessonById(id).isEmpty()) {
            throw new IllegalArgumentException("Lesson not found.");
        }

        lessonRepository.deleteById(id);
    }

    public Optional<Lesson> getLessonById(int id) {
        return lessonRepository.findLessonById(id);
    }

    public List<Lesson> getAllLessons() {
        return lessonRepository.findAll();
    }
}
