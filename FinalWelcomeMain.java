import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import javax.swing.*;

public class FinalWelcomeMain {
    JFrame frame = new JFrame("Welcome to WITCook");
    JLabel welcomeLabel1 = new JLabel("Welcome to", SwingConstants.CENTER);
    JLabel welcomeLabel2 = new JLabel("WITCook", SwingConstants.CENTER);
    JTextField ingredientField = new JTextField();
    JButton searchButton = new JButton("Search");
    JButton backButton = new JButton("Back to Login");
    JButton trendingButton = new JButton("Trending");
    JPanel recipePanel = new JPanel();
    JScrollPane scrollPane = new JScrollPane(recipePanel);

    FinalRecipe recipeObj;
    boolean isFullscreen = false;

    FinalWelcomeMain(String userID, String password) {
        // Initialize Recipe object to fetch recipe data
        recipeObj = new FinalRecipe();

        // Frame settings
        frame.setSize(1500, 1500);  // Default frame size (can be resized)
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(35, 31, 32)); // Dark background
        frame.setResizable(true);  // Allow resizing
        frame.setLocationRelativeTo(null);

        // Welcome Labels
        welcomeLabel1.setBounds(100, 50, 1300, 40);
        welcomeLabel1.setFont(new Font("Brush Script MT", Font.BOLD, 28)); 
        welcomeLabel1.setForeground(new Color(255, 203, 5)); // Wentworth gold

        welcomeLabel2.setBounds(100, 100, 1300, 50);
        welcomeLabel2.setFont(new Font("Impact", Font.BOLD, 38)); 
        welcomeLabel2.setForeground(new Color(255, 203, 5)); // Wentworth gold

        // Left and Right Golden Bars for Title
        JPanel leftBar = new JPanel();
        leftBar.setBackground(new Color(255, 203, 5)); 
        leftBar.setBounds(100, 90, 550, 60); 
        frame.add(leftBar);

        JPanel rightBar = new JPanel();
        rightBar.setBackground(new Color(255, 203, 5)); 
        rightBar.setBounds(850, 90, 550, 60); 
        frame.add(rightBar);

        // Ingredient Input Field
        ingredientField.setBounds(100, 180, 400, 30);
        ingredientField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        ingredientField.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        ingredientField.setBackground(new Color(50, 50, 50)); 
        ingredientField.setForeground(Color.WHITE);

        // Trending Button
        trendingButton.setBounds(1250, 180, 150, 30);
        styleButton(trendingButton, new Color(255, 203, 5)); 
        trendingButton.addActionListener(e -> displayRecipeButtons());

        // Search Button
        searchButton.setBounds(1250, 220, 150, 30);
        styleButton(searchButton, new Color(255, 203, 5)); 
        searchButton.addActionListener(e -> filterRecipesByIngredient());

        // Recipe Panel (Scrollable)
        recipePanel.setLayout(new GridLayout(0, 1, 10, 10)); 
        recipePanel.setBackground(new Color(35, 31, 32));
        recipePanel.setBorder(BorderFactory.createLineBorder(new Color(255, 203, 5), 3));  
        scrollPane.setBounds(100, 280, 1300, 600);  
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.WHITE));

        // Separator
        JSeparator separator1 = new JSeparator(SwingConstants.HORIZONTAL);
        separator1.setBounds(100, 250, 1300, 10);
        separator1.setForeground(new Color(255, 203, 5)); 

        // Vertical Separator
        JSeparator separator2 = new JSeparator(SwingConstants.VERTICAL);
        separator2.setBounds(510, 180, 10, 40); 
        separator2.setForeground(new Color(255, 203, 5));

        // Recipe Section Title
        JLabel recipeTitleLabel = new JLabel("Choose a Recipe", SwingConstants.CENTER);
        recipeTitleLabel.setFont(new Font("Impact", Font.BOLD, 24));
        recipeTitleLabel.setForeground(new Color(255, 203, 5)); 
        recipeTitleLabel.setBounds(100, 220, 1300, 30);

        // Back Button
        backButton.setBounds(650, 950, 200, 40);  
        styleButton(backButton, new Color(255, 203, 5)); 
        backButton.addActionListener(e -> {
            frame.dispose();
            new FinalLoginMain(new FinalIDandPass().getLoginInfo());
        });

        // Add components to the frame
        frame.add(welcomeLabel1);
        frame.add(welcomeLabel2);
        frame.add(ingredientField);
        frame.add(searchButton);
        frame.add(trendingButton);
        frame.add(scrollPane);
        frame.add(backButton);
        frame.add(separator1);
        frame.add(separator2);
        frame.add(recipeTitleLabel);
        frame.setVisible(true);

        // Add KeyListener to toggle fullscreen on F11 key press
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_F11) {
                    toggleFullscreen();
                }
            }
        });
        frame.setFocusable(true);  // Make sure the frame is focusable to listen for key events
    }

    // Button Styling Method
    private void styleButton(JButton button, Color bgColor) {
        button.setBackground(bgColor);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
    }

    // Toggle fullscreen mode
    private void toggleFullscreen() {
        if (isFullscreen) {
            // Restore windowed mode
            frame.setExtendedState(JFrame.NORMAL);
            frame.setSize(1200, 800);  // Default window size
            frame.setLocationRelativeTo(null); // Center window
        } else {
            // Switch to fullscreen mode
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frame.setUndecorated(true); // Remove title bar
            frame.setResizable(false);  // Disable resizing in fullscreen
        }
        isFullscreen = !isFullscreen;
    }

    // Filter recipes based on ingredient search
    private void filterRecipesByIngredient() {
        String ingredient = ingredientField.getText().trim().toLowerCase();
        if (!ingredient.isEmpty()) {
            HashMap<String, FinalRecipe.RecipeData> filteredRecipes = recipeObj.getRecipesByIngredient(ingredient);
            displayFilteredRecipes(filteredRecipes);
        } else {
            displayRecipeButtons();
        }
    }

    // Display filtered recipes based on ingredient search
    private void displayFilteredRecipes(HashMap<String, FinalRecipe.RecipeData> filteredRecipes) {
        recipePanel.removeAll();
        for (String recipeName : filteredRecipes.keySet()) {
            JButton recipeButton = new JButton(recipeName);
            styleButton(recipeButton, new Color(255, 203, 5)); 
            recipeButton.addActionListener(new RecipeButtonListener(recipeName, filteredRecipes.get(recipeName)));
            recipePanel.add(recipeButton);
        }
        recipePanel.revalidate();
        recipePanel.repaint();
    }

    // Display Recipe Buttons from Recipe class
    private void displayRecipeButtons() {
        HashMap<String, FinalRecipe.RecipeData> allRecipes = recipeObj.getRecipes();
        recipePanel.removeAll();

        for (String recipeName : allRecipes.keySet()) {
            JButton recipeButton = new JButton(recipeName);
            styleButton(recipeButton, new Color(255, 203, 5)); 
            recipeButton.addActionListener(new RecipeButtonListener(recipeName, allRecipes.get(recipeName)));
            recipePanel.add(recipeButton);
        }
        recipePanel.revalidate();
        recipePanel.repaint();
    }

    // RecipeButtonListener - Nested class to handle clicking a recipe button
    private class RecipeButtonListener implements ActionListener {
        String recipeName;
        FinalRecipe.RecipeData recipeData;

        RecipeButtonListener(String recipeName, FinalRecipe.RecipeData recipeData) {
            this.recipeName = recipeName;
            this.recipeData = recipeData;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String instructions = recipeData.instructions;
            String ovenDetails = "Oven Preheat: " + recipeData.ovenPreheatTemp + "°F\n" +
                                 "Oven Cook Time: " + recipeData.ovenCookTime + " minutes";
            String costDetails = String.format("Cost: $%.2f", recipeData.cost);  
            String fullRecipe = instructions + "\n\n" + ovenDetails + "\n\n" + costDetails;

            JFrame recipeFrame = new JFrame(recipeName);

            recipeFrame.setSize(600, 700);
            recipeFrame.setResizable(false);
            recipeFrame.setLocationRelativeTo(null);

            JPanel panel = new JPanel();
            panel.setLayout(new BorderLayout(10, 10));  
            panel.setBackground(new Color(35, 31, 32));

            JLabel titleLabel = new JLabel(recipeName, SwingConstants.CENTER);
            titleLabel.setFont(new Font("Impact", Font.BOLD, 28));
            titleLabel.setForeground(new Color(255, 203, 5));  
            panel.add(titleLabel, BorderLayout.NORTH);

            JTextArea recipeText = new JTextArea(fullRecipe);
            recipeText.setFont(new Font("SansSerif", Font.PLAIN, 14));
            recipeText.setEditable(false);
            recipeText.setBackground(new Color(50, 50, 50));
            recipeText.setForeground(Color.WHITE);
            recipeText.setBorder(BorderFactory.createLineBorder(Color.WHITE));

            JScrollPane scrollPane = new JScrollPane(recipeText);
            scrollPane.setBorder(BorderFactory.createLineBorder(new Color(255, 203, 5), 2));  
            panel.add(scrollPane, BorderLayout.CENTER);

            JButton closeButton = new JButton("Close");
            styleButton(closeButton, new Color(255, 203, 5)); 
            closeButton.addActionListener(e1 -> recipeFrame.dispose());

            JPanel bottomPanel = new JPanel();
            bottomPanel.setBackground(new Color(35, 31, 32));
            bottomPanel.add(closeButton);
            panel.add(bottomPanel, BorderLayout.SOUTH);

            recipeFrame.add(panel);
            recipeFrame.setVisible(true);
        }
    }
}