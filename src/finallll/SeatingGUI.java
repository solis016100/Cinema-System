/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package finallll;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.JOptionPane;
import javax.swing.JToggleButton;

/**
 *
 * @author Uanse
 */
public class SeatingGUI extends javax.swing.JFrame {

    String ShowID;
    String MovieTitle;
    boolean isModify = false;
    String bookingID = "";
    String oldSeat = "";
    String hall;
    String date;
    String time;

    ArrayList<String> oldSeatsList = new ArrayList<>();
    String[] oldTypes;
    Clerk c = new Clerk();
    SeatManager s = new SeatManager();
    String[] bookingIDs; 
    
    
   
    public SeatingGUI(String showID, String movieTitle, String hall, String date, String time) {
    this.ShowID = showID;
    this.MovieTitle = movieTitle;
    this.hall = hall;
    this.date = date;
    this.time = time;
    this.isModify = false; 
    initComponents();
    setupSeatButtons();
//    checkTakenSeats();
    }
    
    public SeatingGUI(String showID, String movieTitle, String bookingID, ArrayList<String> oldSeatsList, String[] oldTypes, String hall, String date, String time) {
    this.ShowID = showID;
    this.MovieTitle = movieTitle;
    this.bookingID = bookingID;
    this.oldSeatsList = oldSeatsList; 
    this.oldTypes = oldTypes;
    this.hall = hall;
    this.date = date;
    this.time = time;
    this.isModify = true;

    initComponents();
    setupSeatButtons();
//    checkTakenSeats();
}



private void setupSeatButtons() {
    JToggleButton[] allButtons = {
        BtnA1, BtnA2, BtnA3, BtnA4, BtnA5,
        BtnB1, BtnB2, BtnB3, BtnB4, BtnB5,
        BtnC1, BtnC2, BtnC3, BtnC4, BtnC5,
        BtnD1, BtnD2, BtnD3, BtnD4, BtnD5,
        BtnE1, BtnE2, BtnE3, BtnE4, BtnE5
    };

    for (JToggleButton btn : allButtons) {
        String seat = btn.getText();

        boolean taken = s.loadSeats(seat, ShowID);

        if (taken && !(isModify && oldSeatsList.contains(seat))) {
            btn.setEnabled(false);
            btn.setBackground(Color.RED);
            btn.setContentAreaFilled(true);
            btn.setBorderPainted(false);
        } else {
            btn.setContentAreaFilled(true);
            btn.setBorderPainted(true);
            btn.setEnabled(true);

        if (isModify && oldSeatsList.contains(seat)) {
            btn.setBackground(new java.awt.Color(161, 126, 24)); 
            btn.setContentAreaFilled(true);
            btn.setBorderPainted(false);
            btn.setEnabled(true);
            }

            btn.addActionListener(e -> handleSeatClick(btn));
        }
    }
}   
    private ArrayList<String> selectedSeatsList = new ArrayList<>();

private void handleSeatClick(JToggleButton btn) {
    String seat = btn.getText();

    // Old seats cannot be toggled in modify mode
    if (isModify && oldSeatsList.contains(seat)) return;

    // Seat is taken
    if (s.loadSeats(seat, ShowID)) return;

    // Toggle selection
    if (selectedSeatsList.contains(seat)) {
        selectedSeatsList.remove(seat);
        btn.setBackground(null); // deselect
    } else {
        selectedSeatsList.add(seat);
        btn.setBackground(new java.awt.Color(56, 163, 41)); // select
    }

    btn.setContentAreaFilled(true);
    btn.setBorderPainted(false);
}

private void confirmBooking() {
    // MODIFY MODE
    if (isModify) {
        if (selectedSeatsList.size() != oldSeatsList.size()) {
            JOptionPane.showMessageDialog(this, "Seat number must match original booking!");
            return;
        }

        String[] newSeats = selectedSeatsList.toArray(new String[0]);
        boolean success = c.modifySeat(
                bookingID,
                newSeats,
                oldSeatsList.toArray(new String[0]),
                oldTypes,
                ShowID
        );

        if (success) {
            JOptionPane.showMessageDialog(this, "Modify Successful!");
            dispose();
            Interface main = new Interface();
            main.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Modify Failed!");
        }
        return;
    }

    // NORMAL BOOKING
    if (selectedSeatsList.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Select seat first!");
        return;
    }

    String[] seats = selectedSeatsList.toArray(new String[0]);
    String[] types = new String[seats.length]; // or assign actual types

    boolean success = c.AddBooking(MovieTitle, ShowID, seats, types);

    if (success) {
        JOptionPane.showMessageDialog(this, "Booking Successful!");
        PaymentGUI payGUI = new PaymentGUI(c.getBookingID(), MovieTitle, seats, types, ShowID, time, date, hall);
        payGUI.setVisible(true);
        dispose();
    } else {
        JOptionPane.showMessageDialog(this, "Booking Failed!");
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
        jLabel2 = new javax.swing.JLabel();
        BtnA1 = new javax.swing.JToggleButton();
        BtnA2 = new javax.swing.JToggleButton();
        BtnA3 = new javax.swing.JToggleButton();
        BtnA5 = new javax.swing.JToggleButton();
        BtnA4 = new javax.swing.JToggleButton();
        BtnB1 = new javax.swing.JToggleButton();
        BtnB2 = new javax.swing.JToggleButton();
        BtnB3 = new javax.swing.JToggleButton();
        BtnB4 = new javax.swing.JToggleButton();
        BtnB5 = new javax.swing.JToggleButton();
        BtnC1 = new javax.swing.JToggleButton();
        BtnC2 = new javax.swing.JToggleButton();
        BtnC3 = new javax.swing.JToggleButton();
        BtnC4 = new javax.swing.JToggleButton();
        BtnC5 = new javax.swing.JToggleButton();
        BtnD1 = new javax.swing.JToggleButton();
        BtnD2 = new javax.swing.JToggleButton();
        BtnD3 = new javax.swing.JToggleButton();
        BtnD4 = new javax.swing.JToggleButton();
        BtnD5 = new javax.swing.JToggleButton();
        BtnE1 = new javax.swing.JToggleButton();
        BtnE2 = new javax.swing.JToggleButton();
        BtnE3 = new javax.swing.JToggleButton();
        BtnE4 = new javax.swing.JToggleButton();
        BtnE5 = new javax.swing.JToggleButton();
        ConfirmBtn = new javax.swing.JButton();
        BackBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Select Seats Page");

        jLabel1.setFont(new java.awt.Font("Corbel", 0, 24)); // NOI18N
        jLabel1.setText("Pick Your Seat");

        jLabel2.setText("Screen");

        BtnA1.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnA1.setText("A1");
        BtnA1.addActionListener(this::BtnA1ActionPerformed);

        BtnA2.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnA2.setText("A2");
        BtnA2.addActionListener(this::BtnA2ActionPerformed);

        BtnA3.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnA3.setText("A3");
        BtnA3.addActionListener(this::BtnA3ActionPerformed);

        BtnA5.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnA5.setText("A5");
        BtnA5.addActionListener(this::BtnA5ActionPerformed);

        BtnA4.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnA4.setText("A4");
        BtnA4.addActionListener(this::BtnA4ActionPerformed);

        BtnB1.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnB1.setText("B1");
        BtnB1.addActionListener(this::BtnB1ActionPerformed);

        BtnB2.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnB2.setText("B2");
        BtnB2.addActionListener(this::BtnB2ActionPerformed);

        BtnB3.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnB3.setText("B3");
        BtnB3.addActionListener(this::BtnB3ActionPerformed);

        BtnB4.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnB4.setText("B4");
        BtnB4.addActionListener(this::BtnB4ActionPerformed);

        BtnB5.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnB5.setText("B5");
        BtnB5.addActionListener(this::BtnB5ActionPerformed);

        BtnC1.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnC1.setText("C1");
        BtnC1.addActionListener(this::BtnC1ActionPerformed);

        BtnC2.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnC2.setText("C2");
        BtnC2.addActionListener(this::BtnC2ActionPerformed);

        BtnC3.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnC3.setText("C3");
        BtnC3.addActionListener(this::BtnC3ActionPerformed);

        BtnC4.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnC4.setText("C4");
        BtnC4.addActionListener(this::BtnC4ActionPerformed);

        BtnC5.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnC5.setText("C5");
        BtnC5.addActionListener(this::BtnC5ActionPerformed);

        BtnD1.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnD1.setText("D1");
        BtnD1.addActionListener(this::BtnD1ActionPerformed);

        BtnD2.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnD2.setText("D2");
        BtnD2.addActionListener(this::BtnD2ActionPerformed);

        BtnD3.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnD3.setText("D3");
        BtnD3.addActionListener(this::BtnD3ActionPerformed);

        BtnD4.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnD4.setText("D4");
        BtnD4.addActionListener(this::BtnD4ActionPerformed);

        BtnD5.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnD5.setText("D5");
        BtnD5.addActionListener(this::BtnD5ActionPerformed);

        BtnE1.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnE1.setText("E1");
        BtnE1.addActionListener(this::BtnE1ActionPerformed);

        BtnE2.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnE2.setText("E2");
        BtnE2.addActionListener(this::BtnE2ActionPerformed);

        BtnE3.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnE3.setText("E3");
        BtnE3.addActionListener(this::BtnE3ActionPerformed);

        BtnE4.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnE4.setText("E4");
        BtnE4.addActionListener(this::BtnE4ActionPerformed);

        BtnE5.setFont(new java.awt.Font("Arial", 1, 10)); // NOI18N
        BtnE5.setText("E5");
        BtnE5.addActionListener(this::BtnE5ActionPerformed);

        ConfirmBtn.setText("Confirm");
        ConfirmBtn.addActionListener(this::ConfirmBtnActionPerformed);

        BackBtn.setText("Back");
        BackBtn.addActionListener(this::BackBtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(BackBtn)
                .addGap(53, 53, 53)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(BtnB1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BtnC1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BtnD1, javax.swing.GroupLayout.DEFAULT_SIZE, 52, Short.MAX_VALUE))
                            .addComponent(BtnE1, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(46, 46, 46)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(BtnD2, javax.swing.GroupLayout.DEFAULT_SIZE, 52, Short.MAX_VALUE)
                            .addComponent(BtnC2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(BtnB2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(BtnE2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(57, 57, 57)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 205, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(2, 9, Short.MAX_VALUE)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(152, 152, 152))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(49, 49, 49)
                                .addComponent(BtnE3, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(156, 156, 156)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(BtnE5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(BtnD5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(BtnA1, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(46, 46, 46)
                        .addComponent(BtnA2, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(BtnA3, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(48, 48, 48)
                                .addComponent(BtnA4, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(BtnB3, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(BtnC3, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(BtnD3, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(48, 48, 48)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(BtnE4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(BtnD4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(BtnC4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(BtnB4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(56, 56, 56)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(BtnA5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(BtnB5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(BtnC5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(133, 133, 133))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(ConfirmBtn)
                .addGap(327, 327, 327))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(BackBtn)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnA5)
                    .addComponent(BtnA4)
                    .addComponent(BtnA3)
                    .addComponent(BtnA2)
                    .addComponent(BtnA1))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnB4)
                    .addComponent(BtnB3)
                    .addComponent(BtnB2)
                    .addComponent(BtnB1)
                    .addComponent(BtnB5))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnC1)
                    .addComponent(BtnC2)
                    .addComponent(BtnC3)
                    .addComponent(BtnC4)
                    .addComponent(BtnC5))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnD1)
                    .addComponent(BtnD2)
                    .addComponent(BtnD3)
                    .addComponent(BtnD5)
                    .addComponent(BtnD4))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnE1)
                    .addComponent(BtnE2)
                    .addComponent(BtnE3)
                    .addComponent(BtnE4)
                    .addComponent(BtnE5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(ConfirmBtn)
                .addGap(15, 15, 15))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void BtnB4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnB4ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnB4);
    }//GEN-LAST:event_BtnB4ActionPerformed

    private void BtnC5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnC5ActionPerformed
        // TODO add your handling code here:
//           handleSeat(BtnC5); 
    }//GEN-LAST:event_BtnC5ActionPerformed

    private void BtnB5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnB5ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnB5);
    }//GEN-LAST:event_BtnB5ActionPerformed

    private void BtnD1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnD1ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnD1);
    }//GEN-LAST:event_BtnD1ActionPerformed

    private void BtnD2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnD2ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnD2);
    }//GEN-LAST:event_BtnD2ActionPerformed

    private void BtnD3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnD3ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnD3);
    }//GEN-LAST:event_BtnD3ActionPerformed

    private void BtnD5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnD5ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnD5);
    }//GEN-LAST:event_BtnD5ActionPerformed

    private void BtnD4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnD4ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnD4);
    }//GEN-LAST:event_BtnD4ActionPerformed

    private void BtnE1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnE1ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnE1);
    }//GEN-LAST:event_BtnE1ActionPerformed

    private void BtnE2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnE2ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnE2);
    }//GEN-LAST:event_BtnE2ActionPerformed

    private void BtnE3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnE3ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnE3);
    }//GEN-LAST:event_BtnE3ActionPerformed

    private void BtnE4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnE4ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnE4);
    }//GEN-LAST:event_BtnE4ActionPerformed

    private void BtnE5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnE5ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnE5);
    }//GEN-LAST:event_BtnE5ActionPerformed

    private void ConfirmBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConfirmBtnActionPerformed
        // TODO add your handling code here:
            confirmBooking();
    }//GEN-LAST:event_ConfirmBtnActionPerformed

    private void BtnA1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnA1ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnA1);
    }//GEN-LAST:event_BtnA1ActionPerformed

    private void BtnA2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnA2ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnA2);
    }//GEN-LAST:event_BtnA2ActionPerformed

    private void BtnA3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnA3ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnA3);
    }//GEN-LAST:event_BtnA3ActionPerformed

    private void BtnA4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnA4ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnA4);
    }//GEN-LAST:event_BtnA4ActionPerformed

    private void BtnA5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnA5ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnA5);
    }//GEN-LAST:event_BtnA5ActionPerformed

    private void BtnB1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnB1ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnB1);
    }//GEN-LAST:event_BtnB1ActionPerformed

    private void BtnB2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnB2ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnB2);
    }//GEN-LAST:event_BtnB2ActionPerformed

    private void BtnB3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnB3ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnB3);
    }//GEN-LAST:event_BtnB3ActionPerformed

    private void BtnC1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnC1ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnC1);
    }//GEN-LAST:event_BtnC1ActionPerformed

    private void BtnC2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnC2ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnC2);
    }//GEN-LAST:event_BtnC2ActionPerformed

    private void BtnC3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnC3ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnC3);
    }//GEN-LAST:event_BtnC3ActionPerformed

    private void BtnC4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnC4ActionPerformed
        // TODO add your handling code here:
//            handleSeat(BtnC4);
    }//GEN-LAST:event_BtnC4ActionPerformed

    private void BackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackBtnActionPerformed
        String movieTitle;
        ShowtimeGUI shw = new ShowtimeGUI(this.MovieTitle);
        shw.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BackBtnActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BackBtn;
    private javax.swing.JToggleButton BtnA1;
    private javax.swing.JToggleButton BtnA2;
    private javax.swing.JToggleButton BtnA3;
    private javax.swing.JToggleButton BtnA4;
    private javax.swing.JToggleButton BtnA5;
    private javax.swing.JToggleButton BtnB1;
    private javax.swing.JToggleButton BtnB2;
    private javax.swing.JToggleButton BtnB3;
    private javax.swing.JToggleButton BtnB4;
    private javax.swing.JToggleButton BtnB5;
    private javax.swing.JToggleButton BtnC1;
    private javax.swing.JToggleButton BtnC2;
    private javax.swing.JToggleButton BtnC3;
    private javax.swing.JToggleButton BtnC4;
    private javax.swing.JToggleButton BtnC5;
    private javax.swing.JToggleButton BtnD1;
    private javax.swing.JToggleButton BtnD2;
    private javax.swing.JToggleButton BtnD3;
    private javax.swing.JToggleButton BtnD4;
    private javax.swing.JToggleButton BtnD5;
    private javax.swing.JToggleButton BtnE1;
    private javax.swing.JToggleButton BtnE2;
    private javax.swing.JToggleButton BtnE3;
    private javax.swing.JToggleButton BtnE4;
    private javax.swing.JToggleButton BtnE5;
    private javax.swing.JButton ConfirmBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
