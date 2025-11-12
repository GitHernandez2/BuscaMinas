package juego;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.GridPane;
import java.util.Random;

public class Tablero extends GridPane {
    private Casilla[][] casillas;
    private int filas;
    private int columnas;
    private int numMinas;
    private boolean juegoTerminado = false;

    public Tablero(int filas, int columnas, int numMinas) {
        this.filas = filas;
        this.columnas = columnas;
        this.numMinas = numMinas;
        this.casillas = new Casilla[filas][columnas];

        crearTablero();
        colocarMinas();
        calcularNumeros();
    }

    private void crearTablero() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                Casilla c = new Casilla(this);
                casillas[i][j] = c;
                add(c, j, i);
            }
        }
    }

    private void colocarMinas() {
        Random rand = new Random();
        int colocadas = 0;

        while (colocadas < numMinas) {
            int i = rand.nextInt(filas);
            int j = rand.nextInt(columnas);
            if (!casillas[i][j].tieneMina()) {
                casillas[i][j].colocarMina();
                colocadas++;
            }
        }
    }

    private void calcularNumeros() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (!casillas[i][j].tieneMina()) {
                    int minasCercanas = contarMinasVecinas(i, j);
                    casillas[i][j].setMinasAlrededor(minasCercanas);
                }
            }
        }
    }

    private int contarMinasVecinas(int fila, int col) {
        int conteo = 0;
        for (int i = fila - 1; i <= fila + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                if (i >= 0 && i < filas && j >= 0 && j < columnas) {
                    if (casillas[i][j].tieneMina()) {
                        conteo++;
                    }
                }
            }
        }
        return conteo;
    }

    //Llamado cuando el jugador toca una mina
    public void gameOver() {
        if (juegoTerminado) return;
        juegoTerminado = true;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                Casilla c = casillas[i][j];
                if (c.tieneMina()) {
                    c.setText("💣");
                    c.setStyle("-fx-background-color: darkred;");
                }
                c.setDisable(true);
            }
        }

        Alert alerta = new Alert(AlertType.INFORMATION);
        alerta.setTitle("💣 Fin del juego");
        alerta.setHeaderText(null);
        alerta.setContentText("¡Has tocado una mina! Juego terminado.");
        alerta.showAndWait();
    }

    //Llamado cuando se revela una casilla segura
    public void verificarVictoria() {
        if (juegoTerminado) return;

        boolean todasReveladas = true;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                Casilla c = casillas[i][j];
                if (!c.tieneMina() && !c.estaRevelada()) {
                    todasReveladas = false;
                    break;
                }
            }
        }

        if (todasReveladas) {
            juegoTerminado = true;
            mostrarVictoria();
        }
    }

    private void mostrarVictoria() {
        // Desactivar tablero
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                casillas[i][j].setDisable(true);
            }
        }

        // Mostrar mensaje
        Alert alerta = new Alert(AlertType.INFORMATION);
        alerta.setTitle("🎉 ¡Ganaste!");
        alerta.setHeaderText(null);
        alerta.setContentText("¡Felicidades! Has revelado todas las casillas sin minas.");
        alerta.showAndWait();
    }

    public void reiniciar() {
        juegoTerminado = false;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                casillas[i][j].reiniciar();
            }
        }
        colocarMinas();
        calcularNumeros();
    }
}
