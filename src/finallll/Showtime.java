/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallll;

import java.io.*;
import java.util.*;

/**
 *
 * @author User
 */
public class Showtime implements CsvFormatable{
    private String showID, movieID, date, hall;
    int time;
    private double price, studentDisc, okuDisc;

    public Showtime(String showID, String movieID, String date, int time, String hall, double price, double studentDisc, double okuDisc) {
        this.showID = showID;
        this.movieID = movieID;
        this.hall = hall;
        this.time = time;
        this.date = date;
        this.price = price;
        this.studentDisc = studentDisc;
        this.okuDisc = okuDisc;
    }

    public String getShowtimeID() {
        return showID;
    }
    public String getMovieID() {
        return movieID;
    }
    public String getHall() {
        return hall;
    }
    public int getTime() {
        return time;
    }
    public String getDate() {
        return date;
    }
    public double getPrice() {
        return price;
    }
    public double getStudentDisc() {
        return studentDisc;
    }
    public double getOkuDisc() {
        return okuDisc;
    }
    public double getStudentPrice() {
        return price * (1.0 - (studentDisc/100.0));
    }
    public double getOkuPrice() {
        return Math.max(8.0, price - okuDisc);
    }
    
    
    public static List<Showtime> loadShowtimes() {
        List<Showtime> showtimes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("showtime.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 8) {
                    Showtime showtime = new Showtime(data[0], data[1], data[2],
                                                     Integer.parseInt(data[3]), data[4],
                                                     Double.parseDouble(data[5]),
                                                     Double.parseDouble(data[6]),
                                                     Double.parseDouble(data[7]));
                    showtimes.add(showtime);
                }
            }
        } catch (IOException e) {

        }
        return showtimes;
    }
    
    public static String generateShowtimeID() {
        List<Showtime> showtimes = loadShowtimes();
        int maxID = 0;

        for (Showtime s : showtimes) {
            String id = s.getShowtimeID();
            if (id != null && id.startsWith("ST")) {
                try {
                    int num = Integer.parseInt(id.substring(2));
                    if (num > maxID) maxID = num;
                } catch (NumberFormatException e) {
                }
            }
        }

        int nextID = maxID + 1;
        return String.format("ST%03d", nextID);
    }
    
    @Override
    public String toCSV() {
        return this.getShowtimeID() + "," + 
               this.getMovieID() + "," + 
               this.getDate() + "," + 
               this.getTime() + "," + 
               this.getHall() + "," + 
               this.getPrice() + "," + 
               this.getStudentDisc() + "," + 
               this.getOkuDisc();
    }
}
