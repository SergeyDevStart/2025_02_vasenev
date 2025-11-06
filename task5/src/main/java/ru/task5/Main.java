package ru.task5;

import ru.task5.application.Application;

public class Main {
    public static void main(String[] args) {
        Application app = new Application("app.properties");
        app.run();
    }
}
