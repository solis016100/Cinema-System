/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package finallll;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.io.*;
import java.util.Properties;
import javax.swing.*;
import javax.swing.event.*;

/**
 *
 * @author yipsh
 */
public class MoviePayment extends javax.swing.JFrame {
    private Customer customer;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MoviePayment.class.getName());
    private double totalPrice;
    private int adultCount, studentCount, seniorCount, totalTickets;
    private Showtime showtime;
    private String selectedSeats;
    /**
     * Creates new form MoviePayment
     */
    
    // Constructor with ticket breakdown
    public MoviePayment(Showtime showtime, int totalTickets, double totalPrice, Customer customer, int adultCount, int studentCount, int seniorCount) {
        this.customer = customer;
        this.showtime = showtime;
        this.totalTickets = totalTickets;
        this.totalPrice = totalPrice;
        this.adultCount = adultCount;
        this.studentCount = studentCount;
        this.seniorCount = seniorCount;
        this.selectedSeats = "";

        initComponents();
        this.setTitle("Payment Summary ");

        // Fill text fields
        DateTf.setText(showtime.getDate());
        TimeTf.setText(String.valueOf(showtime.getTime()));
        HallTf.setText(showtime.getHall());
        PaxTf.setText(String.valueOf(totalTickets));
        PriceTf.setText(String.format("RM %.2f", totalPrice));
        AdultTf.setText(String.valueOf(showtime.getPrice()*adultCount));
        StudentTf.setText(String.valueOf(showtime.getStudentPrice()*studentCount));
        SeniorTf.setText(String.valueOf(showtime.getOkuPrice()*seniorCount));

        // 2. LOCK THE TEXT FIELDS so users can't edit their own prices!
        DateTf.setEditable(false);
        TimeTf.setEditable(false);
        HallTf.setEditable(false);
        PaxTf.setEditable(false);
        PriceTf.setEditable(false);
        AdultTf.setEditable(false);
        StudentTf.setEditable(false);
        SeniorTf.setEditable(false);
    }
    
    // Constructor with ticket breakdown and selected seats
    public MoviePayment(Showtime showtime, int totalTickets, double totalPrice, Customer customer, int adultCount, int studentCount, int seniorCount, String selectedSeats) {
        this.customer = customer;
        this.showtime = showtime;
        this.totalTickets = totalTickets;
        this.totalPrice = totalPrice;
        this.adultCount = adultCount;
        this.studentCount = studentCount;
        this.seniorCount = seniorCount;
        this.selectedSeats = selectedSeats;

        initComponents();
        this.setTitle("Payment Summary ");

        // Fill text fields
        DateTf.setText(showtime.getDate());
        TimeTf.setText(String.valueOf(showtime.getTime()));
        HallTf.setText(showtime.getHall());
        PaxTf.setText(String.valueOf(totalTickets));
        PriceTf.setText(String.format("RM %.2f", totalPrice));
        AdultTf.setText(String.valueOf(showtime.getPrice()*adultCount));
        StudentTf.setText(String.valueOf(showtime.getStudentPrice()*studentCount));
        SeniorTf.setText(String.valueOf(showtime.getOkuPrice()*seniorCount));

        // 2. LOCK THE TEXT FIELDS so users can't edit their own prices!
        DateTf.setEditable(false);
        TimeTf.setEditable(false);
        HallTf.setEditable(false);
        PaxTf.setEditable(false);
        PriceTf.setEditable(false);
        AdultTf.setEditable(false);
        StudentTf.setEditable(false);
        SeniorTf.setEditable(false);
        SeatTf.setText(selectedSeats.replace("|", ", "));
        SeatTf.setEditable(false);
    }

    private void saveBooking() throws IOException {
        // Validate customer exists
        if (customer == null || customer.getUserID() == null || customer.getUserID().isEmpty()) {
            throw new IOException("Customer information is missing. Cannot save booking without valid user ID.");
        }
        
        // Save in format that BookingHistory expects: username,showtimeID,totalSeats,totalPrice,adults,students,seniors,selectedSeats
        String bookingRecord = String.join(",", customer.getUsername(), showtime.getShowtimeID(), 
                                         String.valueOf(totalTickets), String.format("%.2f", totalPrice), 
                                         String.valueOf(adultCount), String.valueOf(studentCount), 
                                         String.valueOf(seniorCount), selectedSeats);
        
        logger.log(java.util.logging.Level.INFO, "Saving booking for user: " + customer.getUsername());

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("booking.txt", true))) {
            bw.write(bookingRecord);
            bw.newLine();
            logger.log(java.util.logging.Level.INFO, "Booking saved successfully");
        } catch (IOException e) {
            logger.log(java.util.logging.Level.SEVERE, "Failed to write booking to file: " + e.getMessage());
            throw new IOException("Failed to save booking to file. Please ensure booking.txt exists.", e);
        }
    }

        
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        DateTf = new javax.swing.JTextField();
        TimeTf = new javax.swing.JTextField();
        HallTf = new javax.swing.JTextField();
        PaxTf = new javax.swing.JTextField();
        PriceTf = new javax.swing.JTextField();
        BackBtn = new javax.swing.JButton();
        ConfirmBtn = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        AdultTf = new javax.swing.JTextField();
        StudentTf = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        SeniorTf = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        SeatTf = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        SeatTf1 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Corbel", 0, 36)); // NOI18N
        jLabel1.setText("Payment Details");

        PaxTf.addActionListener(this::PaxTfActionPerformed);

        PriceTf.addActionListener(this::PriceTfActionPerformed);

        BackBtn.setText("Back");
        BackBtn.addActionListener(this::BackBtnActionPerformed);

        ConfirmBtn.setText("Confirm");
        ConfirmBtn.addActionListener(this::ConfirmBtnActionPerformed);

        jLabel2.setFont(new java.awt.Font("Corbel", 1, 14)); // NOI18N
        jLabel2.setText("Date:");

        jLabel3.setFont(new java.awt.Font("Corbel", 1, 14)); // NOI18N
        jLabel3.setText("Time:");

        jLabel4.setFont(new java.awt.Font("Corbel", 1, 14)); // NOI18N
        jLabel4.setText("Hall:");

        jLabel5.setFont(new java.awt.Font("Corbel", 1, 14)); // NOI18N
        jLabel5.setText("Total seats:");

        jLabel6.setFont(new java.awt.Font("Corbel", 1, 14)); // NOI18N
        jLabel6.setText("Total Price:");

        AdultTf.addActionListener(this::AdultTfActionPerformed);

        jLabel7.setFont(new java.awt.Font("Corbel", 1, 14)); // NOI18N
        jLabel7.setText("Adults:");

        jLabel8.setFont(new java.awt.Font("Corbel", 1, 14)); // NOI18N
        jLabel8.setText("Students:");

        jLabel9.setFont(new java.awt.Font("Corbel", 1, 14)); // NOI18N
        jLabel9.setText("Seniors/OKU:");

        SeniorTf.addActionListener(this::SeniorTfActionPerformed);

        jLabel10.setFont(new java.awt.Font("Corbel", 1, 14)); // NOI18N
        jLabel10.setText("Seat Number:");

        SeatTf.addActionListener(this::SeatTfActionPerformed);

        jLabel11.setFont(new java.awt.Font("Corbel", 1, 14)); // NOI18N
        jLabel11.setText("Seats:");

        SeatTf1.addActionListener(this::SeatTfActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10))
                        .addGap(143, 143, 143)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel9))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(32, 119, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(HallTf, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TimeTf, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(DateTf, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(PaxTf, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(SeatTf, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(106, 106, 106))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(SeniorTf, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BackBtn)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(ConfirmBtn)
                                .addGap(21, 21, 21))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(StudentTf, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(30, 30, 30)
                                        .addComponent(jLabel6))
                                    .addComponent(AdultTf, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(PriceTf, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(DateTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TimeTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(HallTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(PaxTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SeatTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(PriceTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(AdultTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(StudentTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(7, 7, 7)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BackBtn)
                    .addComponent(ConfirmBtn)
                    .addComponent(SeniorTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addGap(23, 23, 23))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void PaxTfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PaxTfActionPerformed
        // No action needed - price is fixed
    }//GEN-LAST:event_PaxTfActionPerformed

    private void ConfirmBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConfirmBtnActionPerformed
        // TODO add your handling code here:
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("booking.txt", true));
            // Format: Username, ShowtimeID, TotalTickets, TotalPrice, AdultCount, StudentCount, SeniorCount, SelectedSeats
            bw.write(customer.getUsername() + ","
                    + showtime.getShowtimeID() + ","
                    + totalTickets + ","
                    + String.format("%.2f", totalPrice) + ","
                    + adultCount + "," 
                    + studentCount + ","
                    + seniorCount + ","
                    + selectedSeats + "\n");
            bw.close();

            JOptionPane.showMessageDialog(this, "Payment Successful! Enjoy your movie, " + customer.getUsername() + "!", "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException e) {
            logger.log(java.util.logging.Level.SEVERE, "Error saving receipt", e);
            JOptionPane.showMessageDialog(this, "System Error: Could not generate receipt.", "Error", JOptionPane.ERROR_MESSAGE);
        }
        
        StringBuilder receipt = new StringBuilder();

        receipt.append("=========== RECEIPT ===========\n");
        receipt.append("Customer   : ").append(customer.getUsername()).append("\n");
        receipt.append("Showtime ID: ").append(showtime.getShowtimeID()).append("\n");
        receipt.append("Date & Time: ").append(showtime.getDate()).append(" | ").append(showtime.getTime()).append("\n");
        receipt.append("Hall       : ").append(showtime.getHall()).append("\n");
        receipt.append("--------------------------------\n");
        
        receipt.append("Seats      : ").append(selectedSeats.replace("|", ", ")).append("\n");
        
        receipt.append("--------------------------------\n");
        receipt.append("Ticket Breakdown:\n");
        if (adultCount > 0)   receipt.append(String.format("- Adult    x%-2d\n", adultCount));
        if (studentCount > 0) receipt.append(String.format("- Student  x%-2d\n", studentCount));
        if (seniorCount > 0)  receipt.append(String.format("- OKU/Snr  x%-2d\n", seniorCount));
        
        receipt.append("--------------------------------\n");
        receipt.append("Total (RM) : ").append(String.format("%.2f", totalPrice)).append("\n");
        receipt.append("================================\n");
        receipt.append("Thank you for your purchase!");

        String userEmail = customer.getEmail();
        sendEmailReceipt(userEmail, receipt.toString());

        JTextArea textArea = new JTextArea(receipt.toString());
        textArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        textArea.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Payment Receipt", JOptionPane.INFORMATION_MESSAGE);
        
        new MainMenu(customer).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ConfirmBtnActionPerformed
    
    private void sendEmailReceipt(String toEmail, String receiptBody) {
        try {
            Message message = CinemaMail.newMessage(toEmail);

            message.setSubject("APU Cinema Receipt - Booking ");
            message.setText(receiptBody); // Dumps the generated receipt text here
            
            Transport.send(message);
            System.out.println("Email sent successfully to " + toEmail);

        } catch (MessagingException e) {
            System.out.println("Email Failed: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "Receipt generated. Email could not be sent.\n" + e.getMessage(), "Email Error", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void BackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackBtnActionPerformed
        // TODO add your handling code here:
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel this booking?", "Cancel Booking", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            new MovieSelection(customer).setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_BackBtnActionPerformed

    private void PriceTfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PriceTfActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PriceTfActionPerformed

    private void SeniorTfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SeniorTfActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SeniorTfActionPerformed

    private void AdultTfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdultTfActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AdultTfActionPerformed

    private void SeatTfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SeatTfActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SeatTfActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField AdultTf;
    private javax.swing.JButton BackBtn;
    private javax.swing.JButton ConfirmBtn;
    private javax.swing.JTextField DateTf;
    private javax.swing.JTextField HallTf;
    private javax.swing.JTextField PaxTf;
    private javax.swing.JTextField PriceTf;
    private javax.swing.JTextField SeatTf;
    private javax.swing.JTextField SeatTf1;
    private javax.swing.JTextField SeniorTf;
    private javax.swing.JTextField StudentTf;
    private javax.swing.JTextField TimeTf;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    // End of variables declaration//GEN-END:variables
}
