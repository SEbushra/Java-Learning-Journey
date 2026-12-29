package com.educationalplatformbackend;

import com.educationalplatformbackend.Controller.LessonController;
import com.educationalplatformbackend.Repository.MySQLLessonRepository;
import com.educationalplatformbackend.Server.ACMWServer;
import com.educationalplatformbackend.Service.LessonService;

public class Main {
    public static void main(String[] args) {

        MySQLLessonRepository repository = new MySQLLessonRepository();

        LessonService lessonService = new LessonService(repository);

        LessonController lessonController = new LessonController(lessonService);

        ACMWServer server = new ACMWServer(lessonController);

        server.start();
    }
}
