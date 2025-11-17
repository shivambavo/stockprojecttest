package App;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AppBuilder appBuilder = new AppBuilder();
            
            // Create the main window
            JFrame frame = new JFrame("Stock Application");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            
            // Add the card panel to the frame
            frame.add(appBuilder.cardPanel);
            
            // Display the frame
            frame.setVisible(true);
        });
    }
}