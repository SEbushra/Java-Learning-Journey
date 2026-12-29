
package com.educationalplatformbackend.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.educationalplatformbackend.Model.Lesson;
import com.educationalplatformbackend.Model.Sheet;

import com.educationalplatformbackend.database.DatabaseConnection;

public class MySQLLessonRepository implements LessonRepository {

    @Override
    public void save(Lesson lesson) {
        String lessonSql = "INSERT INTO lessons (lesson_title, lesson_link, lesson_description) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement lessonStatement = connection.prepareStatement(
                        lessonSql, Statement.RETURN_GENERATED_KEYS)) {

            lessonStatement.setString(1, lesson.getLessonTitle());
            lessonStatement.setString(2, lesson.getLessonLink());
            lessonStatement.setString(3, lesson.getLessonDescription());

            lessonStatement.executeUpdate();

            int lessonId;

            try (ResultSet generatedLessonKeys = lessonStatement.getGeneratedKeys()) {

                if (!generatedLessonKeys.next()) {
                    throw new SQLException("Failed to retrieve generated lesson ID.");
                }

                lessonId = generatedLessonKeys.getInt(1);
            }

            for (Sheet sheet : lesson.getSheets()) {

                String sheetSql = "INSERT INTO lesson_sheets (lesson_id, sheet_link) VALUES (?, ?)";

                try (PreparedStatement sheetStatement = connection.prepareStatement(sheetSql)) {

                    sheetStatement.setInt(1, lessonId);
                    sheetStatement.setString(2, sheet.getLink());

                    sheetStatement.executeUpdate();
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save lesson.", e);
        }
    }

    @Override
    public Optional<Lesson> findLessonById(int id) {
        String sql = "SELECT * FROM lessons WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet lessonResultSet = statement.executeQuery()) {

                if (lessonResultSet.next()) {

                    List<Sheet> sheets = new ArrayList<>();

                    String sheetsSql = "SELECT * FROM lesson_sheets WHERE lesson_id = ?";

                    try (PreparedStatement sheetsStatement = connection.prepareStatement(sheetsSql)) {

                        sheetsStatement.setInt(1, id);

                        try (ResultSet sheetResultSet = sheetsStatement.executeQuery()) {

                            while (sheetResultSet.next()) {

                                Sheet sheet = new Sheet(
                                        sheetResultSet.getInt("id"),
                                        sheetResultSet.getInt("lesson_id"),
                                        sheetResultSet.getString("sheet_link"));

                                sheets.add(sheet);
                            }
                        }
                    }

                    Lesson lesson = new Lesson(
                            lessonResultSet.getInt("id"),
                            lessonResultSet.getString("lesson_title"),
                            lessonResultSet.getString("lesson_link"),
                            lessonResultSet.getString("lesson_description"),
                            sheets);

                    return Optional.of(lesson);
                }

                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to retrieve lesson.", e);
        }
    }

    @Override
    public List<Lesson> findAll() {
        String sql = "SELECT * FROM lessons";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {

            List<Lesson> lessons = new ArrayList<>();

            while (resultSet.next()) {

                int lessonId = resultSet.getInt("id");

                List<Sheet> sheets = new ArrayList<>();

                String sheetsSql = "SELECT * FROM lesson_sheets WHERE lesson_id = ?";

                try (PreparedStatement sheetsStatement = connection.prepareStatement(sheetsSql)) {

                    sheetsStatement.setInt(1, lessonId);

                    try (ResultSet sheetResultSet = sheetsStatement.executeQuery()) {

                        while (sheetResultSet.next()) {

                            Sheet sheet = new Sheet(
                                    sheetResultSet.getInt("id"),
                                    sheetResultSet.getInt("lesson_id"),
                                    sheetResultSet.getString("sheet_link"));

                            sheets.add(sheet);
                        }
                    }
                }

                Lesson lesson = new Lesson(
                        lessonId,
                        resultSet.getString("lesson_title"),
                        resultSet.getString("lesson_link"),
                        resultSet.getString("lesson_description"),
                        sheets);

                lessons.add(lesson);
            }

            return lessons;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to retrieve lessons.", e);
        }
    }

    @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM lessons WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete lesson.", e);
        }
    }

    @Override
    public void update(Lesson lesson) {

        String lessonSql = "UPDATE lessons SET lesson_title = ?, lesson_link = ?, lesson_description = ? WHERE id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement lessonStatement = connection.prepareStatement(lessonSql)) {

            lessonStatement.setString(1, lesson.getLessonTitle());
            lessonStatement.setString(2, lesson.getLessonLink());
            lessonStatement.setString(3, lesson.getLessonDescription());
            lessonStatement.setInt(4, lesson.getId());

            lessonStatement.executeUpdate();

            String deleteSheetsSql = "DELETE FROM lesson_sheets WHERE lesson_id = ?";

            try (PreparedStatement deleteStatement = connection.prepareStatement(deleteSheetsSql)) {

                deleteStatement.setInt(1, lesson.getId());
                deleteStatement.executeUpdate();
            }

            for (Sheet sheet : lesson.getSheets()) {

                String insertSheetSql = "INSERT INTO lesson_sheets (lesson_id, sheet_link) VALUES (?, ?)";

                try (PreparedStatement sheetStatement = connection.prepareStatement(insertSheetSql)) {

                    sheetStatement.setInt(1, lesson.getId());
                    sheetStatement.setString(2, sheet.getLink());

                    sheetStatement.executeUpdate();
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to update lesson.", e);
        }
    }

}
