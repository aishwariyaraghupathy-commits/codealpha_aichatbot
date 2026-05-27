package artificialintelligencechatbot;
import java.util.HashMap;
import java.util.Scanner;

// Chatbot Class
class ChatBot {

    HashMap<String, String> responses;

    // Constructor
    ChatBot() {

        responses = new HashMap<>();

        // Frequently Asked Questions
        responses.put("hello", "Hello! How can I help you?");
        responses.put("hi", "Hi! Nice to meet you.");
        responses.put("how are you", "I am fine. Thank you!");
        responses.put("what is your name", "I am an AI Chatbot.");
        responses.put("java", "Java is a popular programming language.");
        responses.put("bye", "Goodbye! Have a nice day.");
    }

    // Generate Response
    String getResponse(String userInput) {

        userInput = userInput.toLowerCase();

        // Rule-Based NLP Matching
        for (String question : responses.keySet()) {

            if (userInput.contains(question)) {
                return responses.get(question);
            }
        }

        return "Sorry, I don't understand that.";
    }
}

// Main Classs
public class Artificialintelligencechatbot{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ChatBot bot = new ChatBot();

        System.out.println("===== AI CHATBOT =====");
        System.out.println("Type 'bye' to exit.\n");

        while (true) {

            System.out.print("You: ");
            String userMessage = sc.nextLine();

            String response = bot.getResponse(userMessage);

            System.out.println("Bot: " + response);

            // Exit condition
            if (userMessage.equalsIgnoreCase("bye")) {
                break;
            }
        }

        sc.close();
    }
}
