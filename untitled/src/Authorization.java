import java.util.HashMap;
import java.util.Map;

public class Authorization {
    private Map<String, User> users = new HashMap<>();
    private User loggedInUser;

    public Authorization() {
        // Adding a default user for demonstration
        users.put("admin", new User("admin", "admin"));
    }

    public boolean login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            loggedInUser = user;
            System.out.println("User logged in: " + username);
            return true;
        }
        System.out.println("Invalid credentials!");
        return false;
    }

    public void logout() {
        if (loggedInUser != null) {
            System.out.println("User logged out: " + loggedInUser.getUsername());
            loggedInUser = null;
        } else {
            System.out.println("No user is logged in.");
        }
    }


    public boolean isLoggedIn() {
        return loggedInUser != null;
    }



}
