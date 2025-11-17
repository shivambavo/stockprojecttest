package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

/**
 * The Dashboard View for displaying stocks and watchlist.
 */
public class DashboardView extends JPanel implements ActionListener, PropertyChangeListener {

    private final String viewName = "dashboard";
    private final JButton newsButton = new JButton("📰 News");
    private final JButton filterSearchButton = new JButton("🔍 Filter Search");
    private final JButton historyButton = new JButton("📊 History");
    private final JLabel marketStatusLabel = new JLabel("📈 Market Open");
    private final JButton accountButton = new JButton("👤 Account");
    
    private final JTextField searchField = new JTextField(25);
    private final JButton searchButton = new JButton("Search");
    private final JTextArea stockInfoArea = new JTextArea(10, 30);
    private final JButton addToWatchlistButton = new JButton("Add to Watchlist");
    
    private ActionListener newsListener;
    private ActionListener filterSearchListener;
    private ActionListener historyListener;
    private ActionListener accountListener;
    private ActionListener searchListener;
    private ActionListener addToWatchlistListener;
    private ActionListener logoutListener;

    public DashboardView() {
        this.setLayout(new BorderLayout());
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Top toolbar panel
        JPanel toolbarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        toolbarPanel.setBackground(new Color(240, 240, 240));
        
        newsButton.setPreferredSize(new Dimension(120, 35));
        newsButton.addActionListener(this);
        toolbarPanel.add(newsButton);
        
        filterSearchButton.setPreferredSize(new Dimension(150, 35));
        filterSearchButton.addActionListener(this);
        toolbarPanel.add(filterSearchButton);
        
        historyButton.setPreferredSize(new Dimension(120, 35));
        historyButton.addActionListener(this);
        toolbarPanel.add(historyButton);
        
        marketStatusLabel.setFont(new Font("Arial", Font.BOLD, 12));
        marketStatusLabel.setPreferredSize(new Dimension(150, 35));
        toolbarPanel.add(marketStatusLabel);
        
        // Add glue to push account button to the right
        toolbarPanel.add(Box.createHorizontalGlue());
        
        accountButton.setPreferredSize(new Dimension(120, 35));
        accountButton.addActionListener(this);
        toolbarPanel.add(accountButton);
        
        this.add(toolbarPanel, BorderLayout.NORTH);
        
        // Center panel with search and stock info
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.add(new JLabel("Search Stock:"));
        searchField.setPreferredSize(new Dimension(250, 35));
        searchPanel.add(searchField);
        
        searchButton.setPreferredSize(new Dimension(100, 35));
        searchButton.addActionListener(this);
        searchPanel.add(searchButton);
        
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        
        // Stock info panel
        JPanel stockInfoPanel = new JPanel(new BorderLayout());
        stockInfoPanel.setBorder(BorderFactory.createTitledBorder("Stock Information"));
        
        stockInfoArea.setEditable(false);
        stockInfoArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(stockInfoArea);
        stockInfoPanel.add(scrollPane, BorderLayout.CENTER);
        
        addToWatchlistButton.setEnabled(false);
        addToWatchlistButton.addActionListener(this);
        stockInfoPanel.add(addToWatchlistButton, BorderLayout.SOUTH);
        
        centerPanel.add(stockInfoPanel, BorderLayout.CENTER);
        this.add(centerPanel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        if (evt.getSource().equals(newsButton)) {
            if (newsListener != null) {
                newsListener.actionPerformed(evt);
            }
        } else if (evt.getSource().equals(filterSearchButton)) {
            if (filterSearchListener != null) {
                filterSearchListener.actionPerformed(evt);
            }
        } else if (evt.getSource().equals(historyButton)) {
            if (historyListener != null) {
                historyListener.actionPerformed(evt);
            }
        } else if (evt.getSource().equals(accountButton)) {
            if (accountListener != null) {
                accountListener.actionPerformed(evt);
            }
        } else if (evt.getSource().equals(searchButton)) {
            if (searchListener != null) {
                searchListener.actionPerformed(evt);
            } else {
                System.out.println("Search listener is null");
            }
        } else if (evt.getSource().equals(addToWatchlistButton)) {
            if (addToWatchlistListener != null) {
                addToWatchlistListener.actionPerformed(evt);
            }
        }
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        // Handle property changes from view model
    }

    public String getViewName() {
        return viewName;
    }

    public void setNewsListener(ActionListener listener) {
        this.newsListener = listener;
    }

    public void setFilterSearchListener(ActionListener listener) {
        this.filterSearchListener = listener;
    }

    public void setHistoryListener(ActionListener listener) {
        this.historyListener = listener;
    }

    public void setAccountListener(ActionListener listener) {
        this.accountListener = listener;
    }

    public void setSearchListener(ActionListener listener) {
        this.searchListener = listener;
    }

    public void setAddToWatchlistListener(ActionListener listener) {
        this.addToWatchlistListener = listener;
    }

    public void setLogoutListener(ActionListener listener) {
        this.logoutListener = listener;
    }

    public String getSearchQuery() {
        return searchField.getText();
    }

    public void clearSearchField() {
        searchField.setText("");
    }

    public void setStockInfo(String info) {
        stockInfoArea.setText(info);
        addToWatchlistButton.setEnabled(info != null && !info.isEmpty() && !info.startsWith("Stock not found"));
    }
    
    public void setAddToWatchlistEnabled(boolean enabled) {
        addToWatchlistButton.setEnabled(enabled);
    }

    public void setMarketStatus(String status) {
        marketStatusLabel.setText(status);
    }
}
