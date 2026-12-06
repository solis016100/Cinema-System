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
public abstract class User implements CsvFormatable{
    private String userID, username, password, email, role;
    
    public User(String userID, String username, String password, String email, String role) {
        this.userID = userID;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
    }
    
    public String getUserID() {
        return userID;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public String getEmail() {
        return email;
    }
    public String getRole() {
        return role;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    
    public static List<User> loadUsers() {
        List<User> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("user.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5) {
                    String id = data[0].trim();
                    String user = data[1].trim();
                    String pass = data[2].trim();
                    String mail = data[3].trim();
                    String role = data[4].trim().toLowerCase();
                    
                    if (role.equals("manager")) {
                        users.add(new Manager(id, user, pass, mail));
                    } else if (role.equals("customer")) {
                        users.add(new Customer(id, user, pass, mail));
                    } else if (role.equals("clerk")) {
                         users.add(new Clerk(id, user, pass, mail));
                     }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading user.txt: " + e.getMessage());
        }
        return users;
    }

    public static User login(String username, String password) {
        List<User> users = loadUsers();
        for (User u : users) {
            if (u.username.trim().equals(username.trim()) && u.password.trim().equals(password.trim())) {
            return u;
            }
        }
        return null;
    }
    
    public void clear() {
        this.userID = null;
        this.username = null;
        this.password = null;
        this.email = null;
        this.role = null;
    }
    
    public static String generateUserID() {
        List<User> users = loadUsers();
        int maxID = 0;

        for (User u : users) {
            String id = u.getUserID();
            if (id != null && id.startsWith("U")) {
                try {
                    int num = Integer.parseInt(id.substring(1));
                    if (num > maxID) maxID = num;
                } catch (NumberFormatException e) {
                }
            }
        }

        int nextID = maxID + 1;
        return String.format("U%03d", nextID);
    }
    
    public static void resetPassword(String userID, String newPassword) throws IOException {
        List<User> users = loadUsers();
        boolean found = false;

        for (User u : users) {
            if (u.getUserID().equals(userID)) {
                u.setPassword(newPassword);
                found = true;
                break;
            }
        }

        if (!found) throw new IOException("User ID not found.");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("user.txt"))) {
            for (User u : users) {
                bw.write(u.toCSV());
                bw.newLine();
            }
        }
    }
    
    public List<Movie> searchMovies(String keyword) throws IOException {
        List<Movie> result = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader("movie.txt"));
        String line;
        keyword = keyword.toLowerCase();
        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            if (data[0].toLowerCase().contains(keyword)
                    || data[1].toLowerCase().contains(keyword)
                    || data[2].toLowerCase().contains(keyword)
                    || data[3].toLowerCase().contains(keyword)) {
                result.add(new Movie(data[0], data[1], data[2], data[3], data[4]));
            }
        }
        br.close();
        return result;
    }
    
    public String[] searchShowtime(String showtimeID) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader("showtime.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equals(showtimeID)) {
                    // Returns: [0] = MovieID, [1] = Date, [2] = Time
                    return new String[]{data[1], data[2], data[3], data[4], data[5], data[6], data[7]}; 
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading showtime.txt for ID: " + showtimeID);
        }
        return null;
    }
    
    @Override
    public String toCSV() {
        return this.userID + "," + 
               this.username + "," + 
               this.password + "," + 
               this.email + "," + 
               this.role;
    }
}

class Manager extends User {

    public Manager(String userID, String username, String password, String email) {
        super(userID, username, password, email, "manager");
    }
    
    public static void Setting(Manager newManager) throws IOException {
        File file = new File("user.txt");
        BufferedReader br = new BufferedReader(new FileReader(file));
        
        List<String> lines = new ArrayList<>();
        String line;
        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            if (!data[0].equals(newManager.getUserID())) {
                lines.add(line);
            }else{
                lines.add(newManager.toCSV());
            }
        }
        br.close();
        
        BufferedWriter bw1 = new BufferedWriter(new FileWriter(file));
        for (String l : lines) {
            bw1.write(l);
            bw1.newLine();
        }
        bw1.close();
    }

    public void addMovie(Movie movie) throws IOException {
      BufferedWriter bw = new BufferedWriter(new FileWriter("movie.txt", true));
      bw.write(movie.toCSV() + "\n");
      bw.close();
    }

    public void updateMovie(String oldTitle, Movie newMovie) throws IOException{
        File inputFile = new File("movie.txt");
        List<String> lines = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(inputFile));
        String line;
        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            if (data[0].trim().equals(oldTitle.trim())) {
                lines.add(newMovie.toCSV());
            } else {
                lines.add(line);
            }
        }
        br.close();

        // 2. Overwrite original file
        BufferedWriter bw = new BufferedWriter(new FileWriter(inputFile));
        for (String l : lines) {
            bw.write(l);
            bw.newLine();
        }
        bw.close();
    }
    
    public void deleteMovie(String movieID) throws IOException {
        File file = new File("movie.txt");
        BufferedReader br1 = new BufferedReader(new FileReader(file));
        
        List<String> lines = new ArrayList<>();
        String line;
        while ((line = br1.readLine()) != null) {
            String[] data = line.split(",");
            if (!data[3].equals(movieID)) {
                lines.add(line);
            }
        }
        br1.close();
        
        BufferedWriter bw1 = new BufferedWriter(new FileWriter(file));
        for (String l : lines) {
            bw1.write(l);
            bw1.newLine();
        }
        bw1.close();
        
        File showtimeFile = new File("showtime.txt");
        BufferedReader br2 = new BufferedReader(new FileReader(showtimeFile));
        List<String> showtimeLines = new ArrayList<>();

        while ((line = br2.readLine()) != null) {
            String[] data = line.split(",");
            if (data.length >= 2 && !data[1].equals(movieID)) {
                showtimeLines.add(line);
            }
        }
        br2.close();

        BufferedWriter bw2 = new BufferedWriter(new FileWriter(showtimeFile));
        for (String l : showtimeLines) {
            bw2.write(l);
            bw2.newLine();
        }
        bw2.close();
    }

    public void createShowtime(Showtime showtime) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("showtime.txt", true));
        bw.write(showtime.toCSV() + "\n");
        bw.close();
    }
    
    public void updateShowtime(Showtime newShowtime) throws IOException {
        File inputFile = new File("showtime.txt");
        List<String> lines = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(inputFile));
        
        String line;
        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            if (data[0].equals(newShowtime.getShowtimeID())) {
                lines.add(newShowtime.toCSV());
            } else {
                lines.add(line);
            }
        }
        br.close();

        BufferedWriter bw = new BufferedWriter(new FileWriter(inputFile));
        for (String l : lines) {
            bw.write(l);
            bw.newLine();
        }
        bw.close();
    }
    
    public void deleteShowtime(String showtimeID) throws IOException {
        File file = new File("showtime.txt");
        BufferedReader br = new BufferedReader(new FileReader(file));
        
        List<String> lines = new ArrayList<>();
        String line;
        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");
            if (!data[0].equals(showtimeID)) {
                lines.add(line);
            }
        }
        br.close();
        
        BufferedWriter bw = new BufferedWriter(new FileWriter(file));
        for (String l : lines) {
            bw.write(l);
            bw.newLine();
        }
        bw.close();
    }
}

class Customer extends User {
    public Customer(String userID, String username, String password, String email) {
        super(userID, username, password, email, "customer");
    }
    
    public void signUp(User user) throws IOException{
        BufferedWriter bw = new BufferedWriter(new FileWriter("user.txt", true));

        bw.write(user.toCSV());

        bw.newLine();
        bw.close();
    }
}


