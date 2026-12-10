//Corrin Hakala
//Final Project: GUI Interface

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;


public class VirtualLibraryGUI extends Application { 
    
    @Override
    public void start(Stage stage) {
        Label label = new Label("Virtual library!");
        label.setFont(new Font("Georgia Pro", 24));
        BorderPane pane = new BorderPane(label);
        pane.setTop(label);
        Scene scene = new Scene(pane, 600, 400);

        Button button = new Button("Click Me");
        button.setOnAction(e -> System.out.println("Button clicked!"));
        pane.setCenter(button);

        stage.setTitle("Virtual Library");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
