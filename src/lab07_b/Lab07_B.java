/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab07_b;

import java.util.ArrayList;
import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 *
 * @author 2494377
 */
public class Lab07_B extends Application {
    int index = 0;
    FadeTransition ft;
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        
        stage.setTitle("Java Games");
        BorderPane root = new BorderPane();

        String file = "file:src/images/";

        ArrayList<String> images = new ArrayList<>();
        for (int i = 101; i <= 120; i++) {
            images.add(file + i + ".jpg");
        }
        
        Button play = new Button("Play");
        Button pause = new Button("Pause");
        Button speedPlus = new Button("Speed++");
        Button speedMinus = new Button("Speed--");
        
        Label image = new Label();
        image.setGraphic(new ImageView(images.get(index)));
        ft = new FadeTransition(Duration.millis(2000), image);
        ft.setFromValue(1.0);
        ft.setToValue(0);
        ft.setCycleCount(1);
        ft.setAutoReverse(false);
        ft.setOnFinished(e -> {
            index = (index + 1) % images.size();
            image.setGraphic(new ImageView(images.get(index)));

            ft.playFromStart();
        });
        
        play.setOnMousePressed(e -> {
            ft.play();
        });
        
        pause.setOnMousePressed(e -> {
            ft.pause();
        });
        
        speedPlus.setOnMousePressed(e -> {
            ft.setDuration(ft.getDuration().divide(1.5));
        });
        
        speedMinus.setOnMousePressed(e -> {
            ft.setDuration(ft.getDuration().multiply(1.5));
        });
        
        VBox middle = new VBox(image);
        HBox bottom = new HBox(play, pause, speedPlus, speedMinus);
        bottom.setSpacing(10);
        root.setCenter(middle);
        middle.setAlignment(Pos.CENTER);
        root.setBottom(bottom);
        bottom.setAlignment(Pos.BOTTOM_CENTER);
        

        Scene scene = new Scene(root, 400, 600);
        stage.setScene(scene);
        stage.show();
    }
   
}


