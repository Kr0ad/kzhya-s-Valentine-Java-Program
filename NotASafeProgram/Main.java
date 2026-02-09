import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.geometry.Insets;
import java.util.Random;

public class Main extends Application {
    
    private Random random = new Random();
    private int noClickCount = 0;
    
    @Override
    public void start(Stage primaryStage) {
        // Create the main question label
        Label questionLabel = new Label("Will you be my Valentine? 💕");
        questionLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        questionLabel.setTextFill(Color.DARKRED);
        
        // Create Yes button
        Button yesButton = new Button("Yes! 💖");
        yesButton.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        yesButton.setStyle("-fx-background-color: #ff69b4; -fx-text-fill: white; -fx-padding: 15px 40px;");
        yesButton.setOnAction(e -> showAcceptedScreen(primaryStage));
        
        // Create No button
        Button noButton = new Button("No");
        noButton.setFont(Font.font("Arial", 16));
        noButton.setStyle("-fx-background-color: #cccccc; -fx-text-fill: black; -fx-padding: 10px 30px;");
        
        // Make the No button move around when hovered or clicked
        noButton.setOnMouseEntered(e -> {
            noClickCount++;
            moveButtonRandomly(noButton);
            updateNoButtonText(noButton);
        });
        
        noButton.setOnAction(e -> {
            noClickCount++;
            moveButtonRandomly(noButton);
            updateNoButtonText(noButton);
        });
        
        // Create layout
        VBox layout = new VBox(30);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(50));
        layout.setBackground(new Background(new BackgroundFill(Color.LIGHTPINK, CornerRadii.EMPTY, Insets.EMPTY)));
        layout.getChildren().addAll(questionLabel, yesButton, noButton);
        
        // Create scene
        Scene scene = new Scene(layout, 500, 400);
        
        primaryStage.setTitle("Valentine's Day 💝");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private void moveButtonRandomly(Button button) {
        // Move button to random position
        double x = random.nextDouble() * 200 - 100;
        double y = random.nextDouble() * 200 - 100;
        button.setTranslateX(x);
        button.setTranslateY(y);
    }
    
    private void updateNoButtonText(Button button) {
        String[] messages = {
            "No",
            "Are you sure?",
            "Really?",
            "Think again!",
            "Don't be mean!",
            "Please? 🥺",
            "Just say yes!",
            "Why not?",
            "Come on!",
            "Pretty please?"
        };
        
        int index = Math.min(noClickCount, messages.length - 1);
        button.setText(messages[index]);
    }
    
    private void showAcceptedScreen(Stage stage) {
        Label acceptedLabel = new Label("Yay! 💖💕💖\nI'm so happy!\nHappy Valentine's Day! 🌹");
        acceptedLabel.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        acceptedLabel.setTextFill(Color.DARKRED);
        acceptedLabel.setAlignment(Pos.CENTER);
        
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setBackground(new Background(new BackgroundFill(Color.PINK, CornerRadii.EMPTY, Insets.EMPTY)));
        layout.getChildren().add(acceptedLabel);
        
        Scene scene = new Scene(layout, 500, 400);
        stage.setScene(scene);
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
