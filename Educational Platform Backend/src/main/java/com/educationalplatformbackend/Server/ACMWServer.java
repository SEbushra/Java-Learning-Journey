package com.educationalplatformbackend.Server;

import com.educationalplatformbackend.Controller.LessonController;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.IOException;

public class ACMWServer {
    private final LessonController lessonController;

    public ACMWServer(LessonController lessonController) {
        this.lessonController = lessonController;

    }

    // Java automatically initializes instance variables of reference types to null:
    HttpServer server;

    public void start() {

        try {
            if (server != null) {
                return;
            }
            server = HttpServer.create(
                    new InetSocketAddress(8080), 0);

            server.createContext("/lessons", lessonController);
            server.start();
            // 1.The frontend sends an HTTP Request.
            // 2.The HTTP Server receives it and creates an HttpExchange object.
            // 3.exchange gives our Controller access to the request and the tools needed to
            // prepare the response.
            // 4.Our Controller writes the response using exchange.
            // 5.The HTTP Server sends that response over the network to the frontend.
            // The response must be an HTTP Response,HTTP is the communication protocol, and
            // HTML,
            // JSON, plain text, etc. are possible formats for the response body.

        } catch (IOException e) {
            throw new RuntimeException("Failed to start server.", e);
        }
    }
}