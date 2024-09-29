public class Main {
    private static final String ADMIN_PASSWORD = "1";
    public static String user;
    public static String response;
    public static void main(String[] args) throws Exception {
        user = "Customer";
        // Prompt user to enter an optional password
        System.out.println("Would you like to enter a password? (yes or no)");
        while (true) { 
            response = System.console().readLine();
            if (response.toLowerCase().equals("yes") || response.toLowerCase().equals("no")) {
                break;
            } else {
                System.out.println("Invalid input. Please enter yes or no.");
            }
        }
        // Manager Authentication
        while (response.toLowerCase().equals("yes")) {
            System.out.println("Enter password: ");
            String password = System.console().readLine();

            if (password.equals(ADMIN_PASSWORD)) {
                user = "Manager";
                break;
            } else {
                System.out.println("Incorrect password. Would you like to try again? (yes or no)");
                while (true) {
                    response = System.console().readLine();
                    if (response.toLowerCase().equals("yes") || response.toLowerCase().equals("no")) {
                        break;
                    } else {
                        System.out.println("Invalid input. Please enter yes or no.");
                    }
                }
            }
        }
        // Start the Movie Store
        MovieStore.startStore(user);
    }
}

