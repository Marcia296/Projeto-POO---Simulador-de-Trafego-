package view;

import javafx.application.Application;
import javafx.animation.AnimationTimer;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.Slider;
import javafx.stage.Stage;
import controller.Simulation;
import controller.FixedCycleStrategy;
import controller.AdaptiveStrategy;

public class MainApp extends Application {
    private Simulation sim = new Simulation();
    private boolean running = false;

    @Override
    public void start(Stage primaryStage) {
        CanvasView canvas = new CanvasView(sim);
        Slider speedSlider = new Slider(0.5, 5, 1);


        HBox modeMenu = new HBox(15);
        modeMenu.setAlignment(Pos.CENTER);
        modeMenu.setStyle("-fx-padding: 10; -fx-background-color: #f0f0f0;");

        Label modeLabel = new Label("Modo do Semáforo:");
        Button btnFixed = new Button("Ciclo Fixo");
        Button btnAdaptive = new Button("Ciclo Adaptativo");


        btnFixed.setStyle("-fx-base: #add8e6;");

        btnFixed.setOnAction(e -> {

            sim.setTrafficStrategy(new FixedCycleStrategy());
            btnFixed.setStyle("-fx-base: #add8e6;");
            btnAdaptive.setStyle("");
        });

        btnAdaptive.setOnAction(e -> {

            sim.setTrafficStrategy(new AdaptiveStrategy());
            btnAdaptive.setStyle("-fx-base: #add8e6;");
            btnFixed.setStyle("");
        });

        modeMenu.getChildren().addAll(modeLabel, btnFixed, btnAdaptive);



        ControlPanel controls = new ControlPanel(
                () -> {
                    running = !running;
                    if (running) {
                        util.SimulationTimer.start();
                    } else {
                        util.SimulationTimer.pause();
                    }
                },
                () -> {
                    running = false;
                    util.SimulationTimer.reset();
                    sim.reset();
                    util.Metrics.reset();
                    canvas.draw();
                },
                speedSlider,
                sim
        );


        new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (running) {
                    sim.tick(0.016 * speedSlider.getValue());
                    controls.updateStats();
                }
                canvas.draw();
            }
        }.start();


        VBox root = new VBox(modeMenu, canvas, controls);

        primaryStage.setScene(new Scene(root));
        primaryStage.setTitle("Smart Traffic Flow");
        primaryStage.show();
    }

    public static void main(String[] args) { launch(args); }
}