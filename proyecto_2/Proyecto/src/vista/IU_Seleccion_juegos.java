package vista;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.paint.Color;

import javax.swing.*;


public class IU_Seleccion_juegos extends Application {
    public static void main(String[] args) {
        launch();
    }


public void start(Stage stage) throws Exception{
    GridPane gridPane = new GridPane();
    gridPane.setMinSize(500, 300);
    gridPane.setPadding(new Insets(20, 20, 20, 20));
    gridPane.setVgap(10);
    gridPane.setHgap(10);
    gridPane.setAlignment(Pos.CENTER);

    CheckBox juego_1 = new CheckBox("Poker");
    juego_1.setTextFill(Color.GREEN);

// Cargar imagen
    Image img = new Image(getClass().getResourceAsStream("/Poker.jpg"));

// Crear ImageView (NO ImageIcon)
    ImageView imgView = new ImageView(img);

// Ajustar tamaño (sobre el objeto)
    imgView.setFitWidth(150);
    imgView.setFitHeight(1500);
    imgView.setPreserveRatio(true);

// Poner imagen dentro del CheckBox
    juego_1.setGraphic(imgView);





    juego_1.setOnAction(e -> System.out.println("seleccion"));

    gridPane.add(juego_1, 1, 0);

    Scene scene = new Scene(gridPane, 800, 600);
    stage.setTitle("Seleccion de juegos");
    stage.setScene(scene);
    stage.show();

    
}


}
