
package com.educationalplatformbackend.Controller;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

import com.educationalplatformbackend.Model.Lesson;
import com.educationalplatformbackend.Model.Sheet;
import com.educationalplatformbackend.Service.LessonService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

public class LessonController implements HttpHandler {

    private final LessonService lessonService;
    private final Gson gson = new Gson();

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {

        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();

        try {

            switch (method) {

                case "GET":

                    if (path.equals("/lessons")) {

                        List<Lesson> lessons = lessonService.getAllLessons();
                        sendJson(exchange, 200, gson.toJson(lessons));

                    } else if (path.matches("/lessons/\\d+")) {

                        int id = Integer.parseInt(
                                path.substring("/lessons/".length()));

                        Optional<Lesson> lesson = lessonService.getLessonById(id);

                        if (lesson.isPresent()) {
                            sendJson(exchange, 200, gson.toJson(lesson.get()));
                        } else {
                            sendJson(exchange, 404, "{\"message\":\"Lesson not found\"}");
                        }

                    } else {
                        sendJson(exchange, 404, "{\"message\":\"Endpoint not found\"}");
                    }

                    break;

                case "POST":

                    if (path.equals("/lessons")) {

                        JsonObject data = readRequestBody(exchange);

                        String title = data.get("title").getAsString();
                        String link = data.get("link").getAsString();
                        String description = data.get("description").getAsString();

                        List<Sheet> sheets = parseSheets(data, 0);

                        lessonService.addLesson(title, link, description, sheets);

                        sendJson(exchange, 201, "{\"message\":\"Lesson created\"}");

                    } else {
                        sendJson(exchange, 404, "{\"message\":\"Endpoint not found\"}");
                    }

                    break;

                case "PUT":

                    if (path.matches("/lessons/\\d+")) {

                        int id = Integer.parseInt(
                                path.substring("/lessons/".length()));

                        JsonObject data = readRequestBody(exchange);

                        String title = data.get("title").getAsString();
                        String link = data.get("link").getAsString();
                        String description = data.get("description").getAsString();

                        List<Sheet> sheets = parseSheets(data, id);

                        lessonService.editLesson(id, title, link, description, sheets);

                        sendJson(exchange, 200, "{\"message\":\"Lesson updated\"}");

                    } else {
                        sendJson(exchange, 404, "{\"message\":\"Endpoint not found\"}");
                    }

                    break;

                case "DELETE":

                    if (path.matches("/lessons/\\d+")) {

                        int id = Integer.parseInt(
                                path.substring("/lessons/".length()));

                        lessonService.deleteLesson(id);

                        sendJson(exchange, 200, "{\"message\":\"Lesson deleted\"}");

                    } else {
                        sendJson(exchange, 404, "{\"message\":\"Endpoint not found\"}");
                    }

                    break;

                default:
                    sendJson(exchange, 405, "{\"message\":\"Method not allowed\"}");
            }

        } catch (IllegalArgumentException e) {

            int status = e.getMessage().equals("Lesson not found.") ? 404 : 400;

            sendJson(exchange, status,
                    gson.toJson(new ErrorResponse(e.getMessage())));
        }
    }

    private JsonObject readRequestBody(HttpExchange exchange) throws IOException {

        String body = new String(
            //why do we need bytes for HTTP?
            //Because computers transmit and receive data as bytes.
                exchange.getRequestBody().readAllBytes(),
                StandardCharsets.UTF_8);

        return JsonParser.parseString(body).getAsJsonObject();
    }

    private List<Sheet> parseSheets(JsonObject data, int lessonId) {

        List<Sheet> sheets = new java.util.ArrayList<>();

        if (data.has("sheets") && !data.get("sheets").isJsonNull()) {

            JsonArray array = data.getAsJsonArray("sheets");

            for (int i = 0; i < array.size(); i++) {

                String link = array.get(i)
                        .getAsJsonObject()
                        .get("link")
                        .getAsString();

                sheets.add(new Sheet(0, lessonId, link));
            }
        }

        return sheets;
    }

    private void sendJson(HttpExchange exchange, int status, String json)
            throws IOException {

        byte[] response = json.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
                "Content-Type", "application/json; charset=UTF-8");

        exchange.sendResponseHeaders(status, response.length);

        try (var output = exchange.getResponseBody()) {
            output.write(response);
        }
    }

    private static class ErrorResponse {
        private final String message;

        public ErrorResponse(String message) {
            this.message = message;
        }
    }
}
