    import java.util.HashMap;

    public class BotBrain {
        private HashMap<String, String> responseMap;

        public BotBrain() {
            responseMap = new HashMap<>();
            loadResponses();
        }

        private void loadResponses() {
            responseMap.put("hi", "Hello! How can I help you?");
            responseMap.put("hello", "Hi there! What can I do for you?");
            responseMap.put("how are you", "I'm just a program, but I'm functioning as expected!");
            responseMap.put("bye", "Goodbye! Have a great day.");
        }

        public String getResponse(String input) {
            input = input.toLowerCase().trim();
            for (String key : responseMap.keySet()) {
                if (input.contains(key)) {
                    return responseMap.get(key);
                }
            }
            return "Sorry, I didn't understand that. Can you rephrase?";
        }
    }


