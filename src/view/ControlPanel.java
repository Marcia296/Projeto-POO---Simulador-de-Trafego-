package view;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;
import util.Metrics;
import util.SimulationTimer;
import controller.Simulation;

import java.io.FileWriter;
import java.io.IOException;

public class ControlPanel extends HBox {
    private Label statsLabel = new Label();
    private Simulation simulation;

    public ControlPanel(Runnable onStart, Runnable onReset, Slider speedSlider, Simulation simulation) {
        System.out.println("Simulation passed: " + simulation);
        this.simulation = simulation;

        Button btnStart = new Button("Start/Pause");
        btnStart.setOnAction(e -> onStart.run());

        Button btnReset = new Button("Reset");
        btnReset.setOnAction(e -> onReset.run());

        Button btnExport = new Button("Exportar CSV");
        btnExport.setOnAction(e -> exportToCSV());

        this.setSpacing(15);
        speedSlider.setPrefWidth(200);
        this.getChildren().addAll(btnStart, btnReset, new Label("Velocidade: "), speedSlider, statsLabel, btnExport);
    }

    public void updateStats() {
        String info = String.format(
                "Tempo: %.1fs | Carros que passaram: %d | Tempo médio: %.2fs",
                SimulationTimer.getElapsedSeconds(),
                Metrics.getCarsServed(),
                Metrics.getAverageWaitTime()
        );
        statsLabel.setText(info);
    }

    public void exportToCSV() {
        try (FileWriter writer = new FileWriter("stats.csv")) {
            writer.write(statsLabel.getText()
                    + " | Norte: " + simulation.getQueueLengthVerticalPositive()
                    + " | Sul: " + simulation.getQueueLengthVerticalNegative()
                    + " | Este: " + simulation.getQueueLengthHorizontalNegative()
                    + " | Oeste: " + simulation.getQueueLengthHorizontalPositive());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}