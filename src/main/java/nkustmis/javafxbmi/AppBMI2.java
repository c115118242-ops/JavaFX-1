package nkustmis.javafxbmi;
// 匯入會用到的 JavaFX 類別
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage; 

public class AppBMI2 extends Application {
    // 建立一個 BMI 物件，負責計算 BMI 和判斷體重等級
    private final BMI bmi = new BMI();
    @Override
    public void start(Stage stage) {
        // 畫面的部分和版本一相同：GridPane、元件、放進格子
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);
        
        Label heightLabel = new Label("Height (cm):");
        grid.add(heightLabel, 0, 0);
        
        TextField heightField = new TextField("180");
        grid.add(heightField, 1, 0);
        
        Label weightLabel = new Label("Weight (kg):");
        grid.add(weightLabel, 0, 1);
        
        TextField weightField = new TextField("70");
        grid.add(weightField, 1, 1);
        
        Button calcButton = new Button("Calculate BMI");
        grid.add(calcButton, 1, 2);
        
        Label resultLabel = new Label();
        grid.add(resultLabel, 1, 3);
        
        weightField.setOnAction(e -> {
            calcButton.fire();
            grid.requestFocus();
        });

        heightField.setOnAction(e -> {
            calcButton.fire();
            grid.requestFocus();
        });
        
        // 按鈕事件：計算交給 BMI 物件，輸入錯誤時由 catch 處理
        calcButton.setOnAction(e -> {
            try {
                int w = Integer.parseInt(weightField.getText());
                int h = Integer.parseInt(heightField.getText());
                bmi.setWeight(w);
                bmi.setHeight(h);
                resultLabel.setText(String.format("BMI: %.2f %s", bmi.getBmi(), bmi.suggest()));
                bmi.info();
            } catch (NumberFormatException ex) {
                resultLabel.setText("請輸入整數！");
            }//  catch
        });
        
        stage.setScene(new Scene(grid, 350, 200));
        stage.setTitle("BMI Calculator");
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
