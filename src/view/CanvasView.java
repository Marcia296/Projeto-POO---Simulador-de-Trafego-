package view;

import javafx.scene.image.Image;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import model.*;
import controller.Simulation;

public class CanvasView extends Canvas {
    private Simulation sim;


    private Image carroAzulDireita = new Image(getClass().getResourceAsStream("/Images/Carro Azul - Direita.png"));
    private Image carroAzulEsquerda = new Image(getClass().getResourceAsStream("/Images/Carro Azul - Esquerda.png"));
    private Image carroVermelhoBaixo = new Image(getClass().getResourceAsStream("/Images/Carro Vermelho - Baixo.png"));
    private Image carroVermelhoCima = new Image(getClass().getResourceAsStream("/Images/Carro Vermelho - Cima.png"));
    private Image policiaCima = new Image(getClass().getResourceAsStream("/Images/Policia - Cima.png"));
    private Image policiaBaixo = new Image(getClass().getResourceAsStream("/Images/Policia - Baixo.png"));
    private Image policiaEsquerda = new Image(getClass().getResourceAsStream("/Images/Policia - Esquerda.png"));
    private Image policiaDireita = new Image(getClass().getResourceAsStream("/Images/Policia - Direita.png"));

    public CanvasView(Simulation sim) {
        super(800, 800);
        this.sim = sim;
    }

    private Color getSignalColor(TrafficLight.Color currentPhase, String type) {
        if (type.equals("HORIZONTAL")) {
            return switch (currentPhase) {
                case GREEN -> Color.RED;
                case YELLOW -> Color.YELLOW;
                case RED -> Color.LIME;
            };
        } else {
            return switch (currentPhase) {
                case GREEN -> Color.LIME;
                case YELLOW -> Color.RED;
                case RED -> Color.RED;
            };
        }
    }

    public void draw() {
        GraphicsContext gc = this.getGraphicsContext2D();


        gc.setFill(Color.GREEN);
        gc.fillRect(0, 0, 800, 800);
        gc.setFill(Color.web("#333333"));
        gc.fillRect(0, 300, 800, 200);
        gc.fillRect(300, 0, 200, 800);


        gc.setStroke(Color.WHITE);
        gc.setLineWidth(2);
        gc.strokeLine(0, 305, 300, 305); gc.strokeLine(500, 305, 800, 305);
        gc.strokeLine(0, 495, 300, 495); gc.strokeLine(500, 495, 800, 495);
        gc.strokeLine(305, 0, 305, 300); gc.strokeLine(305, 500, 305, 800);
        gc.strokeLine(495, 0, 495, 300); gc.strokeLine(495, 500, 495, 800);


        gc.setLineDashes(20);
        gc.strokeLine(0, 400, 300, 400); gc.strokeLine(500, 400, 800, 400);
        gc.strokeLine(400, 0, 400, 300); gc.strokeLine(400, 500, 400, 800);
        gc.setLineDashes(null);


        for (Vehicle v : sim.getVehicles()) {
            if (v.getDirection() == Vehicle.Direction.HORIZONTAL) {

                double drawY;
                if (v.isEmergency()) {
                    drawY = 400 - (45.0 / 2.0);
                } else {
                    drawY = (v.getSpeed() > 0) ? 445 : 330;
                }

                Image img = v.isEmergency() ?
                        (v.getSpeed() > 0 ? policiaDireita : policiaEsquerda) :
                        (v.getSpeed() > 0 ? carroAzulDireita : carroAzulEsquerda);

                gc.drawImage(img, v.getPosition(), drawY, 60, 45);

            } else {
                double drawX;
                if (v.isEmergency()) {
                    drawX = 400 - (45.0 / 2.0);
                } else {
                    drawX = (v.getSpeed() > 0) ? 330 : 445;
                }

                Image img = v.isEmergency() ?
                        (v.getSpeed() > 0 ? policiaBaixo : policiaCima) :
                        (v.getSpeed() > 0 ? carroVermelhoBaixo : carroVermelhoCima);

                gc.drawImage(img, drawX, v.getPosition(), 45, 60);
            }
        }


        TrafficLight.Color phase = sim.getTrafficLight().getColor();


        gc.setFill(getSignalColor(phase, "HORIZONTAL"));
        gc.fillOval(270, 270, 25, 25);
        gc.fillOval(505, 505, 25, 25);


        gc.setFill(getSignalColor(phase, "VERTICAL"));
        gc.fillOval(505, 270, 25, 25);
        gc.fillOval(270, 505, 25, 25);
    }
}