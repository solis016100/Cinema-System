/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package finallll;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author yipsh
 */
public class BookingHistory extends javax.swing.JFrame {
    private Customer customer;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BookingHistory.class.getName());
    private final DefaultTableModel model = new DefaultTableModel(
        new String[] {"Movie", "Date", "Time", "Hall", "Seat Number", "Seats", "Adults", "Students", "Seniors", "Total Price"}, 0
    );
    private java.util.List<String> bookingLines = new java.util.ArrayList<>();

    /**
     * Creates new form BookingHistory
     */
    public BookingHistory(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        
        this.customer = customer;
        initComponents();
        this.setTitle("Booking History - " + customer.getUsername());
        loadBookings();
    }

    private void loadBookings() {
        model.setRowCount(0);
        bookingLines.clear();

        if (customer == null || customer.getUserID() == null) {
            JOptionPane.showMessageDialog(this,
                "Error: Customer information is missing.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        java.util.List<Showtime> allShowtimes = Showtime.loadShowtimes();
        java.util.List<Movie> allMovies = Movie.loadMovies();
        
        try (BufferedReader br = new BufferedReader(new FileReader("booking.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                // Handle both old and new booking formats
                if (data.length >= 7 && data[0].equals(customer.getUsername())) { // Minimum required fields
                    String showtimeID = data[1];
                    String totalTickets = data[2];
                    String totalPrice = data[3];
                    String adults = data[4];
                    String students = data[5];
                    String seniors = data[6];
                    String seatNumber = (data.length > 7) ? data[7] : "N/A"; // Seat numbers if available
                    
                    Showtime matchedShowtime = null;
                    for (Showtime s : allShowtimes) {
                        if (s.getShowtimeID().equals(showtimeID)) {
                            matchedShowtime = s;
                            break;
                        }
                    }
                    if (matchedShowtime != null) {
                        String movieTitle = "Unknown Movie";
                        for (Movie m : allMovies) {
                            if (m.getMovieID().equals(matchedShowtime.getMovieID())) {
                                movieTitle = m.getTitle();
                                break;
                            }
                        }
                        model.addRow(new Object[] {
                            movieTitle,                     // Movie
                            matchedShowtime.getDate(),      // Date
                            matchedShowtime.getTime(),      // Time
                            matchedShowtime.getHall(),      // Hall
                            seatNumber,                     // Seat Number
                            totalTickets,                   // Seats
                            adults,                         // Adults
                            students,                       // Students
                            seniors,                        // Seniors
                            totalPrice                      // Total Price
                        });
                        // Store the original booking line for deletion
                        bookingLines.add(line);
                    }
                }
            }
        } catch (IOException e) {
            logger.log(java.util.logging.Level.INFO, "No booking history found yet.", e);
            JOptionPane.showMessageDialog(this,
                "No bookings found.",
                "Booking History",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void saveBookingsToFile() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("booking.txt"))) {
            for (int row = 0; row < model.getRowCount(); row++) {
                // Booking format: movie,date,time,hall,seats,totalPrice,userID,adultCount,studentCount,seniorCount
                String movie = String.valueOf(model.getValueAt(row, 0));
                String date = String.valueOf(model.getValueAt(row, 1));
                String time = String.valueOf(model.getValueAt(row, 2));
                String hall = String.valueOf(model.getValueAt(row, 3));
                String seats = String.valueOf(model.getValueAt(row, 4));
                String adultCount = String.valueOf(model.getValueAt(row, 5));
                String studentCount = String.valueOf(model.getValueAt(row, 6));
                String seniorCount = String.valueOf(model.getValueAt(row, 7));
                String totalPrice = String.valueOf(model.getValueAt(row, 8));
                
                String bookingRecord = String.join(",", movie, date, time, hall, seats, totalPrice, 
                                                customer.getUserID(), adultCount, studentCount, seniorCount);
                bw.write(bookingRecord);
                bw.newLine();
            }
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

        jScrollPane1 = new javax.swing.JScrollPane();
        BookingInfoTable = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        BackBtn = new javax.swing.JButton();
        CancelBookingBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        BookingInfoTable.setModel(model);
        jScrollPane1.setViewportView(BookingInfoTable);

        jLabel2.setFont(new java.awt.Font("Corbel", 0, 36)); // NOI18N
        jLabel2.setText("Booking Information");

        BackBtn.setText("Back");
        BackBtn.addActionListener(this::BackBtnActionPerformed);

        CancelBookingBtn.setText("Cancel Booking");
        CancelBookingBtn.addActionListener(this::CancelBookingBtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(BackBtn)
                .addGap(18, 18, 18)
                .addComponent(CancelBookingBtn)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(35, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(218, 218, 218))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 692, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BackBtn)
                    .addComponent(CancelBookingBtn))
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void BackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackBtnActionPerformed
        // TODO add your handling code here:
        MainMenu mu = new MainMenu(customer);
        mu.setVisible(true);
        
        this.dispose();
    }//GEN-LAST:event_BackBtnActionPerformed

    private void CancelBookingBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelBookingBtnActionPerformed
        int selectedRow = BookingInfoTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a booking to cancel.",
                    "No Booking Selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to cancel this booking?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            try {
                // Get the booking line to cancel
                if (selectedRow >= bookingLines.size()) {
                    JOptionPane.showMessageDialog(this,
                        "Error: Invalid booking selection.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                String bookingLineToCancel = bookingLines.get(selectedRow);
                
                // Read all bookings and remove the selected one
                java.util.List<String> allBookings = new java.util.ArrayList<>();
                boolean found = false;
                
                try (BufferedReader br = new BufferedReader(new FileReader("booking.txt"))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        if (line.equals(bookingLineToCancel)) {
                            found = true;
                            // Skip this booking (delete it)
                        } else {
                            // Keep all other bookings
                            allBookings.add(line);
                        }
                    }
                }
                
                if (!found) {
                    JOptionPane.showMessageDialog(this,
                        "Error: Could not find the booking to cancel.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // Write back all remaining bookings
                try (BufferedWriter bw = new BufferedWriter(new FileWriter("booking.txt"))) {
                    for (String booking : allBookings) {
                        bw.write(booking);
                        bw.newLine();
                    }
                }
                
                // Refresh the display
                loadBookings();
                JOptionPane.showMessageDialog(this,
                        "Booking cancelled successfully.",
                        "Cancellation Complete",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                logger.log(java.util.logging.Level.SEVERE, "Error cancelling booking: " + e.getMessage(), e);
                JOptionPane.showMessageDialog(this,
                        "Could not cancel booking. Error: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_CancelBookingBtnActionPerformed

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
    private javax.swing.JButton BackBtn;
    private javax.swing.JTable BookingInfoTable;
    private javax.swing.JButton CancelBookingBtn;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
