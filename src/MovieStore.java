import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentSkipListSet;

public class MovieStore {
	public static void startStore(String user) {
        Scanner scanner = new Scanner(System.in);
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
            System.out.println("\nEnter a number to select an option: ");
            // Validate input is an integer 1-# of options
            String input = System.console().readLine();
            switch (input) {
                case "1":
                    sortThenSearch(scanner, "viewAll");
                    break;
                case "2":
                    sortThenSearch(scanner, "search");
                    break;
                case "3":
                    if ("Manager".equals(user)) {
                        // Add a movie
                        addMovie(scanner);
                        break;
                    } else {
                        System.out.println("Log in as a manager");
                        alternateLogin(user);
                    }
                    break;
                case "4":
                    if ("Manager".equals(user)) {
                        // Remove a movie
                        removeMovie(scanner);
                        break;
                    } else {
                        closeStore();
                    }
                    break;
                case "5":
                    if ("Manager".equals(user)) {
                        System.out.println("Log in as a customer");
                        alternateLogin(user);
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

    private static void quickSort(List<String[]> movies, int low, int high, String sortOption) {
        if (low < high) {
            int pi = partition(movies, low, high, sortOption);
            quickSort(movies, low, pi - 1, sortOption);
            quickSort(movies, pi + 1, high, sortOption);
        }
    }
    
    private static int partition(List<String[]> movies, int low, int high, String sortOption) {
        String pivot = getSortKey(movies.get(high), sortOption);
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (getSortKey(movies.get(j), sortOption).compareTo(pivot) <= 0) {
                i++;
                Collections.swap(movies, i, j);
            }
        }
        Collections.swap(movies, i + 1, high);
        return i + 1;
    }
    
    private static void mergeSort(List<String[]> movies, int left, int right, String sortOption) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(movies, left, mid, sortOption);
            mergeSort(movies, mid + 1, right, sortOption);
            merge(movies, left, mid, right, sortOption);
        }
    }
    
    private static void merge(List<String[]> movies, int left, int mid, int right, String sortOption) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
    
        List<String[]> leftArray = new ArrayList<>(n1);
        List<String[]> rightArray = new ArrayList<>(n2);
    
        for (int i = 0; i < n1; i++)
            leftArray.add(movies.get(left + i));
        for (int j = 0; j < n2; j++)
            rightArray.add(movies.get(mid + 1 + j));
    
        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (getSortKey(leftArray.get(i), sortOption).compareTo(getSortKey(rightArray.get(j), sortOption)) <= 0) {
                movies.set(k, leftArray.get(i));
                i++;
            } else {
                movies.set(k, rightArray.get(j));
                j++;
            }
            k++;
        }
    
        while (i < n1) {
            movies.set(k, leftArray.get(i));
            i++;
            k++;
        }
    
        while (j < n2) {
            movies.set(k, rightArray.get(j));
            j++;
            k++;
        }
    }

    private static void insertionSort(List<String[]> movies, String sortOption) {
        for (int i = 1; i < movies.size(); i++) {
            String[] key = movies.get(i);
            int j = i - 1;
            while (j >= 0 && getSortKey(movies.get(j), sortOption).compareTo(getSortKey(key, sortOption)) > 0) {
                movies.set(j + 1, movies.get(j));
                j = j - 1;
            }
            movies.set(j + 1, key);
        }
    }
    
    private static void bubbleSort(List<String[]> movies, String sortOption) {
        int n = movies.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (getSortKey(movies.get(j), sortOption).compareTo(getSortKey(movies.get(j + 1), sortOption)) > 0) {
                    Collections.swap(movies, j, j + 1);
                }
            }
        }
    }

    private static String getSortKey(String[] movie, String sortOption) {
        return switch (sortOption) {
            case "1" -> movie[0].toLowerCase(); // Title
            case "2" -> (movie[1] + " " + movie[2]).toLowerCase(); // Actor/Actress
            case "3" -> movie[3]; // Year
            case "4" -> movie[4].toLowerCase(); // Genre
            default -> movie[0].toLowerCase(); // Default to Title
        }; 
    }

    private static List<String[]> linearSearch(List<String[]> movies, String searchTerm, String sortOption) {
        List<String[]> matchingMovies = new ArrayList<>();
        String lowerCaseSearchTerm = searchTerm.toLowerCase();
        for (String[] movie : movies) {
            String key = getSortKey(movie, sortOption);
            if (key.toLowerCase().contains(lowerCaseSearchTerm)) {
                matchingMovies.add(movie);
            }
        }
        return matchingMovies;
    }
        
    private static class TrieNode {
        // Map to store child nodes, where each key is a character and value is a TrieNode
        Map<Character, TrieNode> children = new HashMap<>();
        // Set to store movies associated with the node
        Set<String[]> movies = new HashSet<>();
    }

    // Trie class with insert and search methods
    private static class Trie {
        // Root node of the Trie
        private final TrieNode root = new TrieNode();

        // Insert a movie into the Trie for every possible substring of the sort key
        public void insert(String[] movie, String sortKey) {
            // Iterate over each character in the sort key
            for (int start = 0; start < sortKey.length(); start++) {
                TrieNode currentNode = root;
                // For each starting character, add all subsequent substrings to the Trie
                for (int end = start; end < sortKey.length(); end++) {
                    char currentChar = sortKey.charAt(end);
                    // Get the child node for the current character, or create it if it doesn't exist
                    currentNode = currentNode.children.computeIfAbsent(currentChar, k -> new TrieNode());
                    // Add the movie to the current node's movie set
                    currentNode.movies.add(movie);
                }
            }
        }

        // Search for movies in the Trie that match the search term as a substring
        public List<String[]> search(String searchTerm) {
            TrieNode currentNode = root;
            // Traverse the Trie based on the search term characters
            for (char searchChar : searchTerm.toCharArray()) {
                currentNode = currentNode.children.get(searchChar);
                // If the character is not found, return an empty list
                if (currentNode == null) {
                    return new ArrayList<>();
                }
            }
            // Return the list of movies associated with the last node of the search term
            return new ArrayList<>(currentNode.movies);
        }
    }

    // Method to build the Trie from the list of movies
    private static Trie buildTrie(List<String[]> movies, String sortOption) {
        Trie trie = new Trie();
        for (String[] movie : movies) {
            String sortKey = getSortKey(movie, sortOption);
            trie.insert(movie, sortKey);
        }
        return trie;
    }

    // Method to search the Trie for movies matching the search term
    private static List<String[]> trieSearch(List<String[]> movies, String searchTerm, String sortOption) {
        Trie trie = buildTrie(movies, sortOption);
        return trie.search(searchTerm.toLowerCase());
    }

    private static void addMovie(Scanner scanner) {
        System.out.println("Enter movie title: ");
        String title = scanner.nextLine();
    
        String firstName;
        while (true) {
            System.out.println("Enter leading actor/actress first name: ");
            firstName = scanner.nextLine();
            if (firstName.matches("[a-zA-Z]+")) {
                break;
            } else {
                System.out.println("Invalid input. First name can only contain alphabetical characters.");
            }
        }
    
        String lastName;
        while (true) {
            System.out.println("Enter leading actor/actress last name: ");
            lastName = scanner.nextLine();
            if (lastName.matches("[a-zA-Z]+")) {
                break;
            } else {
                System.out.println("Invalid input. Last name can only contain alphabetical characters.");
            }
        }
    
        String releaseYear;
        while (true) {
            System.out.println("Enter movie release year: ");
            releaseYear = scanner.nextLine();
            if (releaseYear.matches("\\d+")) {
                break;
            } else {
                System.out.println("Invalid input. Year can only contain numbers.");
            }
        }
    
        String genre;
        while (true) {
            System.out.println("Enter movie genre: ");
            genre = scanner.nextLine();
            if (genre.matches("[a-zA-Z]+")) {
                break;
            } else {
                System.out.println("Invalid input. Genre can only contain alphabetical characters.");
            }
        }
    
        String movieDetails = title + "," + firstName + "," + lastName + "," + releaseYear + "," + genre;
    
        File file = new File("ListOfMovies.txt");
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
    
            try (FileWriter writer = new FileWriter(file, true)) {
                writer.write(movieDetails + System.lineSeparator());
            }
    
            System.out.println("Movie added successfully!");
        } catch (IOException e) {
            System.out.println("An error occurred while adding the movie.");
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void removeMovie(Scanner scanner) {
        while (true) {
            System.out.println("Enter the movie title to remove: ");
            String titleToRemove = scanner.nextLine();
    
            File file = new File("ListOfMovies.txt");
            List<String> lines = new ArrayList<>();
            List<String[]> matchingMovies = new ArrayList<>();
    
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String currentLine;
                while ((currentLine = reader.readLine()) != null) {
                    String[] movieDetails = currentLine.split(",");
                    if (movieDetails[0].equalsIgnoreCase(titleToRemove)) {
                        matchingMovies.add(movieDetails);
                    } else {
                        lines.add(currentLine);
                    }
                }
    
                if (matchingMovies.isEmpty()) {
                    System.out.println("Movie not found. Do you want to try again? (yes/no)");
                    String response = scanner.nextLine();
                    if (!response.equalsIgnoreCase("yes")) {
                        return;
                    }
                } else if (matchingMovies.size() == 1) {
                    // Only one matching movie, remove it
                    matchingMovies.remove(0); // Remove the single matching movie
                    try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                        for (String line : lines) {
                            writer.write(line + System.lineSeparator());
                        }
                    }
                    System.out.println("Movie removed successfully!");
                    break;
                } else {
                    // Multiple matching movies, prompt for additional details
                    String firstName;
                    while (true) {
                        System.out.println("Enter leading actor/actress first name: ");
                        firstName = scanner.nextLine();
                        if (firstName.matches("[a-zA-Z]+")) {
                            break;
                        } else {
                            System.out.println("Invalid input. First name can only contain alphabetical characters.");
                        }
                    }
    
                    String lastName;
                    while (true) {
                        System.out.println("Enter leading actor/actress last name: ");
                        lastName = scanner.nextLine();
                        if (lastName.matches("[a-zA-Z]+")) {
                            break;
                        } else {
                            System.out.println("Invalid input. Last name can only contain alphabetical characters.");
                        }
                    }
    
                    String releaseYear;
                    while (true) {
                        System.out.println("Enter movie release year: ");
                        releaseYear = scanner.nextLine();
                        if (releaseYear.matches("\\d+")) {
                            break;
                        } else {
                            System.out.println("Invalid input. Year can only contain numbers.");
                        }
                    }
    
                    boolean movieFound = false;
                    for (Iterator<String[]> iterator = matchingMovies.iterator(); iterator.hasNext();) {
                        String[] movie = iterator.next();
                        if (movie[1].equalsIgnoreCase(firstName) && movie[2].equalsIgnoreCase(lastName) && movie[3].equals(releaseYear)) {
                            iterator.remove();
                            movieFound = true;
                            break;
                        }
                    }
    
                    if (movieFound) {
                        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                            for (String line : lines) {
                                writer.write(line + System.lineSeparator());
                            }
                            for (String[] movie : matchingMovies) {
                                writer.write(String.join(",", movie) + System.lineSeparator());
                            }
                        }
                        System.out.println("Movie removed successfully!");
                        break;
                    } else {
                        while(true){
                            System.out.println("No matching movie found with the provided details. Do you want to try again? (yes/no)");
                            String response = scanner.nextLine();
                            if (!response.equalsIgnoreCase("yes")) {
                                return;
                            } else{
                                // TODO: Validate inputs
                            }
                        }
                    }
                }
            } catch (IOException e) {
                System.out.println("An error occurred while removing the movie.");
                System.err.println("Error: " + e.getMessage());
                return;
            }
        }
    }

    private static void sortThenSearch(Scanner scanner, String context) {
        // If context is "search", prompt user to enter search criteria
        String searchCriteria = "";
        String sortOption = "1";
        List<String[]> movies = new ArrayList<>();

        // Create a File object for the movie list file
        File file = new File("ListOfMovies.txt");

        // Try-with-resources to ensure the BufferedReader is closed after use
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String currentLine;
            
            // Read each line from the file
            while ((currentLine = reader.readLine()) != null) {
                // Split the line by commas and add the resulting array to the movies list
                movies.add(currentLine.split(","));
            }

            // Check if the movies list is empty
            if (movies.isEmpty()) {
                System.out.println("No movies found.");
            }

        } catch (IOException e) {
            // Handle any IO exceptions that occur during file reading
            System.out.println("An error occurred while reading the file.");
            System.err.println("Error: " + e.getMessage());
        }

        if ("search".equals(context)) {
            System.out.println("Enter search criteria(can be a title, leading actor/actress, year, or genre): ");
            searchCriteria = scanner.nextLine().toLowerCase();
        }

        if ("viewAll".equals(context)){
            while (true) {
                System.out.println("Sort by: Title[1], Actor/Actress[2], Year[3], Genre[4]");
                sortOption = scanner.nextLine();
                if (sortOption.matches("[1-4]")) {
                    break;
                } else {
                    System.out.println("Invalid option. Please enter a number between 1 and 4.");
                }
            }
        }else if ("search".equals(context)){
            while (true) {
                System.out.println("What would you like to search: Title[1], Actor/Actress[2], Year[3], Genre[4]");
                sortOption = scanner.nextLine();
                if (sortOption.matches("[1-4]")) {
                    break;
                } else {
                    System.out.println("Invalid option. Please enter a number between 1 and 4.");
                }
            }
            
        }
        // Create Stack and Skip List versions of the movie list
        Stack<String[]> movieStack = DataStructureFiles.convertToStack(movies);

        // Since Skip List is automatically sorted, we grab time taken from this section
        long startTime = System.nanoTime();
        ConcurrentSkipListSet<String[]> movieSkipList = DataStructureFiles.convertToSkipList(movies, sortOption);
        long endTime = System.nanoTime();
        double skipListConversionDuration = (endTime - startTime) / 1e9;


        arrayResults(movies, sortOption, searchCriteria, context);
        System.out.println("\n===============================================");
        DataStructureFiles.stackResults(movieStack, sortOption, searchCriteria, context);
        System.out.println("\n===============================================");
        System.out.println("\nSKIPLIST: Automatically sorted upon conversion to Skip List:");
        System.out.printf("Skip List conversion runtime: %.9f seconds%n", skipListConversionDuration);
        DataStructureFiles.skiplistResults(movieSkipList, sortOption, searchCriteria, context);


    }

    private static void arrayResults(List<String[]> movies, String sortOption, String searchCriteria, String context) {
        List<String[]> moviesCopy;
        List<String[]> foundMovies;

        // Quick Sort
        moviesCopy = new ArrayList<>(movies);
        long startTime = System.nanoTime();
        quickSort(moviesCopy, 0, moviesCopy.size() - 1, sortOption);
        long endTime = System.nanoTime();
        double quickSortDuration = (endTime - startTime) / 1e9;

        // Merge Sort
        moviesCopy = new ArrayList<>(movies);
        startTime = System.nanoTime();
        mergeSort(moviesCopy, 0, moviesCopy.size() - 1, sortOption);
        endTime = System.nanoTime();
        double mergeSortDuration = (endTime - startTime) / 1e9;

        // Insertion Sort
        moviesCopy = new ArrayList<>(movies);
        startTime = System.nanoTime();
        insertionSort(moviesCopy, sortOption);
        endTime = System.nanoTime();
        double insertionSortDuration = (endTime - startTime) / 1e9;

        // Bubble Sort
        moviesCopy = new ArrayList<>(movies);
        startTime = System.nanoTime();
        bubbleSort(moviesCopy, sortOption);
        endTime = System.nanoTime();
        double bubbleSortDuration = (endTime - startTime) / 1e9;

        // Search for a movie using linear search
        startTime = System.nanoTime();
        foundMovies = linearSearch(moviesCopy, searchCriteria, sortOption);
        endTime = System.nanoTime();
        double linearSearchDuration = (endTime - startTime) / 1e9;

        // Search for a movie using trie search
        startTime = System.nanoTime();
        foundMovies = trieSearch(moviesCopy, searchCriteria, sortOption);
        endTime = System.nanoTime();
        double trieSearchDuration = (endTime - startTime) / 1e9;

        // Display sorted movies
        if ("viewAll".equals(context)) {
            System.out.println("\nARRAY: All movies sorted:");
            for (String[] movie : moviesCopy) {
                String formattedMovie = String.format("%s, %s %s, %s, %s",
                    movie[0], movie[1], movie[2], movie[3], movie[4]);
                System.out.println(formattedMovie);
            }
        } else if ("search".equals(context)) {
            if (foundMovies.isEmpty()) {
                System.out.println("ARRAY: No movies found matching the search criteria.");
            } else {
                System.out.println("\nARRAY: Movies matching search criteria sorted:");
                for (String[] movie : foundMovies) {
                    String formattedMovie = String.format("%s, %s %s, %s, %s",
                        movie[0], movie[1], movie[2], movie[3], movie[4]);
                    System.out.println(formattedMovie);
                }
            }
        }

        // Print sorting times
        System.out.println("\nARRAY: Sorting Times:");
        System.out.printf("Quick Sort runtime:     %.9f seconds%n", quickSortDuration);
        System.out.printf("Merge Sort runtime:     %.9f seconds%n", mergeSortDuration);
        System.out.printf("Insertion Sort runtime: %.9f seconds%n", insertionSortDuration);
        System.out.printf("Bubble Sort runtime:    %.9f seconds%n", bubbleSortDuration);

        // Print search times
        if ("search".equals(context)) {
            System.out.println("\nARRAY: Search Times:");
            System.out.printf("Linear search runtime: %.9f seconds%n", linearSearchDuration);
            System.out.printf("Trie search runtime:   %.9f seconds%n", trieSearchDuration);
        }
    }
 
    private static void alternateLogin(String user){
        if ("Manager".equals(user)) {
            user = "Customer";
            startStore(user);
        } else {
            try {
                Main.main(new String[]{});
            } catch (Exception e) {
                System.err.println("An error occurred: " + e.getMessage());
            }
            // relaunch main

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

