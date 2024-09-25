public class MovieStore {
	public static void startStore(String user) {
        // Welcome message 
        System.out.println("\nWelcome to the Movie Store!" + 
        ("Manager".equals(user) ? 
        " Manager mode enabled." : ""));
        while(true){
            // Display manager options
            if ("Manager".equals(user)) {
                System.out.println("\n1. View all movies");
                System.out.println("2. Search for a movie");
                System.out.println("3. Add a movie");
                System.out.println("4. Remove a movie");
                System.out.println("5. Log in as a customer");
                System.out.println("6. Exit store");
            } else {
                System.out.println("\n1. View all movies");
                System.out.println("2. Search for a movie");
                System.out.println("3. Log in as a manager");
                System.out.println("4. Exit store");
            }
            // Get user input
            System.out.println("Enter a number to select an option: ");
            // Validate input is an integer 1-# of options
            String input = System.console().readLine();
            switch (input) {
                case "1":
                    System.out.println("View all movies");
                    //TODO: Implement view all movies
                    break;
                case "2":
                    System.out.println("Search for a movie");
                    //TODO: Implement search for a movie
                    break;
                case "3":
                    if ("Manager".equals(user)) {
                        System.out.println("Add a movie");
                        //TODO: Implement add a movie
                    } else {
                        System.out.println("Log in as a manager");
                        //TODO: Implement manager login
                    }
                    break;
                case "4":
                    if ("Manager".equals(user)) {
                        System.out.println("Remove a movie");
                        //TODO: Implement remove a movie
                    } else {
                        closeStore();
                    }
                    break;
                case "5":
                    if ("Manager".equals(user)) {
                        System.out.println("Log in as a customer");
                        //TODO: Implement customer login
                    }else{
                        invalidInput(user);
                    }
                    break;
                case "6":
                    if ("Manager".equals(user)) {
                        closeStore();
                    }else{
                        invalidInput(user);
                    }
                default:
                    invalidInput(user);
            }
        }
	}
    private static void invalidInput(String user){
        System.out.println("Manager".equals(user) ? 
        "Invalid input. Please enter a number 1-6." : "Invalid input. Please enter a number 1-4.");
    }
    private static void closeStore(){
        System.out.println("\nThank you for using the Movie Store!");
        System.exit(0);
    }
}

