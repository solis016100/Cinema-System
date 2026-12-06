/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallll;

import java.io.File;
import java.util.Scanner;

/**
 *
 * @author Uanse
 */
public class MovieManager {

    public String getMovieID(String title) {

        try {
            Scanner sc = new Scanner(new File("movie.txt"));

            while (sc.hasNextLine()) {

                String[] parts = sc.nextLine().split(",");

                if (parts[0].trim().equalsIgnoreCase(title.trim())) {
                    sc.close();
                    return parts[3].trim();
                }
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("Error reading movie file");
        }

        return null;
    }

    public String getShowtimeID(String movieID, String date, String time) {

        try {
            Scanner sc = new Scanner(new File("showtime.txt"));

            while (sc.hasNextLine()) {

                String[] parts = sc.nextLine().split(",");

                if (parts[1].trim().equals(movieID) &&
                    parts[2].trim().equals(date) &&
                    parts[3].trim().equals(time)) {

                    sc.close();
                    return parts[0];
                }
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("Error reading showtime file");
        }

        return null;
    }
}
