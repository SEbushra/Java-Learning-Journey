package com.educationalplatformbackend.Repository;

import java.util.List;
import java.util.Optional;

import com.educationalplatformbackend.Model.Lesson;

public interface LessonRepository {

    public void save(Lesson lesson);

    public Optional<Lesson> findLessonById(int id);

    public List<Lesson> findAll();

    public void deleteById(int id);

    public void update(Lesson lesson);

}
