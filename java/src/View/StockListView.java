package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

/**
 * View for displaying a list of stocks as buttons.
 */
public class StockListView extends JPanel implements ActionListener, PropertyChangeListener {

    private final String viewName = "stock_list";
    private final JPanel stockButtonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
    private final JButton backButton = new JButton("Back to Dashboard");
    private final JButton logoutButton = new JButton("Logout");
    private final JLabel titleLabel = new JLabel("Popular Stocks");
    
    private ActionListener stockSelectListener;
    private ActionListener backListener;
    private ActionListener logoutListener;

    public StockListView() {
        this.setLayout(new BorderLayout());
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        topPanel.add(titleLabel, BorderLayout.WEST);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        backButton.addActionListener(this);
        buttonPanel.add(backButton);
        logoutButton.addActionListener(this);
        buttonPanel.add(logoutButton);
        topPanel.add(buttonPanel, BorderLayout.EAST);
        
        this.add(topPanel, BorderLayout.NORTH);
        
        // Scroll pane for stock buttons
        JScrollPane scrollPane = new JScrollPane(stockButtonsPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        this.add(scrollPane, BorderLayout.CENTER);
        
        // Add some popular stocks
        addStockButton("AAPL");
        addStockButton("GOOGL");
        addStockButton("MSFT");
        addStockButton("AMZN");
        addStockButton("TSLA");
        addStockButton("META");
        addStockButton("NVDA");
        addStockButton("AMD");
        addStockButton("NFLX");
        addStockButton("INTC");
    }

    private void addStockButton(String symbol) {
        JButton button = new JButton(symbol);
        button.setPreferredSize(new Dimension(100, 50));
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.addActionListener(evt -> {
            if (stockSelectListener != null) {
                stockSelectListener.actionPerformed(new ActionEvent(button, ActionEvent.ACTION_PERFORMED, symbol));
            }
        });
        stockButtonsPanel.add(button);
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        if (evt.getSource().equals(backButton)) {
            if (backListener != null) {
                backListener.actionPerformed(evt);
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

    public void setStockSelectListener(ActionListener listener) {
        this.stockSelectListener = listener;
    }

    public void setBackListener(ActionListener listener) {
        this.backListener = listener;
    }

    public void setLogoutListener(ActionListener listener) {
        this.logoutListener = listener;
    }
}
