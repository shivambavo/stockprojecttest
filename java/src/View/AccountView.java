package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AccountView extends JPanel {
    private final JList<String> watchlistDisplay;
    private final DefaultListModel<String> watchlistModel;
    private JButton backButton;
    private ActionListener backListener;

    public AccountView() {
        this.setLayout(new BorderLayout());
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Top panel with back button
        JPanel topPanel = new JPanel(new BorderLayout());
        backButton = new JButton("← Back");
        backButton.addActionListener(e -> {
            if (backListener != null) {
                backListener.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "back"));
            }
        });
        topPanel.add(backButton, BorderLayout.WEST);
        this.add(topPanel, BorderLayout.NORTH);

        // Watchlist panel
        JPanel watchlistPanel = new JPanel(new BorderLayout());
        watchlistPanel.setBorder(BorderFactory.createTitledBorder("My Watchlist"));
        
        watchlistModel = new DefaultListModel<>();
        watchlistDisplay = new JList<>(watchlistModel);
        watchlistDisplay.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(watchlistDisplay);
        watchlistPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Add remove button
        JButton removeButton = new JButton("Remove Selected");
        removeButton.addActionListener(e -> {
            int selectedIndex = watchlistDisplay.getSelectedIndex();
            if (selectedIndex != -1) {
                watchlistModel.remove(selectedIndex);
            }
        });
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(removeButton);
        watchlistPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        this.add(watchlistPanel, BorderLayout.CENTER);
    }
    
    public void setBackListener(ActionListener listener) {
        this.backListener = listener;
    }
    
    public void addToWatchlist(String symbol) {
        if (!watchlistModel.contains(symbol)) {
            watchlistModel.addElement(symbol);
        }
    }
    
    public void removeFromWatchlist(String symbol) {
        watchlistModel.removeElement(symbol);
    }
    
    public DefaultListModel<String> getWatchlistModel() {
        return watchlistModel;
    }
}
