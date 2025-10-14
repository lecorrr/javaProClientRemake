package academy.prog;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your login: ");
        String login = scanner.nextLine();

        Thread th = new Thread(new GetThread());
        th.setDaemon(true);
        th.start();

        while (true) {
            String text = scanner.nextLine();
            if (text.isEmpty()) break;

            String to = null;
            if (text.startsWith("@")) {
                int spaceIndex = text.indexOf(' ');
                if (spaceIndex > 1) {
                    to = text.substring(1, spaceIndex);
                    text = text.substring(spaceIndex + 1);
                }
            }

            Message message = new Message(login, to, text);
            try {
                int response = Utils.sendMessage(message);
                if (response != 200) System.out.println("HTTP error: " + response);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
