/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallll;

import java.io.*;

/**
 *
 * @author Uanse
 */
public class Clerk extends User{

    private String seatno;
    private String lastBookingID;

    // Managers
    private FileHandler fileHandler;
    private SeatManager sManager;
    private MovieManager movieManager;

    // Files
    private File seatFile = new File("seating.txt");
    private File movieFile = new File("movie.txt");
    private File infoFile = new File("information.txt");

    // Constructors
    public Clerk(String userID, String username, String password, String email) {
        super(userID, username, password, email, "clerk"); // call User constructor
        initManagers();
    }
    
    public Clerk() {
        super(User.generateUserID(), "", "", "", "clerk");
        initManagers();
    }
    
    private void initManagers() {
        fileHandler = new FileHandler();
        sManager = new SeatManager();
        movieManager = new MovieManager();
    }

    // Getter and Setter
    public String getSeatno() {
        return seatno;
    }

    public void setSeatno(String seatno) {
        this.seatno = seatno;
    }

    protected int getRow(char row) {
        return row - 'A';
    }

    protected int getCol(int col) {
        return col - 1;
    }

    public String getBookingID() {
        return lastBookingID;
    }

    public boolean AddBooking(String movieTitle, String showID, String[] seats, String[] types) {
        try {
            String movieID = movieManager.getMovieID(movieTitle);
            if (movieID == null) 
                return false;

            String date = "";
            String time = "";
            String hallNo = "";

            String[] showLines = fileHandler.readAllLines(new File("showtime.txt"));
            boolean found = false;
            for (int i = 0; i < showLines.length; i++) {
                String[] parts = showLines[i].split(",");
                if (parts[0].equals(showID)) {
                    date = parts[2].trim();
                    time = parts[3].trim();
                    hallNo = parts[4].trim();
                    found = true;
                    break;
                }
            }

            // Check if seats are available
            if (!found) return false; // showID not found

            // Check if seats are available
            for (String seat : seats) {
                if (sManager.isSeatTaken(seat, showID)) {
                    return false;
                }
            }

            // Save seats
            for (String seat : seats) {
                sManager.saveSeat(seat, showID);
            }

            // Generate booking ID
            String[] infoLines = fileHandler.readAllLines(infoFile);

            int max = 0;

            for (String line : infoLines) {
                if (line == null || line.isEmpty()) continue;

                String[] parts = line.split("\\|");
                String id = parts[0]; 

                if (id.startsWith("B")) {
                    try {
                        int num = Integer.parseInt(id.substring(1)); 
                        if (num > max) {
                            max = num;
                        }
                    } catch (Exception e) {
                    }
                }
            }

String bookingID = "B" + String.format("%03d", max + 1);
lastBookingID = bookingID;
String payment = "Pending";

            // Save booking info
            for (int i = 0; i < seats.length; i++) {
            String seat = seats[i];
            String type = types[i];
            String amount = "";

            BookingManager booking = new BookingManager(
                bookingID,
                movieTitle,
                seat,
                hallNo,
                time,
                date,
                type,
                payment,
                amount
            );

            fileHandler.appendLine(infoFile, booking.toCSV());
        }

            return true;

        } catch (Exception e) {
            System.out.println("Booking error: " + e.getMessage());
            return false;
        }
    }

    public boolean modifySeat(String bookingID, String[] newSeats, String[] oldSeats, String[] oldTypes, String showID) {
        try {
            // Load info lines
            String[] infoLines = fileHandler.readAllLines(infoFile);
            String movieTitle = "";
            String hallNo = "";
            String time = "";
            String date = "";
            String payment = "";
            String amount = "";

            // Collect old booking info
            for (int i = 0; i < infoLines.length; i++) {
                String[] parts = infoLines[i].split("\\|");
                if (parts[0].equals(bookingID)) {
                    movieTitle = parts[1];
                    hallNo = parts[3].trim();
                    time = parts[4].trim();
                    date = parts[5].trim();
                    payment = parts[7].trim();
                    amount = parts[8].trim();
                    break;
                }
            }
            if (movieTitle.isEmpty()) return false;
            
            // Update seating file
            sManager.modifySeats(oldSeats, newSeats, showID);

            // Update information.txt
            String[] newInfoLines = new String[1000];
            int count = 0;
            for (int i = 0; i < infoLines.length; i++) {
                String[] parts = infoLines[i].split("\\|");
                if (!parts[0].equals(bookingID)) {
                    newInfoLines[count] = infoLines[i];
                    count++;
                }
            }

            for (int i = 0; i < newSeats.length; i++) {
                BookingManager booking = new BookingManager(
                bookingID,
                movieTitle,
                newSeats[i],
                hallNo,
                time,
                date,
                oldTypes[i],
                payment,
                amount
            );

            newInfoLines[count] = booking.toCSV();
            count++;
            }

            fileHandler.writeAllLines(infoFile, newInfoLines);

            return true;
        } catch (Exception e) {
            System.out.println("Modify error: " + e.getMessage());
            return false;
        }
    }

    public boolean cancelBooking(String bookingID) {
        try {
            // Load info
            String[] infoLines = fileHandler.readAllLines(infoFile);
            String[] newInfoLines = new String[1000];
            int count = 0;
            String[] seatsToRemove = new String[100];
            int seatCount = 0;

            boolean found = false;
            
            for (int i = 0; i < infoLines.length; i++) {
                String[] parts = infoLines[i].split("\\|");
                if (parts[0].equals(bookingID)) {
                    seatsToRemove[seatCount] = parts[2]; // collect seats
                    seatCount++;
                    found = true;
                } else {
                    newInfoLines[count] = infoLines[i];
                    count++;
                }
            }
                if (!found) {
                return false;
                }
            

            // Update information.txt
            fileHandler.writeAllLines(infoFile, newInfoLines);

            // Update seating.txt
            sManager.removeSeats(seatsToRemove);

            return true;
        } catch (Exception e) {
            System.out.println("Cancel error: " + e.getMessage());
            return false;
        }
    }

    public String[] viewShows() {
        return fileHandler.readAllLines(movieFile);
    }

    public String[] viewShowtimes() {
        return fileHandler.readAllLines(new File("showtime.txt"));
    }

}


