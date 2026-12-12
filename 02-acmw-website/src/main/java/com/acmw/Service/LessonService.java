package com.acmw.Service;

public class LessonService {
    private final LessonRepository lessonRepository;

    public LessonService(LessonRepository lessonRepository) {
        this.lessonRepository = lessonRepository;
    }

    public Lesson addLesson(String title, String link, String description, List<String> sheets) {
        if (sheets == null) {
            sheets = new ArrayList<String>();
        }
        Lesson lesson = new Lesson(title, link, description, sheets);

        Lesson savedLesson = lessonRepository.save(lesson);
        return savedLesson;
    }

    public Lesson editLesson(int id, String title, String link, String description, List<String> sheets) {
        Optional<Lesson> result = lessonRepository.findLessonById(id);

        if (result.isEmpty()) {
            throw new IllegalArgumentException("Lesson not found.");
        }

        Lesson lesson = result.get();

        lesson.setLessonTitle(title);
        lesson.setLessonLink(link);
        lesson.setLessonDescription(description);
        lesson.setSheets(sheets);
        return lessonRepository.save(lesson);

    }

    public void deleteLesson(int id) {
        if (lessonRepository.findLessonById(id).isEmpty()) {
            throw new IllegalArgumentException("Lesson not found.");
        }

        lessonRepository.deleteById(id);
    }
}
