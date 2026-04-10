package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LayoutExplorer extends Application {

    @Override
    public void start(Stage primaryStage) {

        BorderPane root = new BorderPane();

        HBox topHBox = new HBox(10);
        topHBox.setPadding(new Insets(10));
        topHBox.setStyle("-fx-background-color: gold;");
        topHBox.getChildren().addAll(new Button("File"), new Button("Save"), new Button("Cancel"));
        root.setTop(topHBox);

        VBox leftVBox = new VBox(8);
        leftVBox.setPadding(new Insets(10));
        leftVBox.getChildren().addAll(
                new Label("Courses"),
                new Label("CS101"),
                new Label("CS201"),
                new Label("CS221"),
                new Label("CS301")
        );
        root.setLeft(leftVBox);

        GridPane centerGrid = new GridPane();
        centerGrid.setAlignment(Pos.CENTER);
        centerGrid.setHgap(5);
        centerGrid.setVgap(5);
        centerGrid.setPadding(new Insets(10));

        centerGrid.add(new Label("First Name:"), 0, 0);
        centerGrid.add(new TextField(), 1, 0);
        centerGrid.add(new Label("Last Name:"), 0, 1);
        centerGrid.add(new TextField(), 1, 1);
        root.setCenter(centerGrid);

        Scene scene = new Scene(root, 450, 300);

        primaryStage.setTitle("Layout Explorer");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
