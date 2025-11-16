package ru.task6.client;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String name = scanner.nextLine();

        ChatClient client = new ChatClient();

        client.connect("localhost", 8080, name);

        System.out.println("Введите сообщение для всех клиентов (/exit для выхода):");

        while (scanner.hasNext()) {
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("/exit")) {
                client.disconnect();
                break;
            }
            client.sendMessageToChat(input);
        }
    }
}
