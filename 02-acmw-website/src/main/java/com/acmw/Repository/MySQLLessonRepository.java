package main.java.com.acmw.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.acmw.Model.Lesson;
import com.acmw.Model.Sheet;
import java.sql.ResultSet;
import java.sql.Statement;

import main.java.com.acmw.database.DatabaseConnection;

public class MySQLLessonRepository {

    @Override
    public void save(Lesson lesson) {
        String lessonSql = "INSERT INTO lessons (lesson_title, lesson_link, lesson_description) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement lessonStatement = connection.prepareStatement(lessonSql,
                        Statement.RETURN_GENERATED_KEYS);) {
            lessonStatement.setString(1, lesson.getLessonTitle());
            lessonStatement.setString(2, lesson.getLessonLink());
            lessonStatement.setString(3, lesson.getLessonDescription());
            lessonStatement.executeUpdate();

            Resultset generatedLessonKeys = lessonStatement.getGeneratedKeys();
            int lessonId;

            // next() moves to the first row and returns true if it exists.
            if (generatedLessonKeys.next()) {
                lessonId = generatedLessonKeys.getInt(1);
            }

            for (Sheet sheet : lesson.getSheets()) {
                String sheetSql = "INSERT INTO SHEET TABLE (id,name,link,lessonID) , VALUES(?,?,?,?)";

                try (PreparedStatement sheetStatement = connection.prepareStatement(sheetSql);) {
                    sheetStatement.setInt(1, sheet.getId());
                    sheetStatement.setString(2, sheet.getLink);
                    sheetStatement.setInt(3, lessonId);
                    sheetStatement.executeUpdate();

                }

            }

        }

        catch (SQLException e) {
            throw new RuntimeException("faild to save lesson.", e);
        }

    }
}
