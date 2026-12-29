package com.acmw;

import com.acmw.Controller.LessonController;
import com.acmw.Repository.MySQLLessonRepository;
import com.acmw.Server.ACMWServer;
import com.acmw.Service.LessonService;

public class Main {
    public static void main(String[] args) {

        MySQLLessonRepository repository = new MySQLLessonRepository();

        LessonService lessonService = new LessonService(repository);

        LessonController lessonController = new LessonController(lessonService);

        ACMWServer server = new ACMWServer(lessonController);

        server.start();
    }
}
