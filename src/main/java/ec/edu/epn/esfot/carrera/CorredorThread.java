package ec.edu.epn.esfot.carrera;

import javafx.application.Platform;
import javafx.scene.image.ImageView;
import java.util.Random;

public class CorredorThread extends Thread {
    private ImageView personaje;
    private CarreraController controller;
    private String nombre;
    private double posicionX;
    private final double META = 450.0;

    public CorredorThread(String nombre, ImageView personaje, CarreraController controller) {
        this.nombre = nombre;
        this.personaje = personaje;
        this.controller = controller;
        this.posicionX = personaje.getLayoutX();
    }

    @Override
    public void run() {
        Random rand = new Random();

        while (posicionX < META && !controller.isHayGanador()) {
            try {

                Thread.sleep(rand.nextInt(100) + 50);

                double avance = rand.nextInt(15) + 1;
                posicionX += avance;

                Platform.runLater(() -> {
                    personaje.setLayoutX(posicionX);
                });

                if (posicionX >= META) {
                    controller.declararGanador(nombre);
                }

            } catch (InterruptedException e) {
                System.out.println("El hilo " + nombre + " fue interrumpido.");
            }
        }
    }
}