/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package finallll;

import java.io.*;
import java.util.*;
import javax.swing.*;
import jakarta.mail.*;
import jakarta.mail.internet.*;

public class PaymentGUI extends javax.swing.JFrame {

    Payment p;
    String bookingID;
    int maxSeats;
    ButtonGroup paymentGroup;
    String showID;
    String movieTitle;
    private String[] seats;
    private String [] types; 
    private String hall;
    private String date;
    private String time;

    public PaymentGUI(String bookingID, String movieTitle, String[] seats, String[] types, String showID, String hall, String date, String time) {
    initComponents();
    this.bookingID = bookingID;
    this.movieTitle=movieTitle;
    this.seats = seats;
    this.maxSeats = seats.length;
    this.showID = showID;
    this.types=types;
    this.hall = hall;
    this.date = date;
    this.time = time;
        p = new Payment(maxSeats);

        // group radio buttons
        paymentGroup = new ButtonGroup();
        paymentGroup.add(CashBtn);
        paymentGroup.add(QRBtn);
        paymentGroup.add(CardBtn);

        updateDisplay();
    }

    private void updateDisplay(){
        AdultTF.setText(String.valueOf(p.getAdult()));
        KidsTF.setText(String.valueOf(p.getKids()));
        DisabledTF.setText(String.valueOf(p.getDisabled()));
    }

    private String getPaymentMethod(){
        if(CashBtn.isSelected()) return "Pay By Cash";
        if(QRBtn.isSelected()) return "Pay By QR";
        if(CardBtn.isSelected()) return "Pay By Card";
        return "";
    }


    private void confirmPayment() {
    String paymentMethod = getPaymentMethod();
    if (paymentMethod.equals("")) {
        JOptionPane.showMessageDialog(this, "Please select a payment method!");
        return;
    }

    if (p.getTotal() != maxSeats) {
        JOptionPane.showMessageDialog(this, "Total tickets must equal selected seats!");
        return;
    }

    ArrayList<String> seatTypes = new ArrayList<>();
    for (int i = 0; i < p.getAdult(); i++) 
        seatTypes.add("Adult");
    for (int i = 0; i < p.getKids(); i++) 
        seatTypes.add("Kids");
    for (int i = 0; i < p.getDisabled(); i++) 
        seatTypes.add("Disabled");

    while (seatTypes.size() < seats.length) 
        seatTypes.add("Unknown");

    // Read existing file
    File f = new File("information.txt");
    ArrayList<String> allLines = new ArrayList<>();
    try (Scanner sc = new Scanner(f)) {
        while (sc.hasNextLine()) {
            allLines.add(sc.nextLine());
        }
    } catch (Exception e) {
    }

    allLines.removeIf(line -> line.startsWith(bookingID + "|"));

    // Add new lines for this booking
    for (int i = 0; i < seats.length; i++) {
    String seat = seats[i];
    String type = seatTypes.get(i);

    BookingManager booking = new BookingManager(
        bookingID,
        movieTitle,
        seat,              
        hall,
        time,
        date,
        type,              
        paymentMethod,     
        ""                 
    );
    allLines.add(booking.toCSV());
}

    // Rewrite the file
    try (PrintWriter pw = new PrintWriter(f)) {
        for (String line : allLines) {
            pw.println(line);
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error writing file: " + e.getMessage());
        return;
    }

    JOptionPane.showMessageDialog(this, "Payment Successful!");
    p.addPrice(showID);
    
    StringBuilder receipt = new StringBuilder();

    receipt.append("=========== RECEIPT ===========\n");
    receipt.append("Booking ID : ").append(bookingID).append("\n");
    receipt.append("Movie      : ").append(movieTitle).append("\n");
    receipt.append("--------------------------------\n");

    receipt.append("Seats & Types:\n");

    for (int i = 0; i < seats.length; i++) {
        receipt.append(String.format("%-5s : %-10s\n", seats[i], seatTypes.get(i)));
    }

    receipt.append("--------------------------------\n");
    receipt.append("Payment    : ").append(paymentMethod).append("\n");
    receipt.append("Total (RM) : ").append(String.format("%.2f", p.getTotalPrice(showID))).append("\n");
    receipt.append("================================\n");
    receipt.append("Thank you for your purchase!");
    
    String userEmail = emailTF.getText().trim();
    if (!userEmail.isEmpty()) {
        ConfirmBtn.setText("Sending..."); 
        sendEmailReceipt(userEmail, receipt.toString());
    }
    
    JTextArea textArea = new JTextArea(receipt.toString());
    textArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
    textArea.setEditable(false);

    JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Payment Receipt", JOptionPane.INFORMATION_MESSAGE);

    Interface main = new Interface();
    main.setVisible(true);
    this.dispose();
}
    
    private void sendEmailReceipt(String toEmail, String receiptBody) {
        try {
            Message message = CinemaMail.newMessage(toEmail);

            message.setSubject("APU Cinema Receipt - Booking " + bookingID);
            message.setText(receiptBody); // Dumps the generated receipt text here
            
            Transport.send(message);
            System.out.println("Email sent successfully to " + toEmail);

        } catch (MessagingException e) {
            System.out.println("Email Failed: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "Receipt generated. Email could not be sent.\n" + e.getMessage(), "Email Error", JOptionPane.WARNING_MESSAGE);
        }
    }
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        AdultTF = new javax.swing.JTextField();
        APlusBtn = new javax.swing.JButton();
        AMinusBtn = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        KidsTF = new javax.swing.JTextField();
        KPlusBtn = new javax.swing.JButton();
        KMinusBtn = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        DisabledTF = new javax.swing.JTextField();
        DPlusBtn = new javax.swing.JButton();
        DMinusBtn = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        QRBtn = new javax.swing.JRadioButton();
        CardBtn = new javax.swing.JRadioButton();
        CashBtn = new javax.swing.JRadioButton();
        ConfirmBtn = new javax.swing.JButton();
        emailTF = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Payment Page");

        jLabel1.setFont(new java.awt.Font("Corbel", 0, 18)); // NOI18N
        jLabel1.setText("Select Your Ticket Types and Payments");

        AdultTF.setFont(new java.awt.Font("Agency FB", 0, 12)); // NOI18N
        AdultTF.addActionListener(this::AdultTFActionPerformed);

        APlusBtn.setFont(new java.awt.Font("Agency FB", 0, 12)); // NOI18N
        APlusBtn.setText("+");
        APlusBtn.addActionListener(this::APlusBtnActionPerformed);

        AMinusBtn.setFont(new java.awt.Font("Agency FB", 0, 12)); // NOI18N
        AMinusBtn.setText("-");
        AMinusBtn.addActionListener(this::AMinusBtnActionPerformed);

        jLabel2.setText("Adult:");

        KidsTF.setFont(new java.awt.Font("Agency FB", 0, 12)); // NOI18N
        KidsTF.addActionListener(this::KidsTFActionPerformed);

        KPlusBtn.setFont(new java.awt.Font("Agency FB", 0, 12)); // NOI18N
        KPlusBtn.setText("+");
        KPlusBtn.addActionListener(this::KPlusBtnActionPerformed);

        KMinusBtn.setFont(new java.awt.Font("Agency FB", 0, 12)); // NOI18N
        KMinusBtn.setText("-");
        KMinusBtn.addActionListener(this::KMinusBtnActionPerformed);

        jLabel3.setText("Kids");

        DisabledTF.setFont(new java.awt.Font("Agency FB", 0, 12)); // NOI18N
        DisabledTF.addActionListener(this::DisabledTFActionPerformed);

        DPlusBtn.setFont(new java.awt.Font("Agency FB", 0, 12)); // NOI18N
        DPlusBtn.setText("+");
        DPlusBtn.addActionListener(this::DPlusBtnActionPerformed);

        DMinusBtn.setFont(new java.awt.Font("Agency FB", 0, 12)); // NOI18N
        DMinusBtn.setText("-");
        DMinusBtn.addActionListener(this::DMinusBtnActionPerformed);

        jLabel4.setText("Disabled");

        QRBtn.setText("QrCode");

        CardBtn.setText("Credit/Debit Card");

        CashBtn.setText("Cash");

        ConfirmBtn.setText("Confirm");
        ConfirmBtn.addActionListener(this::ConfirmBtnActionPerformed);

        emailTF.addActionListener(this::emailTFActionPerformed);

        jLabel5.setText("Email for receipt:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(AMinusBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE)
                                    .addComponent(KMinusBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(KidsTF, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(KPlusBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(AdultTF, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(APlusBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(0, 36, Short.MAX_VALUE)
                                        .addComponent(jLabel5)
                                        .addGap(18, 18, 18)
                                        .addComponent(emailTF, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(12, 12, 12))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(166, 166, 166)
                                        .addComponent(DMinusBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(DisabledTF, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(DPlusBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(50, 50, 50))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(207, 207, 207)
                        .addComponent(ConfirmBtn))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(190, 190, 190)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(QRBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CashBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CardBtn))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(AdultTF)
                    .addComponent(APlusBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                    .addComponent(AMinusBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(KidsTF, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                    .addComponent(KPlusBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                    .addComponent(KMinusBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(DMinusBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(DisabledTF, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DPlusBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                .addComponent(CashBtn)
                .addGap(18, 18, 18)
                .addComponent(QRBtn)
                .addGap(18, 18, 18)
                .addComponent(CardBtn)
                .addGap(59, 59, 59)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(emailTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(35, 35, 35)
                .addComponent(ConfirmBtn)
                .addGap(29, 29, 29))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void APlusBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_APlusBtnActionPerformed
        // TODO add your handling code here:
        if(!p.addAdult()){
            JOptionPane.showMessageDialog(this,"Exceeded number of seats!");
        }
        updateDisplay();
    
    }//GEN-LAST:event_APlusBtnActionPerformed

    private void AMinusBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AMinusBtnActionPerformed
        // TODO add your handling code here:
        p.minusAdult();
        updateDisplay();
    }//GEN-LAST:event_AMinusBtnActionPerformed

    private void KPlusBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KPlusBtnActionPerformed
        // TODO add your handling code here:
        if(!p.addKids()){
            JOptionPane.showMessageDialog(this,"Exceeded number of seats!");
        }
        updateDisplay();

    }//GEN-LAST:event_KPlusBtnActionPerformed

    private void KMinusBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KMinusBtnActionPerformed
        // TODO add your handling code here:
        p.minusKids();
        updateDisplay();
    }//GEN-LAST:event_KMinusBtnActionPerformed

    private void DPlusBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DPlusBtnActionPerformed
        // TODO add your handling code here:
        if(!p.addDisabled()){
            JOptionPane.showMessageDialog(this,"Exceeded number of seats!");
        }
        updateDisplay();
    
    }//GEN-LAST:event_DPlusBtnActionPerformed

    private void DMinusBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DMinusBtnActionPerformed
        // TODO add your handling code here:
        p.minusDisabled();
        updateDisplay();
    }//GEN-LAST:event_DMinusBtnActionPerformed

    private void AdultTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdultTFActionPerformed
        // TODO add your handling code here:
        try{
            int val = Integer.parseInt(AdultTF.getText());
            if(!p.setAdult(val)){
                JOptionPane.showMessageDialog(this,"Exceeded max seats!");
            }
        }catch(Exception e){
            p.setAdult(0);
        }
        updateDisplay();
    }//GEN-LAST:event_AdultTFActionPerformed

    private void KidsTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KidsTFActionPerformed
        // TODO add your handling code here:
        try{
            int val = Integer.parseInt(KidsTF.getText());
            if(!p.setKids(val)){
                JOptionPane.showMessageDialog(this,"Exceeded max seats!");
            }
        }catch(Exception e){
            p.setKids(0);
        }
        updateDisplay();
    }//GEN-LAST:event_KidsTFActionPerformed

    private void DisabledTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DisabledTFActionPerformed
        // TODO add your handling code here:
        try{
            int val = Integer.parseInt(DisabledTF.getText());
            if(!p.setDisabled(val)){
                JOptionPane.showMessageDialog(this,"Exceeded max seats!");
            }
        }catch(Exception e){
            p.setDisabled(0);
        }
        updateDisplay();
    }//GEN-LAST:event_DisabledTFActionPerformed

    private void ConfirmBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConfirmBtnActionPerformed
        confirmPayment();
    }//GEN-LAST:event_ConfirmBtnActionPerformed

    private void emailTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailTFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailTFActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AMinusBtn;
    private javax.swing.JButton APlusBtn;
    private javax.swing.JTextField AdultTF;
    private javax.swing.JRadioButton CardBtn;
    private javax.swing.JRadioButton CashBtn;
    private javax.swing.JButton ConfirmBtn;
    private javax.swing.JButton DMinusBtn;
    private javax.swing.JButton DPlusBtn;
    private javax.swing.JTextField DisabledTF;
    private javax.swing.JButton KMinusBtn;
    private javax.swing.JButton KPlusBtn;
    private javax.swing.JTextField KidsTF;
    private javax.swing.JRadioButton QRBtn;
    private javax.swing.JTextField emailTF;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    // End of variables declaration//GEN-END:variables


}

