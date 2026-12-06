/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package finallll;

import java.io.BufferedReader;
import java.io.FileReader;
import javax.swing.JOptionPane;
import javax.swing.SpinnerNumberModel;
import javax.swing.RowFilter;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author yipsh
 */
public class MovieShowtimes extends javax.swing.JFrame {
    private Customer customer;
    private Showtime selectedShowtime;
//public MovieShowtimes(String default_Movie) {
//    initComponents();
//    MovieLabel.setText(default_Movie);
//}
        
//    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MovieShowtimes.class.getName());
private static final java.util.logging.Logger logger =
    java.util.logging.Logger.getLogger(MovieShowtimes.class.getName());
    
private DefaultTableModel SeatModel = new DefaultTableModel();
private TableRowSorter<DefaultTableModel> seatSorter;
private int lastAdultCount = 0;
private int lastStudentCount = 0;
private int lastSeniorCount = 0;
    /**
     * Creates new form MovieShowtimes
     * @param MovieID
     * @param Movie
     */
//private void MovieShowtimes() {
//    DefaultTableModel model = (DefaultTableModel) SeatTable.getModel();
//    TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
//    SeatTable.setRowSorter(sorter);
//
//    sorter.setRowFilter(new RowFilter<DefaultTableModel, Integer>() {
//        @Override
//        public boolean include(Entry<? extends DefaultTableModel, ? extends Integer> entry) {
//            String dateStr = entry.getStringValue(2); // column index for Date (e.g. "12/4/2026")
//
//            try {
//                // Split the string by "/" → [day, month, year]
//                String[] parts = dateStr.split("/");
//                int day = Integer.parseInt(parts[0]);
//                int month = Integer.parseInt(parts[1]);
//
//                return day == selectedDate && month == selectedMonth;
//            } catch (Exception e) {
//                return false;
//            }
//        }
//    
//}
    
public MovieShowtimes(String MovieID, String Movie, Customer customer) {
    initComponents();
    this.setTitle("Movie Showtimes");
    this.customer = customer;
    MovieLabel.setText(Movie);
    
SeatSpinner.setModel(new SpinnerNumberModel(1, 1, 10, 1));
DateSpinner.setModel(new SpinnerNumberModel(0, 0, 31, 1));
MonthSpinner.setModel(new SpinnerNumberModel(0, 0, 12, 1));

    // Initialize ticket type spinners with max value based on seat spinner
    int maxSeats = (int) SeatSpinner.getValue();
    AdultSpinner.setModel(new SpinnerNumberModel(0, 0, maxSeats, 1));
    StudentSpinner.setModel(new SpinnerNumberModel(0, 0, maxSeats, 1));
    jSpinner2.setModel(new SpinnerNumberModel(0, 0, maxSeats, 1));
    
    // Add change listeners to sync the max value and validate combined total
    ChangeListener updateMaxSpinners = evt -> {
        int totalSeats = (int) SeatSpinner.getValue();
        ((SpinnerNumberModel) AdultSpinner.getModel()).setMaximum(totalSeats);
        ((SpinnerNumberModel) StudentSpinner.getModel()).setMaximum(totalSeats);
        ((SpinnerNumberModel) jSpinner2.getModel()).setMaximum(totalSeats);
        validateTicketTotal();
    };
    
    ChangeListener validateTotal = evt -> validateTicketTotal();
    
    SeatSpinner.addChangeListener(updateMaxSpinners);
    AdultSpinner.addChangeListener(validateTotal);
    StudentSpinner.addChangeListener(validateTotal);
    jSpinner2.addChangeListener(validateTotal);
    
    // Define table columns
    String[] columnName = {"Showtime ID","Movie ID","Date","Time","Hall","Price"};
    SeatModel = new DefaultTableModel(columnName, 0);
    SeatTable.setModel(SeatModel);
    seatSorter = new TableRowSorter<>(SeatModel);
    SeatTable.setRowSorter(seatSorter);

    try {
        
        FileReader fr = new FileReader("showtime.txt");
        BufferedReader br = new BufferedReader(fr);
        String line;
//        br.readLine(); // skip header if your file has one

        while ((line = br.readLine()) != null) {
            String[] value = line.split(",");

            // Filter rows by MovieID
            if (value[1].equals(MovieID)) {
                // Add the full row (all 6 columns)
                SeatModel.addRow(value);
            }
        }
        
        br.close();
        fr.close(); 
} catch (Exception e) {
    logger.log(java.util.logging.Level.SEVERE, "Error loading showtimes", e);
}

    ChangeListener filterListener = evt -> applyDateFilter();
    DateSpinner.addChangeListener(filterListener);
    MonthSpinner.addChangeListener(filterListener);
    applyDateFilter();
}

private void applyDateFilter() {
    int selectedDate = (int) DateSpinner.getValue();
    int selectedMonth = (int) MonthSpinner.getValue();
    
    java.time.LocalDate today = java.time.LocalDate.now();
    seatSorter.setRowFilter(new RowFilter<DefaultTableModel, Integer>() {
        @Override
        public boolean include(Entry<? extends DefaultTableModel, ? extends Integer> entry) {
            String dateStr = entry.getStringValue(2);

            try {
                String[] parts = dateStr.split("/");
                int day = Integer.parseInt(parts[0]);
                int month = Integer.parseInt(parts[1]);
                int year = Integer.parseInt(parts[2]);
                java.time.LocalDate showDate = java.time.LocalDate.of(year, month, day);
                if (showDate.isBefore(today)) {
                        return false; 
                }
                boolean matchesDate = selectedDate == 0 || day == selectedDate;
                boolean matchesMonth = selectedMonth == 0 || month == selectedMonth;
                return matchesDate && matchesMonth;
            } catch (Exception e) {
                return false;
            }
        }
    });
}

private void validateTicketTotal() {
    int totalSeats = (int) SeatSpinner.getValue();
    int adultCount = (int) AdultSpinner.getValue();
    int studentCount = (int) StudentSpinner.getValue();
    int seniorCount = (int) jSpinner2.getValue();
    int combinedTotal = adultCount + studentCount + seniorCount;
    
    if (combinedTotal > totalSeats) {
        // Determine which spinner changed and revert it
        if (adultCount != lastAdultCount) {
            AdultSpinner.setValue(lastAdultCount);
            return;
        }
        if (studentCount != lastStudentCount) {
            StudentSpinner.setValue(lastStudentCount);
            return;
        }
        if (seniorCount != lastSeniorCount) {
            jSpinner2.setValue(lastSeniorCount);
            return;
        }
    }
    
    // Update last known values
    lastAdultCount = adultCount;
    lastStudentCount = studentCount;
    lastSeniorCount = seniorCount;
}



//    private MovieShowtimes(String default_Movie) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }

      

    
//    private void LoadShowtimes(String MovieID){
//    
//    try{
//       FileReader fr = new FileReader();
//       BufferedReader br = new BufferedReader(fr);
//       
//    }catch(Exception e){ 
//    }
//    }   
//    }     
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jProgressBar1 = new javax.swing.JProgressBar();
        SeatSpinner = new javax.swing.JSpinner();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        SeatTable = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        BackBtn = new javax.swing.JButton();
        BookBtn = new javax.swing.JButton();
        MovieLabel = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        DateSpinner = new javax.swing.JSpinner();
        MonthSpinner = new javax.swing.JSpinner();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        StudentSpinner = new javax.swing.JSpinner();
        jSpinner2 = new javax.swing.JSpinner();
        AdultSpinner = new javax.swing.JSpinner();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        SeniorSpinner = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Corbel", 0, 36)); // NOI18N
        jLabel1.setText("Select Showtime");

        jLabel2.setFont(new java.awt.Font("Corbel", 0, 18)); // NOI18N
        jLabel2.setText("Number Of Seats:");

        SeatTable.setModel(SeatModel);
        jScrollPane1.setViewportView(SeatTable);

        jLabel3.setFont(new java.awt.Font("Corbel", 0, 18)); // NOI18N
        jLabel3.setText("Selected Movie:");

        BackBtn.setText("Back");
        BackBtn.addActionListener(this::BackBtnActionPerformed);

        BookBtn.setText("Book");
        BookBtn.addActionListener(this::BookBtnActionPerformed);

        jLabel4.setFont(new java.awt.Font("Corbel", 0, 18)); // NOI18N
        jLabel4.setText("Date Filter:");

        jLabel5.setText("Date");

        jLabel6.setText("Month");

        jLabel7.setFont(new java.awt.Font("Corbel", 0, 18)); // NOI18N
        jLabel7.setText("Adults");

        jLabel8.setFont(new java.awt.Font("Corbel", 0, 18)); // NOI18N
        jLabel8.setText("Students");

        SeniorSpinner.setFont(new java.awt.Font("Corbel", 0, 18)); // NOI18N
        SeniorSpinner.setText("Senior Citizen/OKU");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(105, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(135, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(335, 335, 335)
                .addComponent(BackBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BookBtn)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 469, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2))
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(MovieLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(SeatSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(186, 186, 186))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(AdultSpinner, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(DateSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(MonthSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(159, 159, 159)
                                        .addComponent(jSpinner2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(43, 43, 43))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(StudentSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel8))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(SeniorSpinner)
                                .addGap(53, 53, 53))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(MovieLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(jLabel2)
                            .addComponent(SeatSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(jLabel4)
                            .addComponent(DateSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(MonthSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(SeniorSpinner))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel7)
                        .addComponent(jLabel8))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel5))
                        .addGap(45, 45, 45)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(StudentSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSpinner2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(AdultSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BackBtn)
                    .addComponent(BookBtn))
                .addGap(18, 18, 18))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void BackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackBtnActionPerformed
        // TODO add your handling code here:
        MovieSelection ms = new MovieSelection(customer);
        ms.setVisible(true);
    
        this.dispose();
    
    }//GEN-LAST:event_BackBtnActionPerformed

    private void BookBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BookBtnActionPerformed
        // TODO add your handling code here: 
         int row = SeatTable.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row first!");
        return;
    }

    // Extract values from the selected row (matches your table columns)
    String showtimeID = SeatTable.getValueAt(row, 0).toString(); // Showtime ID
    String movieID    = SeatTable.getValueAt(row, 1).toString(); // Movie ID
    String date       = SeatTable.getValueAt(row, 2).toString(); // Date
    String time       = SeatTable.getValueAt(row, 3).toString(); // Time
    String hall       = SeatTable.getValueAt(row, 4).toString(); // Hall
    String price      = SeatTable.getValueAt(row, 5).toString(); // Base price per ticket

    // Get ticket counts from spinners
    int adultCount = (int) AdultSpinner.getValue();
    int studentCount = (int) StudentSpinner.getValue();
    int seniorCount = (int) jSpinner2.getValue();
    int totalTickets = adultCount + studentCount + seniorCount;

    // Validate that tickets are selected
    if (totalTickets == 0) {
        JOptionPane.showMessageDialog(this, "Please select at least one ticket type!");
        return;
    }

    selectedShowtime = null;
    for (Showtime s : Showtime.loadShowtimes()) {
        if (s.getShowtimeID().equals(showtimeID)) {
            selectedShowtime = s;
            break;
        }
    }

    // Safety check just in case the file was modified
    if (selectedShowtime == null) {
        JOptionPane.showMessageDialog(this, "Error: Could not load showtime details.", "System Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Calculate total price
    double basePrice = selectedShowtime.getPrice();
    double adultPrice = basePrice * adultCount;
    double studentPrice = studentCount * selectedShowtime.getStudentPrice();
    double seniorPrice = seniorCount * selectedShowtime.getOkuPrice();
    double totalPrice = adultPrice + studentPrice + seniorPrice;

    // Open MovieSeating page with all booking details
    String movieTitle = MovieLabel.getText();
    int totalSeats = (int) SeatSpinner.getValue();
    MovieSeating ms = new MovieSeating(movieID, movieTitle, customer, totalSeats, 
                                       showtimeID, totalPrice, adultCount, studentCount, seniorCount);
    ms.setVisible(true);
    this.dispose();

    }//GEN-LAST:event_BookBtnActionPerformed

    /**
     * @param args the command line arguments
     */
//    public static void main(String args[]) {
//        /* Set the Nimbus look and feel */
//        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
//        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
//         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
//         */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
//            logger.log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>
//    
//        /* Create and display the form */
//        java.awt.EventQueue.invokeLater(() -> new MovieShowtimes("Default Movie").setVisible(true));
//    }



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JSpinner AdultSpinner;
    private javax.swing.JButton BackBtn;
    private javax.swing.JButton BookBtn;
    private javax.swing.JSpinner DateSpinner;
    private javax.swing.JSpinner MonthSpinner;
    private javax.swing.JLabel MovieLabel;
    private javax.swing.JSpinner SeatSpinner;
    private javax.swing.JTable SeatTable;
    private javax.swing.JLabel SeniorSpinner;
    private javax.swing.JSpinner StudentSpinner;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JProgressBar jProgressBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner jSpinner2;
    // End of variables declaration//GEN-END:variables
}
