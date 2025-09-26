import java.util.*;  // import util package for Scanner and ArrayList

/*
=====================================================
   MOVIE LIBRARY APPLICATION (Beginner Friendly Code)
=====================================================

This program simulates a simple Movie Library system.
It is divided into the following parts:

1. Film class
   - Represents a movie with title, director, and year.

2. FilmLibrary class
   - Holds a collection (list) of films.
   - Provides methods to:
       a) Add a film
       b) Remove a film by title
       c) Search films by title or director
       d) Print all films
       e) Get total count of films

3. MovieLibraryApp (Main class)
   - Handles user input and calls the FilmLibrary methods.
   - Input format:
       First line  -> number of films (n)
       Next n lines -> title director year
       Next line   -> search query (title or director text)
       Next line   -> film title to delete
   - Output:
       a) Total film count
       b) Search results
       c) Removed film info
       d) Remaining films in the library

=====================================================
*/

class Film {
    String title;     // movie title
    String director;  // movie director
    int year;         // movie release year

    // Constructor to set the values of Film
    Film(String title, String director, int year) {
        this.title = title;
        this.director = director;
        this.year = year;
    }

    // toString method is used to print Film object in nice format
    @Override
    public String toString() {
        return title + " (" + director + ", " + year + ")";
    }
}

class FilmLibrary {
    ArrayList<Film> films = new ArrayList<>();  // list to store all films

    // Method to add a film
    void addFilm(Film film) {
        films.add(film);  // add film to the list
    }

    // Method to remove film by title
    void removeFilm(String title) {
        for (int i = 0; i < films.size(); i++) { // loop through all films
            if (films.get(i).title.equalsIgnoreCase(title)) { // check if title matches
                System.out.println("Removed Film: " + films.get(i).toString()); // print removed film
                films.remove(i);  // remove from list
                return;           // exit after removing
            }
        }
        System.out.println("No film found with title: " + title); // if not found
    }

    // Method to search films by title or director
    void searchFilms(String query) {
        System.out.println("Search Results for " + query + ":");
        for (int i = 0; i < films.size(); i++) {  // loop using normal for
            Film f = films.get(i);
            // if title or director contains query text
            if (f.title.toLowerCase().contains(query.toLowerCase()) ||
                f.director.toLowerCase().contains(query.toLowerCase())) {
                System.out.println(f.toString());  // print film
            }
        }
    }

    // Method to print all films
    void printAllFilms() {
        System.out.println("All Films:");
        for (int i = 0; i < films.size(); i++) {   // normal for loop
            System.out.println(films.get(i).toString());  // print each film
        }
    }

    // Method to get total film count
    int getTotalFilmCount() {
        return films.size();  // return how many films are stored
    }
}

// Main class
public class MovieLibraryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // Scanner to take input
        FilmLibrary library = new FilmLibrary();  // create FilmLibrary object

        // First input: number of films
        int n = Integer.parseInt(sc.nextLine()); 

        // Loop to read film details and add to library
        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().split(" "); // split input by space
            String title = parts[0];      // first part = title
            String director = parts[1];   // second part = director
            int year = Integer.parseInt(parts[2]);  // third part = year
            library.addFilm(new Film(title, director, year)); // create and add film
        }

        // Next input: search query (title or director)
        String query = sc.nextLine();

        // Next input: film title to delete
        String deleteTitle = sc.nextLine();

        // Print total film count
        System.out.println("Total Film Count: " + library.getTotalFilmCount());

        // Search films and print results
        library.searchFilms(query);

        // Remove film by title
        library.removeFilm(deleteTitle);

        // Print all films left
        library.printAllFilms();
    }
}
