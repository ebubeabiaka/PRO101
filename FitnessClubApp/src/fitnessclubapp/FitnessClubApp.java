/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fitnessclubapp;

import javax.swing.SwingUtilities;

// Starting point of the program: it just opens the main window.
public class FitnessClubApp {

    public static void main(String[] args) {
        // Swing windows should be created on the "event thread"
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}