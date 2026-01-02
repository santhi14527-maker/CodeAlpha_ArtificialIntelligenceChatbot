import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AIChatbotApp {

    private Map<String, String> knowledgeBase;

    // Constructor
    public AIChatbotApp() {
        initializeKnowledge();
    }

    // Initialize chatbot knowledge
    private void initializeKnowledge() {
        knowledgeBase = new HashMap<String, String>();

        knowledgeBase.put("hello", "Hi there! What can I do for you?");
        knowledgeBase.put("how are you", "I am just a program, but I am doing great!");
        knowledgeBase.put("what is your name", "I am an AI Chatbot.");
        knowledgeBase.put("what can you do", "I can answer your questions and chat with you.");
        knowledgeBase.put("bye", "Goodbye! Have a nice day!");
    }

    // Get response based on user input
    public String getResponse(String input) {
        input = input.toLowerCase().trim();

        for (String key : knowledgeBase.keySet()) {
            if (input.contains(key)) {
                return knowledgeBase.get(key);
            }
        }
        return "I'm sorry, I don't understand that. Can you ask something else?";
    }

    // Main method
    public static void main(String[] args) {
        AIChatbotApp chatbot = new AIChatbotApp();

        System.out.println("AI Chatbot: Hello! Type 'bye' to exit.");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("You: ");
                String userInput = scanner.nextLine();

                String response = chatbot.getResponse(userInput);
                System.out.println("AI Chatbot: " + response);

                if (userInput.equalsIgnoreCase("bye")) {
                    break;
                }
            }
        }
    }
}