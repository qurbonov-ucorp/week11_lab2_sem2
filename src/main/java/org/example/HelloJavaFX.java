package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class HelloJavaFX extends Application {

    @Override
    public void start(Stage primaryStage) {
        Text nameText = new Text("Sirojiddin");
        nameText.setFont(Font.font("Times New Roman", FontWeight.BOLD, FontPosture.ITALIC, 20));

        Text idText = new Text("ID: 250319");
        idText.setFill(Color.RED);

        VBox vbox = new VBox(10, nameText, idText);
        vbox.setAlignment(Pos.CENTER);

        StackPane root = new StackPane(vbox);

        Scene scene = new Scene(root, 300, 150);
        
        primaryStage.setTitle("Student Card");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
