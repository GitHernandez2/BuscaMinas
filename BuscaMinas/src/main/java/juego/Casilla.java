package juego;

import javafx.scene.control.Button;

public class Casilla extends Button {
    private boolean tieneMina;
    private boolean revelada;
    private boolean tieneBandera;
    private int minasAlrededor;
    private Tablero tablero; // referencia al tablero

    //constructor
    public Casilla(Tablero tablero) {
        super();
        this.tablero = tablero;
        setMinSize(40, 40);

        setOnMouseClicked(e -> {
            switch (e.getButton()) {
                case PRIMARY -> revelar();
                case SECONDARY -> alternarBandera();
            }
        });
    }
    public Casilla() {
        this.tablero = null;
        setMinSize(40, 40);

        setOnMouseClicked(e -> {
            switch (e.getButton()) {
                case PRIMARY -> revelar();
                case SECONDARY -> alternarBandera();
            }
        });
    }

    public void colocarMina() {
        tieneMina = true;
    }

    public boolean tieneMina() {
        return tieneMina;
    }

    public void setMinasAlrededor(int minas) {
        this.minasAlrededor = minas;
    }

    public int getMinasAlrededor() {
        return minasAlrededor;
    }


    public void alternarBandera() {
        if (revelada) return;
        tieneBandera = !tieneBandera;
        setText(tieneBandera ? "🚩" : "");
    }

    public void reiniciar() {
        tieneMina = false;
        revelada = false;
        tieneBandera = false;
        minasAlrededor = 0;
        setText("");
        setDisable(false);
        setStyle("");
    }

    public void setMinasAdyacentes(int minas) {
        setMinasAlrededor(minas);
    }

    public int getMinasAdyacentes() {
        return getMinasAlrededor();
    }

    public boolean isMina() {
        return tieneMina();
    }

    public void setMina(boolean valor) {
        this.tieneMina = valor;
    }
    public boolean estaRevelada() {
        return revelada;
    }

    public void revelar() {
        if (revelada || tieneBandera) return;

        revelada = true;
        if (tieneMina) {
            setText("💣");
            setStyle("-fx-background-color: red;");
            if (tablero != null) tablero.gameOver();
        } else {
            if (minasAlrededor > 0) {
                setText(String.valueOf(minasAlrededor));
            }
            setDisable(true);
            if (tablero != null) tablero.verificarVictoria(); // comprobar si ganó
        }
    }

}
