import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentSkipListSet;

public class DataStructureFiles {

    // Convert List<String[]> to Stack<String[]>
    public static Stack<String[]> convertToStack(List<String[]> movies) {
        Stack<String[]> stack = new Stack<>();
        for (String[] movie : movies) {
            stack.push(movie);
        }
        return stack;
    }

    // Convert List<String[]> to Skip List with sorting option
    public static ConcurrentSkipListSet<String[]> convertToSkipList(List<String[]> movies, String sortOption) {
        ConcurrentSkipListSet<String[]> skipList = new ConcurrentSkipListSet<>((a, b) -> {
            int comparison;
            switch (sortOption) {
                case "1": // Title
                    comparison = a[0].compareToIgnoreCase(b[0]);
                    if (comparison == 0) {
                        comparison = a[3].compareTo(b[3]); // Secondary sort by Year
                    }
                    break;
                case "2": // Actor/Actress
                    comparison = (a[1] + " " + a[2]).compareToIgnoreCase(b[1] + " " + b[2]);
                    if (comparison == 0) {
                        comparison = a[0].compareToIgnoreCase(b[0]); // Secondary sort by Title
                    }
                    break;
                case "3": // Year
                    comparison = a[3].compareTo(b[3]);
                    if (comparison == 0) {
                        comparison = a[0].compareToIgnoreCase(b[0]); // Secondary sort by Title
                    }
                    break;
                case "4": // Genre
                    comparison = a[4].compareToIgnoreCase(b[4]);
                    if (comparison == 0) {
                        comparison = a[0].compareToIgnoreCase(b[0]); // Secondary sort by Title
                    }
                    break;
                default: // Default to Title
                    comparison = a[0].compareToIgnoreCase(b[0]);
                    if (comparison == 0) {
                        comparison = a[3].compareTo(b[3]); // Secondary sort by Year
                    }
                    break;
            }
            return comparison;
        });
        skipList.addAll(movies);
        return skipList;
    }

    // Helper method to get the sort key
    private static String getSortKey(String[] movie, String sortOption) {
        return switch (sortOption) {
            case "1" -> movie[0].toLowerCase(); // Title
            case "2" -> (movie[1] + " " + movie[2]).toLowerCase(); // Actor/Actress
            case "3" -> movie[3]; // Year
            case "4" -> movie[4].toLowerCase(); // Genre
            default -> movie[0].toLowerCase(); // Default to Title
        };
    }

    // Stack Linear Search
    public static List<String[]> stackLinearSearch(Stack<String[]> stack, String searchTerm, String sortOption) {
        List<String[]> matchingMovies = new ArrayList<>();
        String lowerCaseSearchTerm = searchTerm.toLowerCase();
        for (String[] movie : stack) {
            String key = getSortKey(movie, sortOption);
            if (key.toLowerCase().contains(lowerCaseSearchTerm)) {
                matchingMovies.add(movie);
            }
        }
        return matchingMovies;
    }
    // Stack Quick Sort
    public static void stackQuickSort(Stack<String[]> stack, int low, int high, String sortOption) {
        if (low < high) {
            int pi = stackPartition(stack, low, high, sortOption);
            stackQuickSort(stack, low, pi - 1, sortOption);
            stackQuickSort(stack, pi + 1, high, sortOption);
        }
    }

    private static int stackPartition(Stack<String[]> stack, int low, int high, String sortOption) {
        String pivot = getSortKey(stack.get(high), sortOption);
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (getSortKey(stack.get(j), sortOption).compareTo(pivot) <= 0) {
                i++;
                Collections.swap(stack, i, j);
            }
        }
        Collections.swap(stack, i + 1, high);
        return i + 1;
    }

    // Stack Merge Sort
    public static void stackMergeSort(Stack<String[]> stack, int left, int right, String sortOption) {
        if (left < right) {
            int mid = (left + right) / 2;
            stackMergeSort(stack, left, mid, sortOption);
            stackMergeSort(stack, mid + 1, right, sortOption);
            stackMerge(stack, left, mid, right, sortOption);
        }
    }

    private static void stackMerge(Stack<String[]> stack, int left, int mid, int right, String sortOption) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Stack<String[]> leftArray = new Stack<>();
        Stack<String[]> rightArray = new Stack<>();

        for (int i = 0; i < n1; i++)
            leftArray.push(stack.get(left + i));
        for (int j = 0; j < n2; j++)
            rightArray.push(stack.get(mid + 1 + j));

        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (getSortKey(leftArray.get(i), sortOption).compareTo(getSortKey(rightArray.get(j), sortOption)) <= 0) {
                stack.set(k, leftArray.get(i));
                i++;
            } else {
                stack.set(k, rightArray.get(j));
                j++;
            }
            k++;
        }

        while (i < n1) {
            stack.set(k, leftArray.get(i));
            i++;
            k++;
        }

        while (j < n2) {
            stack.set(k, rightArray.get(j));
            j++;
            k++;
        }
    }

    // Stack Insertion Sort
    public static void stackInsertionSort(Stack<String[]> stack, String sortOption) {
        for (int i = 1; i < stack.size(); i++) {
            String[] key = stack.get(i);
            int j = i - 1;
            while (j >= 0 && getSortKey(stack.get(j), sortOption).compareTo(getSortKey(key, sortOption)) > 0) {
                stack.set(j + 1, stack.get(j));
                j = j - 1;
            }
            stack.set(j + 1, key);
        }
    }

    // Stack Bubble Sort
    public static void stackBubbleSort(Stack<String[]> stack, String sortOption) {
        int n = stack.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (getSortKey(stack.get(j), sortOption).compareTo(getSortKey(stack.get(j + 1), sortOption)) > 0) {
                    Collections.swap(stack, j, j + 1);
                }
            }
        }
    }

    // Stack TrieNode
    public static class StackTrieNode {
        Map<Character, StackTrieNode> children = new HashMap<>();
        Set<String[]> movies = new HashSet<>();
    }

    // Stack Trie
    public static class StackTrie {
        private final StackTrieNode root = new StackTrieNode();

        public void insert(String[] movie, String sortKey) {
            for (int start = 0; start < sortKey.length(); start++) {
                StackTrieNode currentNode = root;
                for (int end = start; end < sortKey.length(); end++) {
                    char currentChar = sortKey.charAt(end);
                    currentNode = currentNode.children.computeIfAbsent(currentChar, k -> new StackTrieNode());
                    currentNode.movies.add(movie);
                }
            }
        }

        public List<String[]> search(String searchTerm) {
            StackTrieNode currentNode = root;
            for (char searchChar : searchTerm.toCharArray()) {
                currentNode = currentNode.children.get(searchChar);
                if (currentNode == null) {
                    return new ArrayList<>();
                }
            }
            return new ArrayList<>(currentNode.movies);
        }
    }

    public static StackTrie stackBuildTrie(Stack<String[]> stack, String sortOption) {
        StackTrie trie = new StackTrie();
        for (String[] movie : stack) {
            String sortKey = getSortKey(movie, sortOption);
            trie.insert(movie, sortKey);
        }
        return trie;
    }

    public static List<String[]> stackTrieSearch(Stack<String[]> stack, String searchTerm, String sortOption) {
        StackTrie trie = stackBuildTrie(stack, sortOption);
        return trie.search(searchTerm.toLowerCase());
    }

    public static List<String[]> skiplistLinearSearch(ConcurrentSkipListSet<String[]> skipList, String searchTerm, String sortOption) {
        List<String[]> matchingMovies = new ArrayList<>();
        String lowerCaseSearchTerm = searchTerm.toLowerCase();
        for (String[] movie : skipList) {
            String key = getSortKey(movie, sortOption);
            if (key.toLowerCase().contains(lowerCaseSearchTerm)) {
                matchingMovies.add(movie);
            }
        }
        return matchingMovies;
    }

    // Skip List sorts do not need to be implemented since the Skip List is automatically sorted
    // when we convert the List to a Skip List

    // Skip List TrieNode
    public static class SkipListTrieNode {
        Map<Character, SkipListTrieNode> children = new HashMap<>();
        Set<String[]> movies = new HashSet<>();
    }

    // Skip List Trie
    public static class SkipListTrie {
        private final SkipListTrieNode root = new SkipListTrieNode();

        public void insert(String[] movie, String sortKey) {
            for (int start = 0; start < sortKey.length(); start++) {
                SkipListTrieNode currentNode = root;
                for (int end = start; end < sortKey.length(); end++) {
                    char currentChar = sortKey.charAt(end);
                    currentNode = currentNode.children.computeIfAbsent(currentChar, k -> new SkipListTrieNode());
                    currentNode.movies.add(movie);
                }
            }
        }

        public List<String[]> search(String searchTerm) {
            SkipListTrieNode currentNode = root;
            for (char searchChar : searchTerm.toCharArray()) {
                currentNode = currentNode.children.get(searchChar);
                if (currentNode == null) {
                    return new ArrayList<>();
                }
            }
            return new ArrayList<>(currentNode.movies);
        }
    }

    public static SkipListTrie skiplistBuildTrie(ConcurrentSkipListSet<String[]> skipList, String sortOption) {
        SkipListTrie trie = new SkipListTrie();
        for (String[] movie : skipList) {
            String sortKey = getSortKey(movie, sortOption);
            trie.insert(movie, sortKey);
        }
        return trie;
    }

    public static List<String[]> skiplistTrieSearch(ConcurrentSkipListSet<String[]> skipList, String searchTerm, String sortOption) {
        SkipListTrie trie = skiplistBuildTrie(skipList, sortOption);
        return trie.search(searchTerm.toLowerCase());
    }

    public static void stackResults(Stack<String[]> movieStack, String sortOption, String searchCriteria, String context) {
        Stack<String[]> moviesCopy;
        List<String[]> foundMovies;

        // Quick Sort
        moviesCopy = (Stack<String[]>) movieStack.clone();
        long startTime = System.nanoTime();
        stackQuickSort(moviesCopy, 0, moviesCopy.size() - 1, sortOption);
        long endTime = System.nanoTime();
        double quickSortDuration = (endTime - startTime) / 1e9;

        // Merge Sort
        moviesCopy = (Stack<String[]>) movieStack.clone();
        startTime = System.nanoTime();
        stackMergeSort(moviesCopy, 0, moviesCopy.size() - 1, sortOption);
        endTime = System.nanoTime();
        double mergeSortDuration = (endTime - startTime) / 1e9;

        // Insertion Sort
        moviesCopy = (Stack<String[]>) movieStack.clone();
        startTime = System.nanoTime();
        stackInsertionSort(moviesCopy, sortOption);
        endTime = System.nanoTime();
        double insertionSortDuration = (endTime - startTime) / 1e9;

        // Bubble Sort
        moviesCopy = (Stack<String[]>) movieStack.clone();
        startTime = System.nanoTime();
        stackBubbleSort(moviesCopy, sortOption);
        endTime = System.nanoTime();
        double bubbleSortDuration = (endTime - startTime) / 1e9;

        // Search for a movie using linear search
        startTime = System.nanoTime();
        foundMovies = stackLinearSearch(moviesCopy, searchCriteria, sortOption);
        endTime = System.nanoTime();
        double linearSearchDuration = (endTime - startTime) / 1e9;

        // Search for a movie using trie search
        startTime = System.nanoTime();
        foundMovies = stackTrieSearch(moviesCopy, searchCriteria, sortOption);
        endTime = System.nanoTime();
        double trieSearchDuration = (endTime - startTime) / 1e9;

        // Display sorted movies
        if ("viewAll".equals(context)) {
            System.out.println("\nSTACK: All movies sorted:");
            for (String[] movie : moviesCopy) {
                String formattedMovie = String.format("%s, %s %s, %s, %s",
                    movie[0], movie[1], movie[2], movie[3], movie[4]);
                System.out.println(formattedMovie);
            }
        } else if ("search".equals(context)) {
            if (foundMovies.isEmpty()) {
                System.out.println("STACK: No movies found matching the search criteria.");
            } else {
                System.out.println("\nSTACK: Movies matching search criteria sorted:");
                for (String[] movie : foundMovies) {
                    String formattedMovie = String.format("%s, %s %s, %s, %s",
                        movie[0], movie[1], movie[2], movie[3], movie[4]);
                    System.out.println(formattedMovie);
                }
            }
        }

        // Print sorting times
        System.out.println("\nSTACK: Sorting Times:");
        System.out.printf("Quick Sort runtime:     %.9f seconds%n", quickSortDuration);
        System.out.printf("Merge Sort runtime:     %.9f seconds%n", mergeSortDuration);
        System.out.printf("Insertion Sort runtime: %.9f seconds%n", insertionSortDuration);
        System.out.printf("Bubble Sort runtime:    %.9f seconds%n", bubbleSortDuration);

        // Print search times
        if ("search".equals(context)) {
            System.out.println("\nSTACK: Search Times:");
            System.out.printf("Linear search runtime: %.9f seconds%n", linearSearchDuration);
            System.out.printf("Trie search runtime:   %.9f seconds%n", trieSearchDuration);
        }
    }
    
    public static void skiplistResults(ConcurrentSkipListSet<String[]> movieSkipList, String sortOption, String searchCriteria, String context) {
        List<String[]> foundMovies;

        // Quick Sort (Skip List is already sorted, so we skip this step)

        // Merge Sort (Skip List is already sorted, so we skip this step)

        // Insertion Sort (Skip List is already sorted, so we skip this step)

        // Bubble Sort (Skip List is already sorted, so we skip this step)

        // Search for a movie using linear search
        long startTime = System.nanoTime();
        foundMovies = skiplistLinearSearch(movieSkipList, searchCriteria, sortOption);
        long endTime = System.nanoTime();
        double linearSearchDuration = (endTime - startTime) / 1e9;

        // Search for a movie using trie search
        startTime = System.nanoTime();
        foundMovies = skiplistTrieSearch(movieSkipList, searchCriteria, sortOption);
        endTime = System.nanoTime();
        double trieSearchDuration = (endTime - startTime) / 1e9;

        // Display sorted movies
        if ("viewAll".equals(context)) {
            System.out.println("\nSKIPLIST: All movies sorted:");
            for (String[] movie : movieSkipList) {
                String formattedMovie = String.format("%s, %s %s, %s, %s",
                    movie[0], movie[1], movie[2], movie[3], movie[4]);
                System.out.println(formattedMovie);
            }
        } else if ("search".equals(context)) {
            if (foundMovies.isEmpty()) {
                System.out.println("SKIPLIST: No movies found matching the search criteria.");
            } else {
                System.out.println("\nSKIPLIST: Movies matching search criteria sorted:");
                for (String[] movie : foundMovies) {
                    String formattedMovie = String.format("%s, %s %s, %s, %s",
                        movie[0], movie[1], movie[2], movie[3], movie[4]);
                    System.out.println(formattedMovie);
                }
            }
        }
        
        // Print search times
        if ("search".equals(context)) {
            System.out.println("\nSKIPLIST: Search Times:");
            System.out.printf("Linear search runtime: %.9f seconds%n", linearSearchDuration);
            System.out.printf("Trie search runtime:   %.9f seconds%n", trieSearchDuration);
        }
    }
}