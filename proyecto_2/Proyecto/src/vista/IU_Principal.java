package vista;

import Controlador.Controlador_Principal;
import Modulo.Modulo_Aviso_privacidad.Aviso_privasidad;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class IU_Principal extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    private Controlador_Principal controlador;

    @Override
    public void start(Stage stage) {

        controlador = new Controlador_Principal(stage);

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        // ---- TÍTULO ARRIBA ----
        Label titulo = new Label("Bienvenido al casino UAMI");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        BorderPane.setAlignment(titulo, Pos.CENTER);
        root.setTop(titulo);

        // ---- LADO IZQUIERDO: TÉRMINOS ----
        TextArea terminos = new TextArea();
        terminos.setWrapText(true);
        terminos.setEditable(false);
        terminos.setPrefWidth(400);
        terminos.setPrefHeight(400);


        Aviso_privasidad aviso = controlador.buscarAviso(1);

        if (aviso != null) {
            terminos.setText(aviso.getAviso());
        }

        root.setLeft(terminos);

        // ---- LADO DERECHO: BOTONES ----
        VBox panelBotones = new VBox(15);
        panelBotones.setAlignment(Pos.CENTER);

        Button botonInicio = new Button("Inicio de sesión");
        botonInicio.setPrefWidth(180);
        botonInicio.setOnAction(e -> controlador.IU_Inicio_sec());

        Button botonRegistro = new Button("Registro");
        botonRegistro.setPrefWidth(180);
        botonRegistro.setOnAction(e -> controlador.IU_Reg());

        panelBotones.getChildren().addAll(botonInicio, botonRegistro);
        root.setRight(panelBotones);

        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("Inicio");
        stage.setScene(scene);
        stage.show();
    }
}