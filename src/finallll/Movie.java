/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallll;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class Movie implements CsvFormatable{

    private String title, director, genre, movieID, imageUrl;

    public Movie(String title, String director, String genre, String movieID, String imageUrl) {
        this.title = title;
        this.director = director;
        this.genre = genre;
        this.movieID = movieID;
        this.imageUrl = imageUrl;
    }

    public String getTitle() {
        return title;
    }
    public String getDirector() {
        return director;
    }
    public String getGenre() {
        return genre;
    }
    public String getMovieID() {
        return movieID;
    }
    public String getImageUrl() {
        return imageUrl;
    }
    public String getStatus() {
        try{
            BufferedReader br = new BufferedReader(new FileReader("showtime.txt")); 
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                LocalDate today = LocalDate.now();
                String dateFromTextFile = data[2];
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate checkDate = LocalDate.parse(dateFromTextFile, formatter);
                if (data[1].equals(movieID) && !checkDate.isBefore(today)) {
                    return "Showing";
                }
            }
            br.close();
        }catch(IOException e) {
                
        }
        return "Upcoming";
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    public void setDirector(String director) {
        this.director = director;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    public static List<Movie> loadMovies() {
        List<Movie> movies = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("movie.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5) {
                    Movie movie = new Movie(data[0], data[1], data[2], data[3], data[4]);
                    movies.add(movie);
                }
            }
        } catch (IOException e) {

        }
        return movies;
    }
    public static String generateMovieID() {
        List<Movie> movies = loadMovies();
        int maxID = 0;

        for (Movie m : movies) {
            String id = m.getMovieID();
            if (id != null && id.startsWith("M")) {
                try {
                    int num = Integer.parseInt(id.substring(1));
                    if (num > maxID) maxID = num;
                } catch (NumberFormatException e) {
                    
                }
            }
        }

        int nextID = maxID + 1;
        return String.format("M%03d", nextID);
    }
    
    @Override
    public String toCSV() {
        return this.getTitle() + "," + 
               this.getDirector() + "," + 
               this.getGenre() + "," + 
               this.getMovieID() + "," + 
               this.getImageUrl();
    }
}
