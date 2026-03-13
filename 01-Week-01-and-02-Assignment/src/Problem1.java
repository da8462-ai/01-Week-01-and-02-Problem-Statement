import java.util.*;
public class Problem1 {

    // username -> userId
    private HashMap<String, Integer> users = new HashMap<>();

    // username -> attempt count
    private HashMap<String, Integer> attemptFrequency = new HashMap<>();

    private int userIdCounter = 1;

    // Register user
    public boolean registerUser(String username) {
        if (users.containsKey(username)) {
            return false;
        }
        users.put(username, userIdCounter++);
        return true;
    }

    // Check availability
    public boolean checkAvailability(String username) {

        attemptFrequency.put(username,
                attemptFrequency.getOrDefault(username, 0) + 1);

        return !users.containsKey(username);
    }

    // Suggest alternatives
    public List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            String suggestion = username + i;
            if (!users.containsKey(suggestion)) {
                suggestions.add(suggestion);
            }
        }

        if (username.contains("_")) {
            String modified = username.replace("_", ".");
            if (!users.containsKey(modified)) {
                suggestions.add(modified);
            }
        }

        return suggestions;
    }

    // Get most attempted username
    public String getMostAttempted() {

        String mostAttempted = null;
        int max = 0;

        for (Map.Entry<String, Integer> entry : attemptFrequency.entrySet()) {

            if (entry.getValue() > max) {
                max = entry.getValue();
                mostAttempted = entry.getKey();
            }
        }

        return mostAttempted + " (" + max + " attempts)";
    }

    public static void main(String[] args) {

        Problem1 checker = new Problem1();

        checker.registerUser("john_doe");
        checker.registerUser("admin");

        System.out.println("john_doe available? " + checker.checkAvailability("john_doe"));
        System.out.println("jane_smith available? " + checker.checkAvailability("jane_smith"));

        System.out.println("Suggestions: " + checker.suggestAlternatives("john_doe"));

        for (int i = 0; i < 5; i++) {
            checker.checkAvailability("admin");
        }

        System.out.println("Most attempted: " + checker.getMostAttempted());
    }
}