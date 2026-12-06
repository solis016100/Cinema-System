/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallll;

import java.io.*;

/**
 * Handles all seat-related operations
 */
public class SeatManager {

    private FileHandler fileHandler;
    private File seatFile = new File("seating.txt");

    public SeatManager() {
        fileHandler = new FileHandler();
    }

    // Check if a seat is taken for a specific show
    public boolean isSeatTaken(String seat, String showID) {
        String[] lines = fileHandler.readAllLines(seatFile);
        for (int i = 0; i < lines.length; i++) {
            if (lines[i] == null) continue;
            String[] parts = lines[i].split("\\|");
            if (parts.length < 2) continue;
            if (parts[0].equals(seat) && parts[1].equals(showID)) return true;
        }
        return false;
    }

    // Save a seat for a show
    public void saveSeat(String seat, String showID) {
        fileHandler.appendLine(seatFile, seat + "|" + showID);
    }

    // Remove multiple seats (used when canceling)
    public void removeSeats(String[] seatsToRemove) {
        String[] lines = fileHandler.readAllLines(seatFile);
        String[] newLines = new String[1000];
        int count = 0;

        for (int i = 0; i < lines.length; i++) {
            if (lines[i] == null) continue;
            boolean keep = true;
            String[] parts = lines[i].split("\\|");
            if (parts.length < 2) continue;
            for (int j = 0; j < seatsToRemove.length; j++) {
                if (seatsToRemove[j] == null) continue;
                if (parts[0].equals(seatsToRemove[j])) {
                    keep = false;
                    break;
                }
            }
            if (keep) {
                newLines[count] = lines[i];
                count++;
            }
        }

        fileHandler.writeAllLines(seatFile, newLines);
    }

    // Modify seats: remove oldSeats, add newSeats for a specific show
    public void modifySeats(String[] oldSeats, String[] newSeats, String showID) {
    removeSeats(oldSeats);
        if (newSeats != null) {
        for (String seat : newSeats) {
            if (seat != null && !seat.trim().isEmpty()) {
                saveSeat(seat.trim(), showID);

         }
        }
        }
    }
    
  
    

    public boolean loadSeats(String seat, String showID) {

    try {
        File file = seatFile;
        if (!file.exists()) return false;

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        while ((line = br.readLine()) != null) {

            String[] parts = line.split("\\|");

            if (parts.length < 2) continue;

            String fileSeat = parts[0];
            String fileShow = parts[1];

            if (fileSeat.equals(seat) && fileShow.equals(showID)) {
                br.close();
                return true;
            }
        }

        br.close();

    } catch (Exception e) {
        System.out.println("Error checking seat.");
    }

    return false;
}

}
