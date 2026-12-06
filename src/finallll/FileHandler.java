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
public class FileHandler {

    // Read all lines from a file into a String array
    public String[] readAllLines(File file) {
        try {
            if (!file.exists()) return new String[0];

            BufferedReader br = new BufferedReader(new FileReader(file));
            String[] lines = new String[1000]; // max 1000 lines
            int count = 0;
            String line;

            while ((line = br.readLine()) != null) {
                lines[count] = line;
                count++;
            }

            br.close();

            // Trim array to actual number of lines
            String[] result = new String[count];
            for (int i = 0; i < count; i++) {
                result[i] = lines[i];
            }
            return result;

        } catch (Exception e) {
            System.out.println("Error reading file: " + file.getName());
            return new String[0];
        }
    }

    // Append a line to a file
    public void appendLine(File file, String line) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(file, true));
            bw.write(line);
            bw.newLine();
            bw.close();
        } catch (Exception e) {
            System.out.println("Error appending file: " + file.getName());
        }
    }

    // Overwrite file with array of lines
    public void writeAllLines(File file, String[] lines) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            for (int i = 0; i < lines.length; i++) {
                if (lines[i] != null) {
                    bw.write(lines[i]);
                    bw.newLine();
                }
            }
            bw.close();
        } catch (Exception e) {
            System.out.println("Error writing file: " + file.getName());
        }
    }
}
