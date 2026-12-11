package main.java.com.acmw.Repository;

import java.util.List;

public interface LessonRepository {

    
    public save(Lesson lesson);

    public findLessonById(int id);

    findAll();
    
    void deleteById(int id);

}
