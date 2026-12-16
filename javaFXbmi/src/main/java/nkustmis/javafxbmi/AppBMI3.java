package nkustmis.javafxbmi;

// 匯入會用到的 JavaFX 類別
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AppBMI3 extends Application {

    // 宣告 UI 元件
    private TextField heightField; // 身高輸入框
    private TextField weightField; // 體重輸入框
    private Text resultText;       // 顯示計算結果的文字
    private final BMI bmi = new BMI();   // 負責計算 BMI 的物件
    
    @Override
    public void start(Stage stage) {
        // --- 1. 設定 GridPane 容器 ---
        GridPane grid = new GridPane();
        // 設定網格的對齊方式為中心
        grid.setAlignment(Pos.CENTER);
        // 設定網格線之間的間距 (水平10px, 垂直10px)
        grid.setHgap(10);
        grid.setVgap(10);
        // 設定內邊距 (上25, 右25, 下25, 左25)
        grid.setPadding(new Insets(25, 25, 25, 25));
        // 設定一個 ID，以便在 CSS 中指定樣式
        grid.setId("mainGrid");
         // --- 2. 建立 UI 元件並加入到 GridPane ---
        
        // 標題
        Text title = new Text("BMI 計算器");
        title.setId("titleText");
        // (欄0, 列0, 佔用2欄, 佔用1列)
        grid.add(title, 0, 0, 2, 1);

        // 身高標籤 (Label) 和 輸入框 (TextField)
        Label heightLabel = new Label("身高 (公分):");
        heightLabel.getStyleClass().add("label-default");
        grid.add(heightLabel, 0, 1);

        heightField = new TextField();
        heightField.setText("178");
        heightField.getStyleClass().add("text-field-default");
        grid.add(heightField, 1, 1);

        // 體重標籤 (Label) 和 輸入框 (TextField)
        Label weightLabel = new Label("體重 (公斤):");
         weightLabel.getStyleClass().add("label-default");
        grid.add(weightLabel, 0, 2);

        weightField = new TextField();
        weightField.setText("82");
        weightField.getStyleClass().add("text-field-default");
        grid.add(weightField, 1, 2);
        
         // 計算按鈕 (Button)
        Button calcButton = new Button("計算 BMI");
        calcButton.setId("calcButton");
        
        // 設定按鈕點擊事件
        calcButton.setOnAction(e -> calculateBMI());
        
        // (欄1, 列3)
        grid.add(calcButton, 1, 3);

        // 結果文字 (Text)
        resultText = new Text("您的BMI值\n(BMI等級)");
        resultText.setId("resultText");
        
        // (欄0, 列4, 佔用2欄, 佔用1列)
        grid.add(resultText, 0, 4, 2, 1);

        // 載入圖片
        // 圖片檔路徑：從 resources 底下的 images 資料夾找 bmi.jpg
        Image image = new Image(getClass().getResource("/images/bmi.jpg").toExternalForm());
        ImageView imageView = new ImageView(image);
        // 設定圖片的寬度 (以像素為單位)
        imageView.setFitWidth(300);
        // 設定圖片的高度 (以像素為單位)
        imageView.setFitHeight(150);
        // (欄0, 列5, 佔用2欄, 佔用1列)
        grid.add(imageView, 0, 5, 2, 1);
        
        // --- 3. 設定 Scene 和 Stage ---
        Scene scene = new Scene(grid, 350, 440);
        
        // 載入 CSS 檔案
        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

        stage.setTitle("JavaFX BMI 計算器");
        stage.setScene(scene);
        stage.show();

    }
        /**
     * 讀取輸入，交給 BMI 物件計算，再把結果顯示在畫面上
     */
    private void calculateBMI() {
        // 先移除上一次的結果樣式
        resultText.getStyleClass().removeAll("result-normal", "result-error");
        try {
            // 1. 讀取輸入 (BMI 類別的身高、體重是整數)
            int height = Integer.parseInt(heightField.getText()); // 身高 (公分)
            int weight = Integer.parseInt(weightField.getText()); // 體重 (公斤)

            // 檢查輸入是否合法 (身高和體重必須大於 0)
            if (height <= 0 || weight <= 0) {
                resultText.setText("請輸入大於 0 的數字！");
                resultText.getStyleClass().add("result-error");
                return;
            }

            // 2. 把身高、體重交給 BMI 物件
            bmi.setHeight(height);
            bmi.setWeight(weight);

            // 3. 向 BMI 物件拿結果：getBmi() 算數值，suggest() 給評語
            String result = String.format("您的 BMI 值: %.1f\n(%s)", bmi.getBmi(), bmi.suggest());
            resultText.setText(result);
            resultText.getStyleClass().add("result-normal");

        } catch (NumberFormatException e) {
            // 輸入的不是整數 (例如空白、文字或 170.5)
            resultText.setText("請輸入整數！");
            resultText.getStyleClass().add("result-error");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
