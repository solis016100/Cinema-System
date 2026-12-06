/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallll;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Payment {
    private int maxSeats;
    private int adult;
    private int kids;
    private int disabled;
    private File i = new File("information.txt");

    public Payment(int maxSeats) {
        this.maxSeats = maxSeats;
        this.adult = 0; 
        this.kids = 0;
        this.disabled = 0;
    }

    public int getAdult() { 
        return adult; }
    public int getKids() { 
        return kids; }
    public int getDisabled() { 
        return disabled; }

    public int getTotal() {
        return adult + kids + disabled;
    }
    
    public double getTotalPrice(String showID){
    Showtime selectedShow = null;

    for (Showtime s : Showtime.loadShowtimes()) {
        if (s.getShowtimeID().equals(showID)) {
            selectedShow = s;
            break;
        }
    }

    if (selectedShow == null) return 0;

    return (adult * selectedShow.getPrice()) +
           (kids * selectedShow.getStudentPrice()) +
           (disabled * selectedShow.getOkuPrice());
}

    public int getMaxSeats() {
        return maxSeats;
    }

    // ADD METHODS
    public boolean addAdult() {
        if (getTotal() < maxSeats) {
            adult++;
            return true;
        }
        return false;
    }

    public boolean addKids() {
        if (getTotal() < maxSeats) {
            kids++;
            return true;
        }
        return false;
    }

    public boolean addDisabled() {
        if (getTotal() < maxSeats) {
            disabled++;
            return true;
        }
        return false;
    }

    public void minusAdult() { if (adult > 0) adult--; }
    public void minusKids() { if (kids > 0) kids--; }
    public void minusDisabled() { if (disabled > 0) disabled--; }

    public boolean setAdult(int value) { adult = Math.max(0, value); return fixOverflow(); }
    public boolean setKids(int value) { kids = Math.max(0, value); return fixOverflow(); }
    public boolean setDisabled(int value) { disabled = Math.max(0, value); return fixOverflow(); }

    private boolean fixOverflow() {
        if (getTotal() > maxSeats) {
            int extra = getTotal() - maxSeats;
            if (adult >= extra) adult -= extra;
            else if (kids >= extra) kids -= extra;
            else if (disabled >= extra) disabled -= extra;
            return false;
        }
        return true;
    }


    public void updatePayment(String bookingID, String paymentMethod) {
    try {
        File file = i;
        List<String> lines = Files.readAllLines(file.toPath());

        for(int k = 0; k < lines.size(); k++){
            String line = lines.get(k);
            String[] parts = line.split("\\|");
            if(parts.length < 8) continue;
            if(parts[0].trim().equals(bookingID)) {
                parts[7] = paymentMethod; 
                lines.set(k, String.join("|", parts));
            }
        }

        Files.write(file.toPath(), lines);

    } catch(Exception e){
        System.out.println("Error updating payment: " + e.getMessage());
    }
    }

    public void addPrice(String showID) {
    try {
        File inputFile = i; 
        List<String> lines = new ArrayList<>();

        Showtime selectedShow = null;
        for (Showtime s : Showtime.loadShowtimes()) {
            if (s.getShowtimeID().equals(showID)) {
                selectedShow = s;
                break;
            }
        }

        if (selectedShow == null) {
            System.out.println("Showtime not found!");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line;
            
            while ((line = br.readLine()) != null) {
                
                String[] parts = line.split("\\|");
                
                if (parts.length >= 9) {
                    lines.add(line);
                    continue;
                }
                
                String ticketType = parts[6].trim(); 
                double price = 0;
                
                if (ticketType.equalsIgnoreCase("Kids")) {
                    price = selectedShow.getStudentPrice();
                } else if (ticketType.equalsIgnoreCase("Disabled")) {
                    price = selectedShow.getOkuPrice();
                } else {
                    price = selectedShow.getPrice();
                }
                
                String newLine = line + "|" + String.format("%.2f",price);
                lines.add(newLine);
            }
        }catch (Exception e){
            System.out.println("Error reading file" + e.getMessage());
        }

        BufferedWriter bw = new BufferedWriter(new FileWriter(inputFile));
        for (String l : lines) {
            bw.write(l);
            bw.newLine();
        }
        bw.close();

    } catch (Exception e) {
        System.out.println("Error appending price: " + e.getMessage());
    }
}
}

