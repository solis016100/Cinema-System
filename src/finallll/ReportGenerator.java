/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finallll;

import java.io.*;
import java.util.*;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.text.DecimalFormat;
import org.jfree.chart.*;
import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
/**
 *
 * @author User
 */
public class ReportGenerator {
    private Manager manager;
    public ReportGenerator(Manager manager){
        this.manager = manager;
    }
    public boolean generateAndSendReport(String managerEmail) {
        String pdfFileName = "Cinema_Revenue_Report.pdf";
        
        try {
            // 1. Generate the PDF locally
            createPDF(pdfFileName);
            
            // 2. Email it to the manager
            sendEmailWithAttachment(managerEmail, pdfFileName);
            new File(pdfFileName).delete();
            return true;
        } catch (Exception e) {
            System.out.println("Report Generation Failed: " + e.getMessage());
            return false;
        }
    }
    
    private void createPDF(String fileName) throws Exception {
        // Tracker 1: For the Table (Grouped by Date|Time|Movie)
        HashMap<String, Integer> showtimeSeats = new HashMap<>();
        
        // Tracker 2: For the Chart (Grouped ONLY by Movie Title)
        HashMap<String, Double> movieRevenue = new HashMap<>();

        // 1A. Parse information.txt
        try (BufferedReader br = new BufferedReader(new FileReader("information.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 9) {
                    String title = parts[1].trim();
                    String date = parts[5].trim();
                    
                    String p3 = parts[3].trim();
                    String p4 = parts[4].trim();
                    String time = p3.matches("\\d+") ? p3 : p4; 
                    
                    String showtimeKey = date + "|" + time + "|" + title;

                    try {
                        double price = Double.parseDouble(parts[8].trim());
                        
                        // Add to Table Tracker (Showtime)
                        showtimeSeats.put(showtimeKey, showtimeSeats.getOrDefault(showtimeKey, 0) + 1);
                        
                        // Add to Chart Tracker (Movie)
                        movieRevenue.put(title, movieRevenue.getOrDefault(title, 0.0) + price);
                    } catch (NumberFormatException ignored) {}
                }
            }
        } catch (Exception e) {
            System.out.println("Could not read information.txt");
        }

        // 1B. Parse booking.txt using the Showtime Search Logic
        try (BufferedReader br = new BufferedReader(new FileReader("booking.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    String showID = parts[1].trim(); 
                    
                    try {
                        int seats = Integer.parseInt(parts[2].trim());
                        double price = Double.parseDouble(parts[3].trim());
                        
                        String[] showDetails = manager.searchShowtime(showID);
                        String showtimeKey;
                        String chartTitle;
                        
                        if (showDetails != null) {
                            String movieID = showDetails[0];
                            String date = showDetails[1];
                            String time = showDetails[2];
                            String realTitle = manager.searchMovies(movieID).get(0).getTitle();
                            
                            showtimeKey = date + "|" + time + "|" + realTitle;
                            chartTitle = realTitle; 
                        } else {
                            showtimeKey = "Unknown|" + showID + "|Deleted Show";
                            chartTitle = "Deleted Show (" + showID + ")";
                        }
                        
                        // Add to Table Tracker (Showtime)
                        showtimeSeats.put(showtimeKey, showtimeSeats.getOrDefault(showtimeKey, 0) + seats);
                        
                        // Add to Chart Tracker (Movie)
                        movieRevenue.put(chartTitle, movieRevenue.getOrDefault(chartTitle, 0.0) + price);
                        
                    } catch (NumberFormatException ignored) {}
                }
            }
        } catch (Exception e) {
            System.out.println("Could not read booking.txt");
        }

        // 2. Generate the Chart Image (Now grouped perfectly by Movie!)
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (Map.Entry<String, Double> entry : movieRevenue.entrySet()) {
            dataset.setValue(entry.getValue(), "Revenue", entry.getKey());
        }

        JFreeChart barChart = ChartFactory.createBarChart(
            "Overall Gross Revenue by Movie", 
            "Movie Title",            
            "Revenue (RM)",           
            dataset,                  
            PlotOrientation.VERTICAL, 
            false, true, false
        );

        BarRenderer renderer = (BarRenderer) barChart.getCategoryPlot().getRenderer();
        renderer.setDefaultItemLabelGenerator(new StandardCategoryItemLabelGenerator(
            "RM {2}", new DecimalFormat("0.00") 
        ));
        renderer.setDefaultItemLabelsVisible(true);

        String tempChartImage = "temp_chart.png";
        ChartUtils.saveChartAsPNG(new File(tempChartImage), barChart, 650, 350);

        // 3. Initialize PDF Document
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(fileName));
        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.DARK_GRAY);
        Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);

        document.add(new Paragraph("CINEMA MANAGER DASHBOARD", titleFont));
        document.add(new Paragraph("Generated on: " + java.time.LocalDate.now().toString()));
        document.add(new Paragraph(" ")); 

        // ==========================================
        // PART 1: SHOWTIME BOOKINGS TABLE
        // ==========================================
        document.add(new Paragraph("Part 1: Operational Bookings by Showtime", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14)));
        document.add(new Paragraph(" "));

        PdfPTable table1 = new PdfPTable(4);
        table1.setWidthPercentage(100);
        
        String[] headers1 = {"Date", "Time", "Movie Title", "Seats Booked"};
        for (String header : headers1) {
            PdfPCell cell = new PdfPCell(new Phrase(header, headerFont));
            cell.setBackgroundColor(new BaseColor(52, 73, 94)); 
            cell.setPadding(8);
            table1.addCell(cell);
        }

        for (Map.Entry<String, Integer> entry : showtimeSeats.entrySet()) {
            String[] keyParts = entry.getKey().split("\\|");
            table1.addCell(new PdfPCell(new Phrase(keyParts[0]))); // Date
            table1.addCell(new PdfPCell(new Phrase(keyParts[1]))); // Time
            table1.addCell(new PdfPCell(new Phrase(keyParts[2]))); // Movie
            
            PdfPCell seatCell = new PdfPCell(new Phrase(String.valueOf(entry.getValue())));
            seatCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table1.addCell(seatCell);
        }
        document.add(table1);
        
        document.add(new Paragraph(" "));
        document.add(new Paragraph(" "));

        // ==========================================
        // PART 2: MOVIE EARNINGS CHART
        // ==========================================
        document.add(new Paragraph("Part 2: Overall Financial Earnings per Movie", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14)));
        document.add(new Paragraph(" "));

        Image chartPdfImage = Image.getInstance(tempChartImage);
        chartPdfImage.setAlignment(Image.ALIGN_CENTER);
        chartPdfImage.scaleToFit(500, 350); 
        document.add(chartPdfImage);

        document.close();
        new File(tempChartImage).delete();
    }
    
    private void sendEmailWithAttachment(String toEmail, String attachmentPath) throws Exception {
        Message message = CinemaMail.newMessage(toEmail);
        message.setSubject("Automated System Report - Cinema Revenue");

        // Create a Multipart message to hold both the text and the PDF file
        Multipart multipart = new MimeMultipart();

        // Part 1: The text body
        MimeBodyPart textPart = new MimeBodyPart();
        textPart.setText("Hello Manager,\n\nPlease find the latest revenue and booking report attached to this email.");
        multipart.addBodyPart(textPart);

        // Part 2: The PDF Attachment
        MimeBodyPart attachmentPart = new MimeBodyPart();
        attachmentPart.attachFile(new File(attachmentPath));
        multipart.addBodyPart(attachmentPart);

        // Put it all together and send
        message.setContent(multipart);
        Transport.send(message);
    }
}
