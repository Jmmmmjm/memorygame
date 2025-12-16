package application;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import javafx.scene.control.Label;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


import java.io.IOException;
import java.util.*;

public class controller4 {
	@FXML
	private Button btn0;
	@FXML
	private Button btn1;
	@FXML
	private Button btn2;
	@FXML
	private Button btn3;
	@FXML
	private Button btn4;
	@FXML
	private Button btn5;
	@FXML
	private Button btn6;
	@FXML
	private Button btn7;
	@FXML
	private Button btn8;
	@FXML
	private Button btn9;
	@FXML
	private Button btn10;
	@FXML
	private Button btn11;
	@FXML
	private Button btn12;
	@FXML
	private Button btn13;
	@FXML
	private Button btn14;
	@FXML
	private Button btn15;
	@FXML
	private Button btn16;
	@FXML
	private Button btn17;
	@FXML
	private Button btn18;
	@FXML
	private Button btn19;
	@FXML
	private Button btn20;
	@FXML
	private Button btn21;
	@FXML
	private Button btn22;
	@FXML
	private Button btn23;
	@FXML
	private Button btn24;
	@FXML
	private Button btn25;
	@FXML
	private Button btn26;
	@FXML
	private Button btn27;
	@FXML
	private Button btn28;
	@FXML
	private Button btn29;
	@FXML
	private Button btn30;
	@FXML
	private Button btn31;
	@FXML
	private Button btn32;
	@FXML
	private Button btn33;
	@FXML
	private Button btn34;
	@FXML
	private Button btn35;
	@FXML
	private Button btn36;
	@FXML
	private Button btn37;
	@FXML
	private Button btn38;
	@FXML
	private Button btn39;
	@FXML
	private Button btn40;
	@FXML
	private Button btn41;
	@FXML
	private Button btn42;
	@FXML
	private Button btn43;
	@FXML
	private Button btn44;
	@FXML
	private Button btn45;
	@FXML
	private Button btn46;
	@FXML
	private Button btn47;
    @FXML
    private Label clickCounter;
    @FXML
    private PostGame postGameController;
        
    private String[] imagePaths = {
    		"application/images/img.png",
    		"application/images/tiles/img1.png",
    		"application/images/tiles/img2.png",
    		"application/images/tiles/img3.png",
    		"application/images/tiles/img4.png",
    		"application/images/tiles/img5.png",
    		"application/images/tiles/img6.png",
    		"application/images/tiles/img7.png",
    		"application/images/tiles/img8.png",
    		"application/images/tiles/img9.png",
    		"application/images/tiles/img10.png",
    		"application/images/tiles/img11.png",
    		"application/images/tiles/img12.png",
    		"application/images/tiles/img13.png",
    		"application/images/tiles/img14.png",
    		"application/images/tiles/img15.png",
    		"application/images/tiles/img16.png",
    		"application/images/tiles/img17.png",
    		"application/images/tiles/img18.png",
    		"application/images/tiles/img19.png",
    		"application/images/tiles/img20.png",
    		"application/images/tiles/img21.png",
    		"application/images/tiles/img22.png",
    		"application/images/tiles/img23.png",
    		"application/images/tiles/img24.png"

    };

    private Map<Button, String> buttonImages = new HashMap<>();
    private Map<Button, Integer> clickCount = new HashMap<>();
    private PauseTransition pauseTransition;
    private Queue<Button> clickQueue = new LinkedList<>();


    public void initialize() {
        assignRandomImage();

        showRandomImages();

        pauseTransition = new PauseTransition(Duration.seconds(5));
        pauseTransition.setOnFinished(event -> {
            setButtonBackgrounds();
            initializeButtonEvents();
        });
        pauseTransition.play();
    }
    //Reveals the images briefly
    private void showRandomImages() {
        for (Button button : getAllButtons()) {
            String assignedImagePath = buttonImages.get(button);
            setButtonBackground(button, assignedImagePath);
        }
    }
    //Back image of the tiles
    private void setButtonBackground(Button button, String imagePath) {
        Image image = new Image(imagePath);
        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(40.0);
        imageView.setFitWidth(40.0);
        button.setGraphic(imageView);
    }
    
    private void setButtonBackgrounds() {
        for (Button button : getAllButtons()) {
            setButtonBackground(button, imagePaths[0]);
        }
    }
    //Image Randomizer
    private void assignRandomImage() {
        List<String> secondaryImages = Arrays.asList(imagePaths).subList(1, 25); // (1, n + 1)   n = Number of the last image
        List<Button> buttons = getAllButtons();
        Collections.shuffle(buttons);
        for (int i = 0; i < buttons.size(); i++) {
            Button button = buttons.get(i);
            String secondaryImagePath = secondaryImages.get(i % secondaryImages.size());
            buttonImages.put(button, secondaryImagePath);
        }
    }

    private List<Button> getAllButtons() {
        return Arrays.asList(
            btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, 
            btn10, btn11, btn12, btn13, btn14, btn15, btn16, btn17, 
            btn18, btn19, btn20, btn21, btn22, btn23, btn24, btn25, 
            btn26, btn27, btn28, btn29, btn30, btn31, btn32, btn33, 
            btn34, btn35, btn36, btn37, btn38, btn39, btn40, btn41, 
            btn42, btn43, btn44, btn45, btn46, btn47
        );
    }

    private void initializeButtonEvents() {
        for (Button button : getAllButtons()) {
            button.setOnAction(this::handleButtonClick);
            clickCount.put(button, 0); // Initialize click count to 0
        }
    }

    @FXML //Tiles Logic
    private void handleButtonClick(ActionEvent event) {
        Parent root = ((Node) event.getSource()).getScene().getRoot();
        Stage currentStage = (Stage) root.getScene().getWindow();

        Button button = (Button) event.getSource();
        String secondaryImagePath = buttonImages.get(button);
        setButtonBackground(button, secondaryImagePath);

        int currentCount = clickCount.get(button);
        clickCount.put(button, currentCount + 1);

        clickQueue.offer(button);

        if (clickQueue.size() == 2) {
            Button firstButton = clickQueue.poll();
            Button secondButton = clickQueue.peek();

            if (firstButton == secondButton) {
                // Same button selected, do nothing
                return;
            }

            if (buttonImages.get(firstButton).equals(buttonImages.get(secondButton))) {
                // Matched images, disable buttons
                disableButtons(firstButton, secondButton);
                clickQueue.clear(); // Clear the clickQueue after matching
            } else {
                // Not a match, reset buttons after a delay
                resetButtons(firstButton, secondButton);
            }
        }

        int totalClicks = clickCount.values().stream().mapToInt(Integer::intValue).sum();
        clickCounter.setText(String.valueOf(totalClicks));

        if (areAllButtonsDisabled()) {
            openPostGameScreen(currentStage);
        }
    }
    
    //If buttons matched
    private void disableButtons(Button button1, Button button2) {
        button1.setDisable(true);
        button2.setDisable(true);
        clickQueue.clear(); // Clear the clickQueue after disabling buttons
    }
    //If buttons didn't match
    private void resetButtons(Button button1, Button button2) {
        pauseTransition = new PauseTransition(Duration.seconds(0.5));
        pauseTransition.setOnFinished(event -> {
            setButtonBackground(button1, imagePaths[0]);
            setButtonBackground(button2, imagePaths[0]);
            button1.setDisable(false); // Enable the buttons after resetting
            button2.setDisable(false);
            clickQueue.remove(button1); // Remove button1 from the clickQueue
            clickQueue.remove(button2); // Remove button2 from the clickQueue
        });
        pauseTransition.play();
    }
    
    //Detects if all tiles are matched
    private boolean areAllButtonsDisabled() {
        List<Button> buttons = getAllButtons();
        for (Button button : buttons) {
            if (!button.isDisabled()) {
                return false;
            }
        }
        return true;
    }
    
    public void openPostGameScreen(Stage currentStage) {
        try {
            // Load Post Game Screen
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("PostGameScreen.fxml"));
            Parent root = fxmlLoader.load();

            // Store Current FXML
            postGameController = fxmlLoader.getController();
            postGameController.setFXMLFile("gameboard3.fxml");

            Scene scene = new Scene(root);

            // Set the new scene on the current stage
            currentStage.setScene(scene);
            currentStage.show();

            // Access the PostGame controller after the window is shown
            postGameController.setClickCounterValue(clickCounter.getText());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void clickRestart(ActionEvent event) {
        try {
            // Load the gameboard.fxml file
            Parent root = FXMLLoader.load(getClass().getResource("gameboard4.fxml"));
            Scene scene = new Scene(root);

            // Get the stage from the event source
            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();

            // Set the new scene on the stage
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void clickBack(ActionEvent event) {
        try {
            // Load the gameboard.fxml file
            Parent root = FXMLLoader.load(getClass().getResource("LevelMenu.fxml"));
            Scene scene = new Scene(root);

            // Get the stage from the event source
            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();

            // Set the new scene on the stage
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void clickMainMenu(ActionEvent event) {
        try {
            // Load the gameboard.fxml file
            Parent root = FXMLLoader.load(getClass().getResource("MainMenu.fxml"));
            Scene scene = new Scene(root);

            // Get the stage from the event source
            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();

            // Set the new scene on the stage
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}