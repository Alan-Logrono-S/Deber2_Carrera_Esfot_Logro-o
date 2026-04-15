package ec.edu.epn.esfot.carrera;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

public class CarreraController {

    @FXML
    private ImageView imgPersonaje1;
    @FXML
    private ImageView imgPersonaje2;
    @FXML
    private ImageView imgPersonaje3;
    @FXML
    private Button btnIniciar;
    @FXML
    private Label lblGanador;

    private boolean hayGanador = false;

    @FXML
    public void iniciarCarrera() {

        imgPersonaje1.setLayoutX(14);
        imgPersonaje2.setLayoutX(14);
        imgPersonaje3.setLayoutX(14);
        lblGanador.setText("");
        hayGanador = false;
        btnIniciar.setDisable(true);


        CorredorThread hilo1 = new CorredorThread("Mario", imgPersonaje1, this);
        CorredorThread hilo2 = new CorredorThread("Sonic", imgPersonaje2, this);
        CorredorThread hilo3 = new CorredorThread("Crash", imgPersonaje3, this);

        hilo1.start();
        hilo2.start();
        hilo3.start();
    }

    public synchronized boolean isHayGanador() {
        return hayGanador;
    }

    public synchronized void declararGanador(String nombreGanador) {
        if (!hayGanador) {
            hayGanador = true;
            Platform.runLater(() -> {
                lblGanador.setText("¡El ganador es " + nombreGanador + "!");
                btnIniciar.setDisable(false);
            });
        }
    }
}