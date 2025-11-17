package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

/**
 * View for displaying detailed stock information.
 */
public class StockDetailsView extends JPanel implements ActionListener, PropertyChangeListener {

    private final String viewName = "stock_details";
    private final JLabel symbolLabel = new JLabel("Symbol: N/A");
    private final JLabel priceLabel = new JLabel("Price: N/A");
    private final JLabel changeLabel = new JLabel("Change: N/A");
    private final JLabel percentChangeLabel = new JLabel("% Change: N/A");
    private final JLabel highLabel = new JLabel("High: N/A");
    private final JLabel lowLabel = new JLabel("Low: N/A");
    private final JLabel openLabel = new JLabel("Open: N/A");
    private final JLabel closeLabel = new JLabel("Close: N/A");
    private final JTextArea newsArea = new JTextArea(15, 50);
    private final JButton backButton = new JButton("Back to Stocks");
    private final JButton dashboardButton = new JButton("Dashboard");
    private final JButton logoutButton = new JButton("Logout");
    
    private ActionListener backListener;
    private ActionListener dashboardListener;
    private ActionListener logoutListener;

    public StockDetailsView() {
        this.setLayout(new BorderLayout());
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Top panel with buttons
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        backButton.addActionListener(this);
        topPanel.add(backButton);
        dashboardButton.addActionListener(this);
        topPanel.add(dashboardButton);
        logoutButton.addActionListener(this);
        topPanel.add(logoutButton);
        this.add(topPanel, BorderLayout.NORTH);
        
        // Center panel with stock details
        JPanel centerPanel = new JPanel(new BorderLayout());
        
        // Stock info panel
        JPanel infoPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Stock Information"));
        
        symbolLabel.setFont(new Font("Arial", Font.BOLD, 16));
        priceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        changeLabel.setFont(new Font("Arial", Font.BOLD, 14));
        percentChangeLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        infoPanel.add(symbolLabel);
        infoPanel.add(priceLabel);
        infoPanel.add(changeLabel);
        infoPanel.add(percentChangeLabel);
        infoPanel.add(highLabel);
        infoPanel.add(lowLabel);
        infoPanel.add(openLabel);
        infoPanel.add(closeLabel);
        
        centerPanel.add(infoPanel, BorderLayout.NORTH);
        
        // News panel
        JPanel newsPanel = new JPanel(new BorderLayout());
        newsPanel.setBorder(BorderFactory.createTitledBorder("Company News"));
        newsArea.setEditable(false);
        newsArea.setLineWrap(true);
        newsArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(newsArea);
        newsPanel.add(scrollPane, BorderLayout.CENTER);
        
        centerPanel.add(newsPanel, BorderLayout.CENTER);
        
        this.add(centerPanel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        if (evt.getSource().equals(backButton)) {
            if (backListener != null) {
                backListener.actionPerformed(evt);
            }
        } else if (evt.getSource().equals(dashboardButton)) {
            if (dashboardListener != null) {
                dashboardListener.actionPerformed(evt);
            }
        } else if (evt.getSource().equals(logoutButton)) {
            if (logoutListener != null) {
                logoutListener.actionPerformed(evt);
            }
        }
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        // Handle property changes
    }

    public String getViewName() {
        return viewName;
    }

    public void setStockData(String symbol, String price, String change, String percentChange, 
                            String high, String low, String open, String close) {
        symbolLabel.setText("Symbol: " + symbol);
        priceLabel.setText("Price: $" + price);
        changeLabel.setText("Change: $" + change);
        percentChangeLabel.setText("% Change: " + percentChange + "%");
        highLabel.setText("High: $" + high);
        lowLabel.setText("Low: $" + low);
        openLabel.setText("Open: $" + open);
        closeLabel.setText("Close: $" + close);
    }

    public void setNews(String news) {
        newsArea.setText(news);
    }

    public void setBackListener(ActionListener listener) {
        this.backListener = listener;
    }

    public void setDashboardListener(ActionListener listener) {
        this.dashboardListener = listener;
    }

    public void setLogoutListener(ActionListener listener) {
        this.logoutListener = listener;
    }
}
