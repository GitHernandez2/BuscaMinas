package juego;

public class Juego {
    private int filas;
    private int columnas;
    private int minas;
    private Casilla[][] tablero; // matriz que representa el tablero

    public Juego(int filas, int columnas, int minas) {
        this.filas = filas;
        this.columnas = columnas;
        this.minas = minas;
        tablero = new Casilla[filas][columnas];

        // Inicializamos el tablero
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                tablero[i][j] = new Casilla();
            }
        }

        // Colocamos las minas aleatoriamente
        colocarMinasAleatorias();

        // Calculamos las minas adyacentes
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                int minasAdyacentes = contarMinasAdyacentes(i, j);
                tablero[i][j].setMinasAdyacentes(minasAdyacentes);
            }
        }
    }

    // Coloca las minas aleatoriamente en el tablero
    private void colocarMinasAleatorias() {
        int minasColocadas = 0;

        while (minasColocadas < minas) {
            int fila = (int) (Math.random() * filas);
            int columna = (int) (Math.random() * columnas);

            // Si la casilla ya tiene una mina, intentamos de nuevo
            if (!tablero[fila][columna].isMina()) {
                tablero[fila][columna].setMina(true);
                minasColocadas++;
            }
        }
    }

    // Cuenta las minas adyacentes a la casilla (fila, columna)
    private int contarMinasAdyacentes(int fila, int columna) {
        int minasAdyacentes = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int nuevaFila = fila + i;
                int nuevaColumna = columna + j;
                if (nuevaFila >= 0 && nuevaFila < filas && nuevaColumna >= 0 && nuevaColumna < columnas) {
                    if (tablero[nuevaFila][nuevaColumna].isMina()) {
                        minasAdyacentes++;
                    }
                }
            }
        }
        return minasAdyacentes;
    }

    public Casilla[][] getTablero() {
        return tablero;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    // Método para obtener el número de minas adyacentes a una casilla
    public int getMinasAdyacentes(int fila, int columna) {
        return tablero[fila][columna].getMinasAdyacentes();
    }
}