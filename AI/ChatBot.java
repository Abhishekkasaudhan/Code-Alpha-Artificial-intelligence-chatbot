import java.util.Scanner;

public class ChatBot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BotBrain bot = new BotBrain();
        System.out.println("AI Bot: Hello! I am your chatbot. Type 'bye' to exit.");

        while (true) {
            System.out.print("You: ");
            String userInput = scanner.nextLine();

            if (userInput.equalsIgnoreCase("bye")) {
                System.out.println("AI Bot: " + bot.getResponse(userInput));
                break;
            }

            String response = bot.getResponse(userInput);
            System.out.println("AI Bot: " + response);
        }

        scanner.close();
    }
}


