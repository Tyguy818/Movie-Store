# Movie Store - Application Documentation

## Overview
The **Movie Store** is a Java-based console application that manages a movie database with dual user roles: customers and managers. The program demonstrates advanced data structures and sorting/searching algorithms while providing a practical interface for browsing, searching, adding, and removing movies.

## Purpose
This project serves as an educational tool to showcase:
- **Data Structure Implementation**: Using Arrays, Stacks, and Skip Lists to store and manage movie data
- **Sorting Algorithms**: Implementation of Quick Sort, Merge Sort, Insertion Sort, and Bubble Sort
- **Search Algorithms**: Linear search and Trie-based search functionality
- **Performance Analysis**: Real-time benchmarking of different data structure and algorithm combinations
- **User Authentication**: Role-based access control for managers and customers

## Features

### Core Functionality

#### 1. **View All Movies**
- Displays the complete movie database
- Movies are sorted and processed through three different data structures:
  - **Array**: Using traditional list-based storage
  - **Stack**: Using Last-In-First-Out (LIFO) data structure
  - **Skip List**: A probabilistic sorted list data structure
- Each data structure uses multiple sorting algorithms with execution time benchmarking

#### 2. **Search for Movies**
- Search movies by:
  - **Title** (Option 1)
  - **Actor/Actress Name** (Option 2)
  - **Release Year** (Option 3)
  - **Genre** (Option 4)
- Uses both linear search and Trie-based search for comparison
- Displays search results with performance metrics

#### 3. **Add Movie** (Manager Only)
- Allows managers to add new movies to the database
- Required fields:
  - Movie Title
  - Actor/Actress First Name
  - Actor/Actress Last Name
  - Release Year
  - Genre
- Data is persisted to `ListOfMovies.txt`

#### 4. **Remove Movie** (Manager Only)
- Allows managers to delete movies from the database
- Search and confirm before removal
- Updates the movie list file automatically

#### 5. **User Authentication**
- **Customer Mode**: View and search only
- **Manager Mode**: Full access including add/remove functionality
- Default manager password: `1`
- Role switching available during runtime

---

## User Roles

### Customer
Limited functionality focusing on data exploration:
- View all movies
- Search for movies
- Switch to manager mode (with password)
- Exit store

### Manager
Full administrative capabilities:
- All customer features
- Add new movies
- Remove existing movies
- Switch to customer mode
- Exit store

---

## Data Structures & Algorithms

### Data Structures Used
1. **Array (List<String[]>)**
   - Traditional dynamic array implementation
   - Base structure for comparison

2. **Stack (Stack<String[]>)**
   - LIFO collection for alternative storage
   - Useful for reversal and backtracking scenarios

3. **Skip List (ConcurrentSkipListSet<String[]>)**
   - Probabilistic balanced search tree alternative
   - Automatically maintains sorted order
   - Thread-safe implementation

### Sorting Algorithms
- **Quick Sort**: O(n log n) average case - divide-and-conquer approach
- **Merge Sort**: O(n log n) guaranteed - stable sorting algorithm
- **Insertion Sort**: O(n²) average case - efficient for small datasets
- **Bubble Sort**: O(n²) average case - simple comparison-based sort

### Search Algorithms
- **Linear Search**: O(n) - sequential search through dataset
- **Trie Search**: Prefix-based search using Trie data structure for substring matching

---

## Performance Metrics

The application measures and displays execution times for:
- Each sorting algorithm (in seconds)
- Each search algorithm (in seconds)
- Skip List conversion time (data structure initialization)

This allows for real-world comparison of algorithm efficiency on the movie dataset.

---

## File Structure

```
MovieStore/
├── src/
│   ├── Main.java              # Entry point with authentication
│   ├── MovieStore.java        # Core business logic and menu system
│   └── DataStructureFiles.java # Alternative data structure implementations
├── bin/                        # Compiled class files
├── ListOfMovies.txt           # Movie database (CSV format)
├── README.md                  # This file
└── Documentation/
    └── MovieStorePseudoCode.txt # Algorithm pseudocode documentation
```

---

## Movie Data Format

Movies are stored in `ListOfMovies.txt` in CSV format:
```
Title,First Name,Last Name,Release Year,Genre
```

### Example Entry:
```
Crimson Horizon,Jack,Ellis,2015,Action
```

### Available Genres:
- Action
- Thriller
- Adventure
- Drama
- Sci-Fi
- Horror
- Fantasy
- Romance
- Mystery
- Historical

---

