/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package finallll;

import javax.swing.UIManager;

/**
 *
 * @author User
 */
public class FINALLLL {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        try {
            UIManager.put("control", new java.awt.Color(46, 52, 64));               // Deep blue-grey background
            UIManager.put("text", new java.awt.Color(216, 222, 233));               // Soft ice-white text
            UIManager.put("nimbusBase", new java.awt.Color(67, 76, 94));            // Borders and scrollbars
            UIManager.put("nimbusLightBackground", new java.awt.Color(59, 66, 82)); // Text field backgrounds
            UIManager.put("nimbusSelectionBackground", new java.awt.Color(136, 192, 208)); // Frost blue selection
            UIManager.put("nimbusDisabledText", new java.awt.Color(38,43,53));   // Muted disabled text
            
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.put("nimbusBase", new java.awt.Color(12,30,60));
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
        }
        Login login = new Login();
        login.setVisible(true);
    }
    
}
