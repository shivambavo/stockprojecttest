package App;

import DataAccess.FileUserDataAccessObject;
import Entity.UserFactory;
import InterfaceAdaptor.ViewManagerModel;
import InterfaceAdaptor.logged_in.ChangePasswordController;
import InterfaceAdaptor.logged_in.ChangePasswordPresenter;
import InterfaceAdaptor.logged_in.LoggedInViewModel;
import InterfaceAdaptor.login.LoginController;
import InterfaceAdaptor.login.LoginPresenter;
import InterfaceAdaptor.login.LoginViewModel;
import InterfaceAdaptor.logout.LogoutController;
import InterfaceAdaptor.logout.LogoutPresenter;
import InterfaceAdaptor.signup.SignupController;
import InterfaceAdaptor.signup.SignupPresenter;
import InterfaceAdaptor.signup.SignupViewModel;
import Usecase.change_password.ChangePasswordInputBoundary;
import Usecase.change_password.ChangePasswordInteractor;
import Usecase.change_password.ChangePasswordOutputBoundary;
import Usecase.login.LoginInputBoundary;
import Usecase.login.LoginInteractor;
import Usecase.login.LoginOutputBoundary;
import Usecase.logout.LogoutInputBoundary;
import Usecase.logout.LogoutInteractor;
import Usecase.logout.LogoutOutputBoundary;
import Usecase.signup.SignupInputBoundary;
import Usecase.signup.SignupInteractor;
import Usecase.signup.SignupOutputBoundary;
import View.LoggedInView;
import View.LoginView;
import View.SignupView;
import View.ViewManager;

import javax.swing.*;
import java.awt.*;

public class AppBuilder {
    public final JPanel cardPanel = new JPanel();
    private final CardLayout cardLayout = new CardLayout();
    final UserFactory userFactory = new UserFactory();
    final ViewManagerModel viewManagerModel = new ViewManagerModel();
    
    public AppBuilder() {
        // Initialize cardPanel with CardLayout
        cardPanel.setLayout(cardLayout);
        
        // Create ViewModels
        final LoginViewModel loginViewModel = new LoginViewModel();
        final LoggedInViewModel loggedInViewModel = new LoggedInViewModel();
        final SignupViewModel signupViewModel = new SignupViewModel();
        
        // Create Views
        final LoginView loginView = new LoginView(loginViewModel);
        final LoggedInView loggedInView = new LoggedInView(loggedInViewModel);
        final SignupView signupView = new SignupView(signupViewModel);
        final View.DashboardView dashboardView = new View.DashboardView();
        final View.AccountView accountView = new View.AccountView();
        final View.StockListView stockListView = new View.StockListView();
        final View.StockDetailsView stockDetailsView = new View.StockDetailsView();
        
        // Add views to card panel
        cardPanel.add(loginView, loginViewModel.getViewName());
        cardPanel.add(loggedInView, loggedInViewModel.getViewName());
        cardPanel.add(signupView, signupViewModel.getViewName());
        cardPanel.add(dashboardView, dashboardView.getViewName());
        cardPanel.add(accountView, "account");
        cardPanel.add(stockListView, stockListView.getViewName());
        cardPanel.add(stockDetailsView, stockDetailsView.getViewName());
        
        // Create ViewManager
        ViewManager viewManager = new ViewManager(cardPanel, cardLayout, viewManagerModel);
        
        // Create Data Access Objects
        final FileUserDataAccessObject userDataAccessObject = new FileUserDataAccessObject("users.csv", userFactory);
        final DataAccess.FinnhubStockDataAccessObject stockDataAccessObject = new DataAccess.FinnhubStockDataAccessObject();
        
        // Create Login Use Case
        final LoginOutputBoundary loginPresenter = new LoginPresenter(viewManagerModel, loggedInViewModel, loginViewModel);
        final LoginInputBoundary loginInteractor = new LoginInteractor(userDataAccessObject, loginPresenter);
        final LoginController loginController = new LoginController(loginInteractor);
        loginView.setLoginController(loginController);
        
        // Create Signup Use Case (before setting on login view)
        final SignupOutputBoundary signupPresenter = new SignupPresenter(viewManagerModel, signupViewModel, loginViewModel);
        final SignupInputBoundary signupInteractor = new SignupInteractor(userDataAccessObject, signupPresenter, userFactory);
        final SignupController signupController = new SignupController(signupInteractor);
        signupView.setSignupController(signupController);
        loginView.setSignupController(signupController);
        
        // Create Logout Use Case
        final LogoutOutputBoundary logoutPresenter = new LogoutPresenter(viewManagerModel, loggedInViewModel, loginViewModel);
        final LogoutInputBoundary logoutInteractor = new LogoutInteractor(userDataAccessObject, logoutPresenter);
        final LogoutController logoutController = new LogoutController(logoutInteractor);
        loggedInView.setLogoutController(logoutController);
        
        // Create Change Password Use Case
        final ChangePasswordOutputBoundary changePasswordPresenter = new ChangePasswordPresenter(viewManagerModel, loggedInViewModel);
        final ChangePasswordInputBoundary changePasswordInteractor = new ChangePasswordInteractor(userDataAccessObject, changePasswordPresenter, userFactory);
        final ChangePasswordController changePasswordController = new ChangePasswordController(changePasswordInteractor);
        loggedInView.setChangePasswordController(changePasswordController);
        
        // Setup Dashboard listeners
        dashboardView.setMarketStatus("📈 Market Open");
        
        // Setup account view listeners
        accountView.setBackListener(evt -> {
            viewManagerModel.setState(dashboardView.getViewName());
            viewManagerModel.firePropertyChange();
        });
        
        // Setup dashboard navigation
        dashboardView.setNewsListener(evt -> 
            JOptionPane.showMessageDialog(dashboardView, "News feature coming soon!")
        );
        
        dashboardView.setFilterSearchListener(evt -> 
            JOptionPane.showMessageDialog(dashboardView, "Filter Search feature coming soon!")
        );
        
        dashboardView.setHistoryListener(evt -> 
            JOptionPane.showMessageDialog(dashboardView, "History feature coming soon!")
        );
        
        dashboardView.setAccountListener(evt -> {
            viewManagerModel.setState("account");
            viewManagerModel.firePropertyChange();
        });
        
        // Setup search functionality
        dashboardView.setSearchListener(evt -> {
            String query = dashboardView.getSearchQuery().trim();
            if (query.isEmpty()) {
                dashboardView.setStockInfo("Please enter a stock symbol to search.");
                dashboardView.setAddToWatchlistEnabled(false);
                return;
            }
            
            // Show loading message
            dashboardView.setStockInfo("Searching for " + query + "...");
            dashboardView.setAddToWatchlistEnabled(false);
            
            // Run the search in a separate thread to keep the UI responsive
            new Thread(() -> {
                try {
                    String symbol = query.toUpperCase().split(" ")[0];
                    
                    // Get stock quote
                    DataAccess.FinnhubStockDataAccessObject.StockQuote quote = stockDataAccessObject.getQuote(symbol);
                    
                    // Get company profile for additional info
                    DataAccess.FinnhubStockDataAccessObject.CompanyProfile profile = stockDataAccessObject.getCompanyProfile(symbol);
                    
                    // Update UI on the Event Dispatch Thread
                    SwingUtilities.invokeLater(() -> {
                        if (quote != null) {
                            String stockInfo = String.format(
                                "%s - %s\n" +
                                "Industry: %s\n" +
                                "\n" +
                                "Current Price: $%.2f\n" +
                                "Change: $%.2f (%.2f%%)\n" +
                                "\n" +
                                "Day's High: $%.2f\n" +
                                "Day's Low: $%.2f\n" +
                                "Open: $%.2f\n" +
                                "Previous Close: $%.2f\n" +
                                "\n" +
                                "%s",
                                symbol,
                                profile != null ? profile.name : "N/A",
                                profile != null ? profile.industry : "N/A",
                                quote.price,
                                quote.change,
                                quote.percentChange,
                                quote.high,
                                quote.low,
                                quote.open,
                                quote.close,
                                profile != null && !profile.description.isEmpty() ? 
                                    (profile.description.length() > 200 ? 
                                     profile.description.substring(0, 200) + "..." : 
                                     profile.description) : 
                                    "No description available"
                            );
                            dashboardView.setStockInfo(stockInfo);
                            dashboardView.setAddToWatchlistEnabled(true);
                        } else {
                            dashboardView.setStockInfo("❌ Could not find stock symbol: " + symbol + 
                                "\n\nPlease check the symbol and try again.");
                            dashboardView.setAddToWatchlistEnabled(false);
                        }
                    });
                } catch (Exception e) {
                    // Handle any errors that occur during the search
                    SwingUtilities.invokeLater(() -> {
                        dashboardView.setStockInfo("❌ Error fetching stock data. Please check your internet connection and try again.");
                        dashboardView.setAddToWatchlistEnabled(false);
                        e.printStackTrace();
                    });
                }
            }).start();
        });
        
        // Setup add to watchlist functionality
        dashboardView.setAddToWatchlistListener(evt -> {
            String symbol = dashboardView.getSearchQuery().trim().toUpperCase().split(" ")[0];
            if (!symbol.isEmpty()) {
                accountView.addToWatchlist(symbol);
                JOptionPane.showMessageDialog(dashboardView, symbol + " added to watchlist!");
            }
        });
        
        // Setup Stock List listeners
        stockListView.setStockSelectListener(evt -> {
            String symbol = evt.getActionCommand();
            DataAccess.FinnhubStockDataAccessObject.StockQuote quote = stockDataAccessObject.getQuote(symbol);
            String news = stockDataAccessObject.getCompanyNews(symbol);
            
            if (quote != null) {
                stockDetailsView.setStockData(
                    quote.symbol,
                    String.format("%.2f", quote.price),
                    String.format("%.2f", quote.change),
                    String.format("%.2f", quote.percentChange),
                    String.format("%.2f", quote.high),
                    String.format("%.2f", quote.low),
                    String.format("%.2f", quote.open),
                    String.format("%.2f", quote.close)
                );
            } else {
                stockDetailsView.setStockData(symbol, "N/A", "N/A", "N/A", "N/A", "N/A", "N/A", "N/A");
            }
            stockDetailsView.setNews(news);
            viewManagerModel.setState(stockDetailsView.getViewName());
            viewManagerModel.firePropertyChange();
        });
        stockListView.setBackListener(evt -> {
            viewManagerModel.setState(dashboardView.getViewName());
            viewManagerModel.firePropertyChange();
        });
        stockListView.setLogoutListener(evt -> {
            logoutController.execute();
        });
        
        // Setup Stock Details listeners
        stockDetailsView.setBackListener(evt -> {
            viewManagerModel.setState(stockListView.getViewName());
            viewManagerModel.firePropertyChange();
        });
        stockDetailsView.setDashboardListener(evt -> {
            viewManagerModel.setState(dashboardView.getViewName());
            viewManagerModel.firePropertyChange();
        });
        stockDetailsView.setLogoutListener(evt -> {
            logoutController.execute();
        });
        
        // Set initial view
        viewManagerModel.setState(loginViewModel.getViewName());
        viewManagerModel.firePropertyChange();
    }
}