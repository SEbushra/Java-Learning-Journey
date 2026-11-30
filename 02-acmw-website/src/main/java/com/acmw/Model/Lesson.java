import java.util.List;

public class Lesson {
    private int id;
    private String lessonTitle;
    private String lessonLink;
    private String lessonDescription;
    List<String> sheets;

    Lesson(String lessonTitle, String lessonLink, String lessonDescription, List<String> sheets) {
        this.lessonTitle = lessonTitle;
        this.lessonLink = lessonLink;
        this.lessonDescription = lessonDescription;

    }

}
