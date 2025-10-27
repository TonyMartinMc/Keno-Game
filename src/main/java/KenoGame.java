import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class KenoGame extends Application {
    
    // Game logic
    private GameLogic gameLogic;
    
    // Scenes
    private Scene welcomeScene;
    private Scene gameScene;
    
    // Stage
    private Stage primaryStage;
    
    // Game screen components
    private GridPane betCardGrid;
    private Map<Integer, Button> numberButtons;
    private Label statusLabel;
    private Label totalWinningsLabel;
    private Label drawingInfoLabel;
    private TextArea resultsArea;
    private Button startDrawingButton;
    private Button continueButton;
    private Button newGameButton;
    private RadioButton spot1Radio, spot4Radio, spot8Radio, spot10Radio;
    private RadioButton draw1Radio, draw2Radio, draw3Radio, draw4Radio;
    private Button quickPickButton;
    private VBox drawnNumbersDisplay;
    
    // State tracking
    private boolean isDrawingInProgress;
    private boolean hasSelectedSpots;
    private int currentTheme = 0; // 0 = default, 1 = alternate
    
    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        gameLogic = new GameLogic();
        numberButtons = new HashMap<>();
        isDrawingInProgress = false;
        hasSelectedSpots = false;
        
        // Create scenes
        welcomeScene = createWelcomeScene();
        gameScene = createGameScene();
        
        // Set up stage
        primaryStage.setTitle("Keno Game");
        primaryStage.setScene(welcomeScene);
        primaryStage.setWidth(1000);
        primaryStage.setHeight(800);
        primaryStage.show();
    }
    
    /**
     * Create the welcome screen
     */
    private Scene createWelcomeScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #0f2027, #203a43, #2c5364);");
        
        // Menu bar
        HBox menuBar = createWelcomeMenuBar();
        root.setTop(menuBar);
        
        // Center content
        VBox centerBox = new VBox(40);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(80));
        
        // Animated title - each letter hovers independently
        HBox titleBox = createAnimatedTitle();
        
        // Subtitle with fade-in animation
        Text subtitle = new Text("The Ultimate Casino Experience");
        subtitle.setFont(Font.font("Arial", FontWeight.NORMAL, 26));
        subtitle.setFill(Color.web("#ecf0f1"));
        subtitle.setOpacity(0);
        
        // Fade in subtitle
        FadeTransition subtitleFade = new FadeTransition(Duration.millis(2000), subtitle);
        subtitleFade.setFromValue(0);
        subtitleFade.setToValue(1);
        subtitleFade.setDelay(Duration.millis(500));
        subtitleFade.play();
        
        // Description text
        Text description = new Text("Pick your numbers • Watch the draw • Win big!");
        description.setFont(Font.font("Arial", FontWeight.NORMAL, 18));
        description.setFill(Color.web("#95a5a6"));
        description.setOpacity(0);
        
        // Fade in description
        FadeTransition descFade = new FadeTransition(Duration.millis(2000), description);
        descFade.setFromValue(0);
        descFade.setToValue(1);
        descFade.setDelay(Duration.millis(1000));
        descFade.play();
        
        // Play button with glow effect
        Button playButton = new Button("START PLAYING");
        playButton.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        playButton.setPrefSize(280, 70);
        playButton.setStyle("-fx-background-color: linear-gradient(to bottom, #e74c3c, #c0392b); " +
                           "-fx-text-fill: white; " +
                           "-fx-background-radius: 35; " +
                           "-fx-effect: dropshadow(gaussian, rgba(231, 76, 60, 0.6), 20, 0, 0, 0);");
        playButton.setOpacity(0);
        
        // Hover effects for play button
        playButton.setOnMouseEntered(e -> 
            playButton.setStyle("-fx-background-color: linear-gradient(to bottom, #c0392b, #a93226); " +
                               "-fx-text-fill: white; " +
                               "-fx-background-radius: 35; " +
                               "-fx-effect: dropshadow(gaussian, rgba(231, 76, 60, 0.8), 25, 0, 0, 0); " +
                               "-fx-scale-x: 1.05; -fx-scale-y: 1.05;"));
        playButton.setOnMouseExited(e -> 
            playButton.setStyle("-fx-background-color: linear-gradient(to bottom, #e74c3c, #c0392b); " +
                               "-fx-text-fill: white; " +
                               "-fx-background-radius: 35; " +
                               "-fx-effect: dropshadow(gaussian, rgba(231, 76, 60, 0.6), 20, 0, 0, 0);"));
        
        // Fade in play button
        FadeTransition buttonFade = new FadeTransition(Duration.millis(2000), playButton);
        buttonFade.setFromValue(0);
        buttonFade.setToValue(1);
        buttonFade.setDelay(Duration.millis(1500));
        buttonFade.play();
        
        // Add subtle pulsing animation to button
        FadeTransition pulse = new FadeTransition(Duration.millis(1500), playButton);
        pulse.setFromValue(1.0);
        pulse.setToValue(0.7);
        pulse.setCycleCount(FadeTransition.INDEFINITE);
        pulse.setAutoReverse(true);
        pulse.setDelay(Duration.millis(3500)); // Start after initial fade-in
        pulse.play();
        
        // Button action with fade transition
        playButton.setOnAction(e -> transitionToGameScene());
        
        centerBox.getChildren().addAll(titleBox, subtitle, description, playButton);
        root.setCenter(centerBox);
        
        Scene scene = new Scene(root, 1000, 800);
        return scene;
    }
    
    /**
     * Create animated title with hovering letters
     */
    private HBox createAnimatedTitle() {
        HBox titleBox = new HBox(5);
        titleBox.setAlignment(Pos.CENTER);
        
        String titleText = "KENO";
        int delay = 0;
        
        for (int i = 0; i < titleText.length(); i++) {
            Text letter = new Text(String.valueOf(titleText.charAt(i)));
            letter.setFont(Font.font("Arial", FontWeight.BOLD, 90));
            letter.setFill(Color.web("#f39c12"));
            letter.setStyle("-fx-effect: dropshadow(gaussian, rgba(243, 156, 18, 0.6), 15, 0, 0, 0);");
            
            // Create hovering animation for each letter
            TranslateTransition hover = new TranslateTransition(Duration.millis(2000), letter);
            hover.setFromY(0);
            hover.setToY(-15);
            hover.setCycleCount(TranslateTransition.INDEFINITE);
            hover.setAutoReverse(true);
            hover.setDelay(Duration.millis(delay));
            hover.play();
            
            titleBox.getChildren().add(letter);
            delay += 200; // Stagger the animation for each letter
        }
        
        return titleBox;
    }
    
    /**
     * Transition from welcome scene to game scene with fade effect
     */
    private void transitionToGameScene() {
        // Fade out welcome scene
        FadeTransition fadeOut = new FadeTransition(Duration.millis(800), welcomeScene.getRoot());
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        
        fadeOut.setOnFinished(e -> {
            // Switch to game scene
            primaryStage.setScene(gameScene);
            
            // Reset welcome scene opacity for potential future use
            welcomeScene.getRoot().setOpacity(1.0);
            
            // Fade in game scene
            gameScene.getRoot().setOpacity(0);
            FadeTransition fadeIn = new FadeTransition(Duration.millis(800), gameScene.getRoot());
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        });
        
        fadeOut.play();
    }
    
    /**
     * Create menu bar for welcome screen
     */
    private HBox createWelcomeMenuBar() {
        HBox menuBar = new HBox(10);
        menuBar.setPadding(new Insets(10));
        menuBar.setStyle("-fx-background-color: #1a1a1a;");
        
        Button rulesButton = new Button("Rules");
        rulesButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                            "-fx-font-weight: bold; -fx-padding: 8 15 8 15;");
        rulesButton.setOnAction(e -> showRules());
        
        Button oddsButton = new Button("Odds");
        oddsButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                           "-fx-font-weight: bold; -fx-padding: 8 15 8 15;");
        oddsButton.setOnAction(e -> showOdds());
        
        Button exitButton = new Button("Exit");
        exitButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; " +
                           "-fx-font-weight: bold; -fx-padding: 8 15 8 15;");
        exitButton.setOnAction(e -> primaryStage.close());
        
        // Add hover effects
        addButtonHoverEffect(rulesButton, "#2980b9", "#3498db");
        addButtonHoverEffect(oddsButton, "#2980b9", "#3498db");
        addButtonHoverEffect(exitButton, "#c0392b", "#e74c3c");
        
        menuBar.getChildren().addAll(rulesButton, oddsButton, exitButton);
        
        return menuBar;
    }
    
    /**
     * Create the game play screen
     */
    private Scene createGameScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #34495e;");
        
        // Menu bar with individual buttons
        HBox menuBar = createGameMenuBar();
        root.setTop(menuBar);
        
        // Main game area
        HBox mainArea = new HBox(20);
        mainArea.setPadding(new Insets(20));
        
        // Left side - Bet Card and controls
        VBox leftPanel = createLeftPanel();
        
        // Right side - Results and status
        VBox rightPanel = createRightPanel();
        
        mainArea.getChildren().addAll(leftPanel, rightPanel);
        root.setCenter(mainArea);
        
        Scene scene = new Scene(root, 1000, 800);
        return scene;
    }
    
    /**
     * Create game menu bar with individual buttons
     */
    private HBox createGameMenuBar() {
        HBox menuBar = new HBox(10);
        menuBar.setPadding(new Insets(10));
        menuBar.setStyle("-fx-background-color: #1a1a1a;");
        
        Button rulesButton = new Button("Rules");
        rulesButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                            "-fx-font-weight: bold; -fx-padding: 8 15 8 15;");
        rulesButton.setOnAction(e -> showRules());
        
        Button oddsButton = new Button("Odds");
        oddsButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                           "-fx-font-weight: bold; -fx-padding: 8 15 8 15;");
        oddsButton.setOnAction(e -> showOdds());
        
        Button newLookButton = new Button("Dark Mode");
        newLookButton.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white; " +
                              "-fx-font-weight: bold; -fx-padding: 8 15 8 15;");
        newLookButton.setOnAction(e -> changeTheme());
        
        Button exitButton = new Button("Exit");
        exitButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; " +
                           "-fx-font-weight: bold; -fx-padding: 8 15 8 15;");
        exitButton.setOnAction(e -> primaryStage.close());
        
        // Add hover effects
        addButtonHoverEffect(rulesButton, "#2980b9", "#3498db");
        addButtonHoverEffect(oddsButton, "#2980b9", "#3498db");
        addButtonHoverEffect(newLookButton, "#8e44ad", "#9b59b6");
        addButtonHoverEffect(exitButton, "#c0392b", "#e74c3c");
        
        menuBar.getChildren().addAll(rulesButton, oddsButton, newLookButton, exitButton);
        
        return menuBar;
    }
    
    /**
     * Add hover effect to a button
     */
    private void addButtonHoverEffect(Button button, String hoverColor, String normalColor) {
        String normalStyle = button.getStyle();
        button.setOnMouseEntered(e -> 
            button.setStyle(normalStyle.replace(normalColor, hoverColor)));
        button.setOnMouseExited(e -> 
            button.setStyle(normalStyle));
    }
    
    /**
     * Create left panel with bet card and controls
     */
    private VBox createLeftPanel() {
        VBox leftPanel = new VBox(15);
        leftPanel.setPrefWidth(600);
        
        // Status label
        statusLabel = new Label("Choose number of spots to play");
        statusLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        statusLabel.setTextFill(Color.WHITE);
        statusLabel.setWrapText(true);
        
        // Spot selection
        VBox spotSelection = createSpotSelection();
        
        // Drawing selection
        VBox drawSelection = createDrawingSelection();
        
        // Quick Pick button
        quickPickButton = new Button("Quick Pick (Random Numbers)");
        quickPickButton.setFont(Font.font("Arial", 14));
        quickPickButton.setPrefWidth(300);
        quickPickButton.setDisable(true);
        quickPickButton.setOnAction(e -> quickPick());
        
        // Bet Card Grid
        Label betCardLabel = new Label("BET CARD (Select Your Numbers)");
        betCardLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        betCardLabel.setTextFill(Color.GOLD);
        
        betCardGrid = createBetCardGrid();
        
        // Control buttons
        HBox controlButtons = new HBox(10);
        controlButtons.setAlignment(Pos.CENTER);
        
        startDrawingButton = new Button("Start Drawing");
        startDrawingButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        startDrawingButton.setPrefWidth(150);
        startDrawingButton.setDisable(true);
        startDrawingButton.setOnAction(e -> startDrawing());
        
        Button clearButton = new Button("Clear Selections");
        clearButton.setFont(Font.font("Arial", 14));
        clearButton.setPrefWidth(150);
        clearButton.setOnAction(e -> clearSelections());
        
        controlButtons.getChildren().addAll(startDrawingButton, clearButton);
        
        leftPanel.getChildren().addAll(
            statusLabel,
            spotSelection,
            drawSelection,
            quickPickButton,
            betCardLabel,
            betCardGrid,
            controlButtons
        );
        
        return leftPanel;
    }
    
    /**
     * Create spot selection radio buttons
     */
    private VBox createSpotSelection() {
        VBox spotBox = new VBox(5);
        Label spotLabel = new Label("Select Number of Spots:");
        spotLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        spotLabel.setTextFill(Color.WHITE);
        
        ToggleGroup spotGroup = new ToggleGroup();
        
        spot1Radio = new RadioButton("1 Spot");
        spot4Radio = new RadioButton("4 Spots");
        spot8Radio = new RadioButton("8 Spots");
        spot10Radio = new RadioButton("10 Spots");
        
        spot1Radio.setToggleGroup(spotGroup);
        spot4Radio.setToggleGroup(spotGroup);
        spot8Radio.setToggleGroup(spotGroup);
        spot10Radio.setToggleGroup(spotGroup);
        
        spot1Radio.setTextFill(Color.WHITE);
        spot4Radio.setTextFill(Color.WHITE);
        spot8Radio.setTextFill(Color.WHITE);
        spot10Radio.setTextFill(Color.WHITE);
        
        HBox spotButtons = new HBox(15);
        spotButtons.getChildren().addAll(spot1Radio, spot4Radio, spot8Radio, spot10Radio);
        
        spotGroup.selectedToggleProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && !isDrawingInProgress) {
                selectNumberOfSpots();
            }
        });
        
        spotBox.getChildren().addAll(spotLabel, spotButtons);
        return spotBox;
    }
    
    /**
     * Create drawing selection radio buttons
     */
    private VBox createDrawingSelection() {
        VBox drawBox = new VBox(5);
        Label drawLabel = new Label("Select Number of Drawings:");
        drawLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        drawLabel.setTextFill(Color.WHITE);
        
        ToggleGroup drawGroup = new ToggleGroup();
        
        draw1Radio = new RadioButton("1 Drawing");
        draw2Radio = new RadioButton("2 Drawings");
        draw3Radio = new RadioButton("3 Drawings");
        draw4Radio = new RadioButton("4 Drawings");
        
        draw1Radio.setToggleGroup(drawGroup);
        draw2Radio.setToggleGroup(drawGroup);
        draw3Radio.setToggleGroup(drawGroup);
        draw4Radio.setToggleGroup(drawGroup);
        
        draw1Radio.setTextFill(Color.WHITE);
        draw2Radio.setTextFill(Color.WHITE);
        draw3Radio.setTextFill(Color.WHITE);
        draw4Radio.setTextFill(Color.WHITE);
        
        draw1Radio.setSelected(true);
        
        HBox drawButtons = new HBox(15);
        drawButtons.getChildren().addAll(draw1Radio, draw2Radio, draw3Radio, draw4Radio);
        
        drawGroup.selectedToggleProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && !isDrawingInProgress) {
                selectNumberOfDrawings();
            }
        });
        
        drawBox.getChildren().addAll(drawLabel, drawButtons);
        return drawBox;
    }
    
    /**
     * Create the bet card grid (8x10 grid of numbers 1-80)
     */
    private GridPane createBetCardGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);
        grid.setPadding(new Insets(10));
        grid.setStyle("-fx-background-color: #2c3e50; -fx-background-radius: 10;");
        
        int number = 1;
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 10; col++) {
                Button btn = new Button(String.valueOf(number));
                btn.setPrefSize(50, 50);
                btn.setFont(Font.font("Arial", FontWeight.BOLD, 12));
                btn.setStyle("-fx-background-color: #ecf0f1; -fx-text-fill: black;");
                btn.setDisable(true);
                
                final int currentNumber = number;
                btn.setOnAction(e -> toggleNumber(currentNumber));
                
                numberButtons.put(number, btn);
                grid.add(btn, col, row);
                number++;
            }
        }
        
        return grid;
    }
    
    /**
     * Create right panel with results and status
     */
    private VBox createRightPanel() {
        VBox rightPanel = new VBox(15);
        rightPanel.setPrefWidth(350);
        
        // Drawing info
        drawingInfoLabel = new Label("Ready to Play!");
        drawingInfoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        drawingInfoLabel.setTextFill(Color.GOLD);
        drawingInfoLabel.setWrapText(true);
        
        // Total winnings
        totalWinningsLabel = new Label("Total Winnings: $0");
        totalWinningsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        totalWinningsLabel.setTextFill(Color.LIGHTGREEN);
        
        // Drawn numbers display
        Label drawnLabel = new Label("Drawn Numbers:");
        drawnLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        drawnLabel.setTextFill(Color.WHITE);
        
        drawnNumbersDisplay = new VBox(5);
        drawnNumbersDisplay.setPrefHeight(150);
        drawnNumbersDisplay.setStyle("-fx-background-color: #2c3e50; -fx-background-radius: 5;");
        drawnNumbersDisplay.setPadding(new Insets(10));
        
        ScrollPane drawnScroll = new ScrollPane(drawnNumbersDisplay);
        drawnScroll.setFitToWidth(true);
        drawnScroll.setPrefHeight(150);
        
        // Results area
        Label resultsLabel = new Label("Drawing Results:");
        resultsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        resultsLabel.setTextFill(Color.WHITE);
        
        resultsArea = new TextArea();
        resultsArea.setEditable(false);
        resultsArea.setPrefHeight(200);
        resultsArea.setWrapText(true);
        resultsArea.setFont(Font.font("Courier New", 12));
        
        // Continue and New Game buttons
        continueButton = new Button("Continue to Next Drawing");
        continueButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        continueButton.setPrefWidth(250);
        continueButton.setVisible(false);
        continueButton.setOnAction(e -> continueToNextDrawing());
        
        newGameButton = new Button("Start New Game");
        newGameButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        newGameButton.setPrefWidth(250);
        newGameButton.setVisible(false);
        newGameButton.setOnAction(e -> startNewGame());
        
        rightPanel.getChildren().addAll(
            drawingInfoLabel,
            totalWinningsLabel,
            drawnLabel,
            drawnScroll,
            resultsLabel,
            resultsArea,
            continueButton,
            newGameButton
        );
        
        return rightPanel;
    }
    
    /**
     * Handle spot selection
     */
    private void selectNumberOfSpots() {
        if (isDrawingInProgress) return;
        
        int spots = 0;
        if (spot1Radio.isSelected()) spots = 1;
        else if (spot4Radio.isSelected()) spots = 4;
        else if (spot8Radio.isSelected()) spots = 8;
        else if (spot10Radio.isSelected()) spots = 10;
        
        gameLogic.getBetCard().setNumberOfSpots(spots);
        gameLogic.getBetCard().clearSelections();
        
        // Enable bet card buttons
        for (Button btn : numberButtons.values()) {
            btn.setDisable(false);
            btn.setStyle("-fx-background-color: #ecf0f1; -fx-text-fill: black;");
        }
        
        // Enable quick pick
        quickPickButton.setDisable(false);
        
        // Disable spot radios
        spot1Radio.setDisable(true);
        spot4Radio.setDisable(true);
        spot8Radio.setDisable(true);
        spot10Radio.setDisable(true);
        
        hasSelectedSpots = true;
        statusLabel.setText("Select " + spots + " number(s) from the bet card, or use Quick Pick");
        
        updateStartButtonState();
    }
    
    /**
     * Handle drawing selection
     */
    private void selectNumberOfDrawings() {
        if (isDrawingInProgress) return;
        
        int drawings = 1;
        if (draw1Radio.isSelected()) drawings = 1;
        else if (draw2Radio.isSelected()) drawings = 2;
        else if (draw3Radio.isSelected()) drawings = 3;
        else if (draw4Radio.isSelected()) drawings = 4;
        
        gameLogic.getBetCard().setNumberOfDrawings(drawings);
    }
    
    /**
     * Toggle number selection on bet card
     */
    private void toggleNumber(int number) {
        if (isDrawingInProgress) return;
        
        BetCard card = gameLogic.getBetCard();
        boolean selected = card.toggleNumber(number);
        
        Button btn = numberButtons.get(number);
        if (selected) {
            btn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                        "-fx-font-weight: bold;");
        } else {
            btn.setStyle("-fx-background-color: #ecf0f1; -fx-text-fill: black;");
        }
        
        statusLabel.setText("Selected " + card.getSelectedCount() + " of " + 
                          card.getNumberOfSpots() + " numbers");
        
        updateStartButtonState();
    }
    
    /**
     * Quick pick random numbers
     */
    private void quickPick() {
        if (isDrawingInProgress) return;
        
        BetCard card = gameLogic.getBetCard();
        
        // Clear current selections
        clearSelections();
        
        // Select random numbers
        card.selectRandomNumbers();
        
        // Update button styles
        for (int number : card.getSelectedNumbers()) {
            Button btn = numberButtons.get(number);
            btn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                        "-fx-font-weight: bold;");
        }
        
        statusLabel.setText("Quick Pick complete! " + card.getSelectedCount() + 
                          " numbers selected");
        
        updateStartButtonState();
    }
    
    /**
     * Clear all selections
     */
    private void clearSelections() {
        if (isDrawingInProgress) return;
        
        gameLogic.getBetCard().clearSelections();
        
        // Reset ALL buttons (even if disabled) to default style
        for (Button btn : numberButtons.values()) {
            btn.setStyle("-fx-background-color: #ecf0f1; -fx-text-fill: black;");
        }
        
        if (hasSelectedSpots) {
            statusLabel.setText("Select " + gameLogic.getBetCard().getNumberOfSpots() + 
                              " number(s) from the bet card");
        }
        
        updateStartButtonState();
    }
    
    /**
     * Update start button enabled state
     */
    private void updateStartButtonState() {
        startDrawingButton.setDisable(!gameLogic.isBetCardValid() || isDrawingInProgress);
    }
    
    /**
     * Start the drawing process
     */
    private void startDrawing() {
        isDrawingInProgress = true;
        startDrawingButton.setDisable(true);
        quickPickButton.setDisable(true);
        continueButton.setVisible(false);
        newGameButton.setVisible(false);
        
        // Disable all bet card buttons during drawing
        for (Button btn : numberButtons.values()) {
            btn.setDisable(true);
        }
        
        // Disable drawing selection
        draw1Radio.setDisable(true);
        draw2Radio.setDisable(true);
        draw3Radio.setDisable(true);
        draw4Radio.setDisable(true);
        
        statusLabel.setText("Drawing in progress...");
        
        // Process drawing
        DrawingResults results = gameLogic.processDrawing();
        
        drawingInfoLabel.setText("Drawing " + results.getDrawingNumber() + " of " + 
                                gameLogic.getBetCard().getNumberOfDrawings());
        
        // Animate the drawing
        animateDrawing(results);
    }
    
    /**
     * Animate the drawing of numbers
     */
    private void animateDrawing(DrawingResults results) {
        drawnNumbersDisplay.getChildren().clear();
        
        SequentialTransition sequence = new SequentialTransition();
        ArrayList<Integer> drawnNumbers = results.getDrawnNumbers();
        Set<Integer> matchedNumbers = results.getMatchedNumbers();
        
        for (int i = 0; i < drawnNumbers.size(); i++) {
            final int index = i;
            final int number = drawnNumbers.get(i);
            
            PauseTransition pause = new PauseTransition(Duration.millis(200));
            pause.setOnFinished(e -> {
                Label numLabel = new Label(String.valueOf(number));
                numLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
                
                if (matchedNumbers.contains(number)) {
                    numLabel.setTextFill(Color.GOLD);
                    numLabel.setStyle("-fx-background-color: #27ae60; -fx-padding: 5; " +
                                     "-fx-background-radius: 5;");
                    
                    // Highlight matched number on bet card
                    Button btn = numberButtons.get(number);
                    btn.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; " +
                                "-fx-font-weight: bold;");
                } else {
                    numLabel.setTextFill(Color.WHITE);
                }
                
                drawnNumbersDisplay.getChildren().add(numLabel);
            });
            
            sequence.getChildren().add(pause);
        }
        
        // After all numbers are drawn, show results
        PauseTransition finalPause = new PauseTransition(Duration.millis(500));
        finalPause.setOnFinished(e -> displayDrawingResults(results));
        sequence.getChildren().add(finalPause);
        
        sequence.play();
    }
    
    /**
     * Display drawing results
     */
    private void displayDrawingResults(DrawingResults results) {
        StringBuilder resultText = new StringBuilder();
        resultText.append("═══════════════════════════════\n");
        resultText.append("   DRAWING #").append(results.getDrawingNumber()).append(" RESULTS\n");
        resultText.append("═══════════════════════════════\n\n");
        
        resultText.append("Your Numbers: ").append(gameLogic.getBetCard().getSelectedNumbers()).append("\n\n");
        
        resultText.append("Matched Numbers: ");
        if (results.getMatchCount() > 0) {
            resultText.append(results.getMatchedNumbers().toString());
        } else {
            resultText.append("None");
        }
        resultText.append("\n\n");
        
        resultText.append("Total Matches: ").append(results.getMatchCount()).append("\n\n");
        
        resultText.append("Winnings this Drawing: $").append(results.getWinnings());
        if (results.getWinnings() == 0) {
            resultText.append(" (Not enough matches)");
        }
        resultText.append("\n");
        resultText.append("═══════════════════════════════\n");
        
        resultsArea.setText(resultText.toString());
        
        totalWinningsLabel.setText("Total Winnings: $" + gameLogic.getTotalWinnings());
        
        isDrawingInProgress = false;
        
        // Check if more drawings remain
        if (gameLogic.allDrawingsComplete()) {
            statusLabel.setText("All drawings complete! You won $" + 
                              gameLogic.getTotalWinnings() + " total!");
            newGameButton.setVisible(true);
        } else {
            statusLabel.setText("Drawing complete! Ready for next drawing.");
            continueButton.setVisible(true);
        }
    }
    
    /**
     * Continue to next drawing
     */
    private void continueToNextDrawing() {
        // Reset drawn numbers display
        drawnNumbersDisplay.getChildren().clear();
        
        // Reset bet card button colors (keep selections) and RE-ENABLE buttons
        BetCard card = gameLogic.getBetCard();
        for (int i = 1; i <= 80; i++) {
            Button btn = numberButtons.get(i);
            btn.setDisable(false); // Re-enable buttons for next drawing
            if (card.isNumberSelected(i)) {
                btn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                            "-fx-font-weight: bold;");
            } else {
                btn.setStyle("-fx-background-color: #ecf0f1; -fx-text-fill: black;");
            }
        }
        
        continueButton.setVisible(false);
        statusLabel.setText("Ready for next drawing - Click 'Start Drawing' to continue");
        startDrawingButton.setDisable(false);
    }
    
    /**
     * Start a new game
     */
    private void startNewGame() {
        // Reset game logic
        gameLogic.resetForNewCard();
        
        // Reset UI
        clearAllSelections();
        drawnNumbersDisplay.getChildren().clear();
        resultsArea.clear();
        
        // Enable spot selection again
        spot1Radio.setDisable(false);
        spot4Radio.setDisable(false);
        spot8Radio.setDisable(false);
        spot10Radio.setDisable(false);
        spot1Radio.setSelected(false);
        spot4Radio.setSelected(false);
        spot8Radio.setSelected(false);
        spot10Radio.setSelected(false);
        
        // Enable drawing selection
        draw1Radio.setDisable(false);
        draw2Radio.setDisable(false);
        draw3Radio.setDisable(false);
        draw4Radio.setDisable(false);
        draw1Radio.setSelected(true);
        
        // Disable bet card
        for (Button btn : numberButtons.values()) {
            btn.setDisable(true);
            btn.setStyle("-fx-background-color: #ecf0f1; -fx-text-fill: black;");
        }
        
        quickPickButton.setDisable(true);
        hasSelectedSpots = false;
        isDrawingInProgress = false;
        
        newGameButton.setVisible(false);
        continueButton.setVisible(false);
        startDrawingButton.setDisable(true);
        
        statusLabel.setText("Choose number of spots to play");
        drawingInfoLabel.setText("Ready to Play!");
        totalWinningsLabel.setText("Total Winnings: $" + gameLogic.getTotalWinnings());
    }
    
    /**
     * Clear all selections and reset
     */
    private void clearAllSelections() {
        for (Button btn : numberButtons.values()) {
            btn.setStyle("-fx-background-color: #ecf0f1; -fx-text-fill: black;");
        }
    }
    
    /**
     * Show game rules dialog
     */
    private void showRules() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Keno Rules");
        alert.setHeaderText("How to Play Keno");
        alert.setContentText(GameLogic.getGameRules());
        
        alert.getDialogPane().setPrefSize(600, 500);
        TextArea textArea = new TextArea(GameLogic.getGameRules());
        textArea.setEditable(false);
        textArea.setWrapText(true);
        alert.getDialogPane().setContent(textArea);
        
        alert.showAndWait();
    }
    
    /**
     * Show odds dialog
     */
    private void showOdds() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Keno Odds");
        alert.setHeaderText("Winning Odds and Payouts");
        
        StringBuilder allOdds = new StringBuilder();
        allOdds.append("KENO WINNING ODDS\n");
        allOdds.append("(Based on $1 bet)\n\n");
        allOdds.append(WinningsCalculator.getOddsDescription(1)).append("\n\n");
        allOdds.append(WinningsCalculator.getOddsDescription(4)).append("\n\n");
        allOdds.append(WinningsCalculator.getOddsDescription(8)).append("\n\n");
        allOdds.append(WinningsCalculator.getOddsDescription(10));
        
        TextArea textArea = new TextArea(allOdds.toString());
        textArea.setEditable(false);
        textArea.setWrapText(true);
        textArea.setPrefHeight(500);
        
        alert.getDialogPane().setContent(textArea);
        alert.getDialogPane().setPrefSize(500, 600);
        
        alert.showAndWait();
    }
    
    /**
     * Change theme/look of the application
     */
    private void changeTheme() {
        currentTheme = (currentTheme + 1) % 2;
        
        if (currentTheme == 1) {
            // Dark mode theme - Dark gray/black
            gameScene.getRoot().setStyle("-fx-background-color: #1a1a1a;");
            betCardGrid.setStyle("-fx-background-color: #0d0d0d; -fx-background-radius: 10;");
            drawnNumbersDisplay.setStyle("-fx-background-color: #0d0d0d; -fx-background-radius: 5;");
            
            statusLabel.setTextFill(Color.LIGHTGRAY);
            drawingInfoLabel.setTextFill(Color.LIGHTBLUE);
            totalWinningsLabel.setTextFill(Color.LIGHTGREEN);
            
            // Update all number buttons to dark theme
            BetCard card = gameLogic.getBetCard();
            for (int i = 1; i <= 80; i++) {
                Button btn = numberButtons.get(i);
                if (card.isNumberSelected(i)) {
                    btn.setStyle("-fx-background-color: #2980b9; -fx-text-fill: white; " +
                                "-fx-font-weight: bold;");
                } else if (!btn.isDisabled()) {
                    btn.setStyle("-fx-background-color: #2c2c2c; -fx-text-fill: lightgray;");
                } else {
                    btn.setStyle("-fx-background-color: #2c2c2c; -fx-text-fill: lightgray;");
                }
            }
            
        } else {
            // Default theme - Blue/gray
            gameScene.getRoot().setStyle("-fx-background-color: #34495e;");
            betCardGrid.setStyle("-fx-background-color: #2c3e50; -fx-background-radius: 10;");
            drawnNumbersDisplay.setStyle("-fx-background-color: #2c3e50; -fx-background-radius: 5;");
            
            statusLabel.setTextFill(Color.WHITE);
            drawingInfoLabel.setTextFill(Color.GOLD);
            totalWinningsLabel.setTextFill(Color.LIGHTGREEN);
            
            // Update all number buttons to default theme
            BetCard card = gameLogic.getBetCard();
            for (int i = 1; i <= 80; i++) {
                Button btn = numberButtons.get(i);
                if (card.isNumberSelected(i)) {
                    btn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                                "-fx-font-weight: bold;");
                } else if (!btn.isDisabled()) {
                    btn.setStyle("-fx-background-color: #ecf0f1; -fx-text-fill: black;");
                } else {
                    btn.setStyle("-fx-background-color: #ecf0f1; -fx-text-fill: black;");
                }
            }
        }
    }
}