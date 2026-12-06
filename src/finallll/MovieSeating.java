/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package finallll;

import javax.swing.JOptionPane;

/**
 *
 * @author yipsh
 */
public class MovieSeating extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MovieSeating.class.getName());
    private String movieID;
    private String movieTitle;
    private Customer customer;
    private int totalSeats;
    private String showtimeID;
    private double totalPrice;
    private int adultCount;
    private int studentCount;
    private int seniorCount;
    private java.util.Set<String> selectedSeats = new java.util.HashSet<>();
    private java.util.Set<String> bookedSeats = new java.util.HashSet<>();
    private java.awt.Color defaultColor;
    private java.awt.Color selectedColor = new java.awt.Color(56, 163, 41);

    /**
     * Creates new form MovieSeating
     */
    public MovieSeating() {
        initComponents();
    }

    /**
     * Creates new form MovieSeating with movie and customer info
     */
    public MovieSeating(String movieID, String movieTitle, Customer customer, int totalSeats, 
                        String showtimeID, double totalPrice, int adultCount, int studentCount, int seniorCount) {
        this.movieID = movieID;
        this.movieTitle = movieTitle;
        this.customer = customer;
        this.totalSeats = totalSeats;
        this.showtimeID = showtimeID;
        this.totalPrice = totalPrice;
        this.adultCount = adultCount;
        this.studentCount = studentCount;
        this.seniorCount = seniorCount;
        initComponents();
        defaultColor = A1.getBackground();
        setupSeatButtonListeners();
        loadBookedSeats();
    }
    
    private void setupSeatButtonListeners() {
        javax.swing.JButton[] seatButtons = {
            A1, A2, A3, A4, A5,
            B1, B2, B3, B4, B5,
            C1, C2, C3, C4, C5,
            D1, D2, D3, D4, D5,
            E1, E2, E3, E4, E5
        };
        
        for (javax.swing.JButton btn : seatButtons) {
            btn.addActionListener(e -> toggleSeatSelection(btn));
        }
    }
    
    private void loadBookedSeats() {
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader("booking.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 8 && data[1].equals(showtimeID)) {
                    // Parse booked seats from data[7], split by "|"
                    String[] seats = data[7].split("\\|");
                    for (String seat : seats) {
                        if (!seat.trim().isEmpty()) {
                            bookedSeats.add(seat.trim());
                        }
                    }
                }
            }
        } catch (java.io.IOException e) {
            logger.log(java.util.logging.Level.INFO, "No booking history found yet.", e);
        }
        
        // Disable booked seats
        javax.swing.JButton[] seatButtons = {
            A1, A2, A3, A4, A5,
            B1, B2, B3, B4, B5,
            C1, C2, C3, C4, C5,
            D1, D2, D3, D4, D5,
            E1, E2, E3, E4, E5
        };
        
        for (javax.swing.JButton btn : seatButtons) {
            if (bookedSeats.contains(btn.getText())) {
                btn.setEnabled(false);
                btn.setBackground(java.awt.Color.RED);
            }
        }
    }
    
    private void toggleSeatSelection(javax.swing.JButton seatBtn) {
        String seatLabel = seatBtn.getText();
        
        // Check if seat is already booked
        if (bookedSeats.contains(seatLabel)) {
            JOptionPane.showMessageDialog(this, 
                "Seat " + seatLabel + " is already booked. Please select another seat.", 
                "Seat Unavailable", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (selectedSeats.contains(seatLabel)) {
            // Deselect seat
            selectedSeats.remove(seatLabel);
            seatBtn.setBackground(defaultColor);
        } else {
            // Select seat if we haven't reached the limit
            if (selectedSeats.size() < totalSeats) {
                selectedSeats.add(seatLabel);
                seatBtn.setBackground(selectedColor);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "You can only select " + totalSeats + " seat(s). You have already selected " + selectedSeats.size() + ".", 
                    "Seat Limit Reached", 
                    JOptionPane.WARNING_MESSAGE);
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

        jLabel1 = new javax.swing.JLabel();
        BackBtn = new javax.swing.JButton();
        E1 = new javax.swing.JButton();
        E2 = new javax.swing.JButton();
        E4 = new javax.swing.JButton();
        E3 = new javax.swing.JButton();
        E5 = new javax.swing.JButton();
        ConfirmBtn = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        D1 = new javax.swing.JButton();
        D2 = new javax.swing.JButton();
        D3 = new javax.swing.JButton();
        D4 = new javax.swing.JButton();
        D5 = new javax.swing.JButton();
        C5 = new javax.swing.JButton();
        C4 = new javax.swing.JButton();
        C3 = new javax.swing.JButton();
        C2 = new javax.swing.JButton();
        C1 = new javax.swing.JButton();
        B1 = new javax.swing.JButton();
        B2 = new javax.swing.JButton();
        B3 = new javax.swing.JButton();
        B4 = new javax.swing.JButton();
        B5 = new javax.swing.JButton();
        A5 = new javax.swing.JButton();
        A4 = new javax.swing.JButton();
        A3 = new javax.swing.JButton();
        A2 = new javax.swing.JButton();
        A1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Corbel", 0, 24)); // NOI18N
        jLabel1.setText("Pick Your Seat");

        BackBtn.setText("Back");
        BackBtn.addActionListener(this::BackBtnActionPerformed);

        E1.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        E1.setText("E1");

        E2.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        E2.setText("E2");

        E4.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        E4.setText("E4");

        E3.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        E3.setText("E3");
        E3.addActionListener(this::E3ActionPerformed);

        E5.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        E5.setText("E5");
        E5.addActionListener(this::E5ActionPerformed);

        ConfirmBtn.setText("Confirm");
        ConfirmBtn.addActionListener(this::ConfirmBtnActionPerformed);

        jLabel2.setFont(new java.awt.Font("Corbel", 0, 18)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Screen");
        jLabel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        D1.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        D1.setText("D1");

        D2.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        D2.setText("D2");

        D3.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        D3.setText("D3");
        D3.addActionListener(this::D3ActionPerformed);

        D4.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        D4.setText("D4");

        D5.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        D5.setText("D5");

        C5.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        C5.setText("C5");

        C4.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        C4.setText("C4");

        C3.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        C3.setText("C3");

        C2.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        C2.setText("C2");

        C1.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        C1.setText("C1");

        B1.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        B1.setText("B1");

        B2.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        B2.setText("B2");

        B3.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        B3.setText("B3");

        B4.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        B4.setText("B4");

        B5.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        B5.setText("B5");

        A5.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        A5.setText("A5");

        A4.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        A4.setText("A4");

        A3.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        A3.setText("A3");

        A2.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        A2.setText("A2");

        A1.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        A1.setText("A1");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addComponent(BackBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(ConfirmBtn)
                .addGap(56, 56, 56))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(117, 117, 117)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(A1)
                            .addComponent(B1)
                            .addComponent(C1)
                            .addComponent(D1)
                            .addComponent(E1))
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(A2)
                            .addComponent(B2)
                            .addComponent(C2)
                            .addComponent(D2)
                            .addComponent(E2))
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(A3)
                            .addComponent(B3)
                            .addComponent(C3)
                            .addComponent(D3)
                            .addComponent(E3))
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(A4)
                            .addComponent(B4)
                            .addComponent(C4)
                            .addComponent(D4)
                            .addComponent(E4))
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(A5)
                            .addComponent(B5)
                            .addComponent(C5)
                            .addComponent(D5)
                            .addComponent(E5)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(166, 166, 166)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 379, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(117, 117, 117))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(281, 281, 281))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(A5)
                    .addComponent(A4)
                    .addComponent(A3)
                    .addComponent(A2)
                    .addComponent(A1))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(B1)
                    .addComponent(B2)
                    .addComponent(B3)
                    .addComponent(B4)
                    .addComponent(B5))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(C5)
                    .addComponent(C4)
                    .addComponent(C3)
                    .addComponent(C2)
                    .addComponent(C1))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(D1)
                    .addComponent(D2)
                    .addComponent(D3)
                    .addComponent(D4)
                    .addComponent(D5))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(E1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(E2)
                    .addComponent(E3)
                    .addComponent(E4)
                    .addComponent(E5))
                .addGap(44, 44, 44)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BackBtn)
                    .addComponent(ConfirmBtn))
                .addGap(21, 21, 21))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void E3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_E3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_E3ActionPerformed

    private void E5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_E5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_E5ActionPerformed

    private void D3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_D3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_D3ActionPerformed

    private void BackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackBtnActionPerformed
        if (customer != null && movieID != null && movieTitle != null) {
            MovieShowtimes page = new MovieShowtimes(movieID, movieTitle, customer);
            page.setVisible(true);
        } else {
            // Fallback to MainMenu if parameters aren't available
            MainMenu menu = new MainMenu(customer);
            menu.setVisible(true);
        }
        this.dispose();
    }//GEN-LAST:event_BackBtnActionPerformed

    private void ConfirmBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConfirmBtnActionPerformed
        if (selectedSeats.size() != totalSeats) {
            JOptionPane.showMessageDialog(this, 
                "Please select exactly " + totalSeats + " seat(s). You have selected " + selectedSeats.size() + ".", 
                "Incomplete Seat Selection", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Prepare selected seats string
        String selectedSeatsList = String.join("|", selectedSeats);
        
        // Load the showtime to pass to MoviePayment
        Showtime selectedShowtime = null;
        for (Showtime s : Showtime.loadShowtimes()) {
            if (s.getShowtimeID().equals(showtimeID)) {
                selectedShowtime = s;
                break;
            }
        }
        
        if (selectedShowtime == null) {
            JOptionPane.showMessageDialog(this, 
                "Error: Could not load showtime details.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        String priceBreakdown = 
            "Adults: RM " + String.format("%.2f", adultCount * selectedShowtime.getPrice()) + "\n" +
            "Students: RM " + String.format("%.2f", studentCount * selectedShowtime.getStudentPrice()) + " (20% discount)\n" +
            "Seniors/OKU: RM " + String.format("%.2f", seniorCount * selectedShowtime.getOkuPrice()) + " (RM5 discount)\n" +
            "Total: RM " + String.format("%.2f", totalPrice);
        
        JOptionPane.showMessageDialog(this,
        "Booking Details:\n" +
        "Showtime ID: " + showtimeID + "\n" +
        "Movie ID: " + movieID + "\n" +
        "Movie: " + movieTitle + "\n" +
        "Date: " + selectedShowtime.getDate() + "\n" +
        "Time: " + selectedShowtime.getTime() + "\n" +
        "Hall: " + selectedShowtime.getHall() + "\n" +
        "Total Tickets: " + totalSeats + "\n" +
        "Selected Seats: " + String.join(", ", selectedSeats) + "\n\n" +
        "Price Breakdown:\n" + priceBreakdown,
        "Booking Info",
        JOptionPane.INFORMATION_MESSAGE
    );
        
        // Open MoviePayment with selected seats
        MoviePayment mp = new MoviePayment(selectedShowtime, totalSeats, totalPrice, customer, 
                                           adultCount, studentCount, seniorCount, selectedSeatsList);
        mp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ConfirmBtnActionPerformed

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MovieSeating().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton A1;
    private javax.swing.JButton A2;
    private javax.swing.JButton A3;
    private javax.swing.JButton A4;
    private javax.swing.JButton A5;
    private javax.swing.JButton B1;
    private javax.swing.JButton B2;
    private javax.swing.JButton B3;
    private javax.swing.JButton B4;
    private javax.swing.JButton B5;
    private javax.swing.JButton BackBtn;
    private javax.swing.JButton C1;
    private javax.swing.JButton C2;
    private javax.swing.JButton C3;
    private javax.swing.JButton C4;
    private javax.swing.JButton C5;
    private javax.swing.JButton ConfirmBtn;
    private javax.swing.JButton D1;
    private javax.swing.JButton D2;
    private javax.swing.JButton D3;
    private javax.swing.JButton D4;
    private javax.swing.JButton D5;
    private javax.swing.JButton E1;
    private javax.swing.JButton E2;
    private javax.swing.JButton E3;
    private javax.swing.JButton E4;
    private javax.swing.JButton E5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
