package nkustmis.javafxbmi;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
public class AppBMI1 extends Application {
    
    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(4);
        grid.setVgap(2);
        
        Label weightLabel = new Label("Weight (kg):");
        grid.add(weightLabel, 0, 0);
        
        TextField weightField = new TextField("999");
        grid.add(weightField, 1, 0);

        Label heightLabel = new Label("Height (cm):");
        grid.add(heightLabel, 0, 1);
        
        TextField heightField = new TextField("111");
        grid.add(heightField, 1, 1);

        Button calcButton = new Button("Calculate BMI");
        grid.add(calcButton, 1, 2);
        
        Label resultLabel = new Label();
        grid.add(resultLabel, 1, 3);
        
        calcButton.setOnAction(e -> {
            double w = Double.parseDouble(weightField.getText());
            double h = Double.parseDouble(heightField.getText()) / 100;
            double bmi = w / (h * h);
            resultLabel.setText(String.format("BMI: %.2f", bmi));
        });

        
        
        stage.setScene(new Scene(grid, 350, 200));
        stage.setTitle("BMI Calculator");
        stage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
    
}
