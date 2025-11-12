package juego;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        // Crear el tablero
        Tablero tablero = new Tablero(5, 5, 3); // 10x10 con 10 minas

        // Crear botón de reinicio
        Button btnReiniciar = new Button("🔄 Reiniciar");
        btnReiniciar.setStyle("-fx-font-size: 14px; -fx-padding: 6px 12px;");
        btnReiniciar.setOnAction(e -> tablero.reiniciar());

        // Estructura principal
        BorderPane root = new BorderPane();
        root.setCenter(tablero);
        root.setBottom(btnReiniciar);
        BorderPane.setAlignment(btnReiniciar, javafx.geometry.Pos.CENTER);

        // Crear y mostrar ventana
        Scene scene = new Scene(root);
        stage.setTitle("💣 Buscaminas");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
