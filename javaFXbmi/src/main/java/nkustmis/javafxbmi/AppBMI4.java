package nkustmis.javafxbmi;

import java.util.Random;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AppBMI4 extends Application {

    private static final int DEFAULT_MIN = 1;
    private static final int DEFAULT_MAX = 100;

    // 宣告 UI 元件
    private Text titleText;          // 標題（預設 "?"）
    private Label rangeLabel;        // 目前密碼範圍提示
    private Slider guessSlider;      // 猜測數字拉動條
    private Label selectedValueLabel; // 顯示目前拉動條選到的數字
    private Button confirmButton;    // 確認按鈕
    private Button restartButton;    // 重新開始按鈕
    private Text resultText;         // 顯示猜測提示或結果的文字

    // 終極密碼遊戲狀態
    private final Random random = new Random();
    private int secretNumber;
    private int minRange;
    private int maxRange;
    private int guessCount;
    private boolean gameOver;

    @Override
    public void start(Stage stage) {
        // --- 1. 設定 GridPane 容器 ---
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setPadding(new Insets(25, 25, 25, 25));
        grid.setId("mainGrid");

        // --- 2. 建立 UI 元件並加入到 GridPane ---

        // 標題（預設 "?"）
        titleText = new Text("?");
        titleText.setId("titleText");
        titleText.setStyle("-fx-font-size: 48px; -fx-font-weight: bold;");
        grid.add(titleText, 0, 0, 2, 1);
        GridPane.setHalignment(titleText, javafx.geometry.HPos.CENTER);

        // 目前範圍提示
        rangeLabel = new Label("密碼範圍：1 ~ 100");
        rangeLabel.getStyleClass().add("label-default");
        grid.add(rangeLabel, 0, 1, 2, 1);

        // 拉動條 (Slider)
        guessSlider = new Slider(DEFAULT_MIN, DEFAULT_MAX, 50);
        guessSlider.setShowTickMarks(true);
        guessSlider.setShowTickLabels(true);
        guessSlider.setMajorTickUnit(25);
        guessSlider.setMinorTickCount(4);
        guessSlider.setBlockIncrement(1);
        guessSlider.setPrefWidth(220);

        // 顯示目前拉動條數值
        selectedValueLabel = new Label("目前選擇：50");
        selectedValueLabel.getStyleClass().add("label-default");

        // 拖曳拉動條時即時更新數值（四捨五入為整數）
        // 1. 監聽器加上範圍保護，避免超出 minRange ~ maxRange 或變成 0
        guessSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            int val = (int) Math.round(newVal.doubleValue());
            if (val < minRange) {
                val = minRange;
                guessSlider.setValue(val);
            } else if (val > maxRange) {
                val = maxRange;
                guessSlider.setValue(val);
            }
            selectedValueLabel.setText("目前選擇：" + val);
        });

        grid.add(selectedValueLabel, 0, 2, 2, 1);
        grid.add(guessSlider, 0, 3, 2, 1);

        // 確認按鈕與重新開始按鈕
        confirmButton = new Button("確認");
        confirmButton.setId("calcButton");
        confirmButton.setOnAction(e -> handleConfirm());

        restartButton = new Button("重新開始");
        restartButton.setOnAction(e -> initGame());

        HBox buttonBox = new HBox(12, confirmButton, restartButton);
        buttonBox.setAlignment(Pos.CENTER);
        grid.add(buttonBox, 0, 4, 2, 1);

        // 結果文字
        resultText = new Text("請拖曳拉動條選擇數字，再按「確認」");
        resultText.setId("resultText");
        grid.add(resultText, 0, 5, 2, 1);

        // 初始化遊戲狀態
        initGame();

        // --- 3. 設定 Scene 和 Stage ---
        Scene scene = new Scene(grid, 350, 440);

        // 若有 style.css 才載入，避免找不到檔案造成例外
        var cssUrl = getClass().getResource("/css/style.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        stage.setTitle("JavaFX 終極密碼");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * 初始化或重新開始終極密碼遊戲
     */
    private void initGame() {
        minRange = DEFAULT_MIN;
        maxRange = DEFAULT_MAX;
        secretNumber = random.nextInt(maxRange - minRange + 1) + minRange;
        guessCount = 0;
        gameOver = false;

        titleText.setText("?");
        rangeLabel.setText(String.format("密碼範圍：%d ~ %d", minRange, maxRange));

        guessSlider.setDisable(false);
        confirmButton.setDisable(false);

        guessSlider.setMin(minRange);
        guessSlider.setMax(maxRange);
        int mid = (minRange + maxRange) / 2;
        guessSlider.setValue(mid);
        selectedValueLabel.setText("目前選擇：" + mid);

        resultText.getStyleClass().removeAll("result-normal", "result-error");
        resultText.setText("新局開始！請猜一個數字");
    }

    /**
     * 處理「確認」按鈕點擊事件
     */
    private void handleConfirm() {
        if (gameOver) {
            return;
        }

        int guess = (int) Math.round(guessSlider.getValue());
        guessCount++;

        resultText.getStyleClass().removeAll("result-normal", "result-error");

        if (guess == secretNumber) {
            gameOver = true;
            titleText.setText(String.valueOf(secretNumber));
            guessSlider.setDisable(true);
            confirmButton.setDisable(true);
            resultText.setText(String.format("恭喜猜中！答案是 %d（共猜 %d 次）", secretNumber, guessCount));
            resultText.getStyleClass().add("result-normal");
        } else if (guess < secretNumber) {
            // 猜太小，提高下界
            minRange = Math.min(guess + 1, maxRange);
            updateRangeAndSlider();
            resultText.setText(String.format("太小了！範圍縮小為 %d ~ %d", minRange, maxRange));
            resultText.getStyleClass().add("result-error");
        } else {
            // 猜太大，降低上界
            maxRange = Math.max(guess - 1, minRange);
            updateRangeAndSlider();
            resultText.setText(String.format("太大了！範圍縮小為 %d ~ %d", minRange, maxRange));
            resultText.getStyleClass().add("result-error");
        }
    }

    /**
     * 每次猜錯後更新範圍顯示與拉動條上下限
     */
    private void updateRangeAndSlider() {
        rangeLabel.setText(String.format("密碼範圍：%d ~ %d", minRange, maxRange));
        guessSlider.setMin(minRange);
        guessSlider.setMax(maxRange);
        int mid = (minRange + maxRange) / 2;
        guessSlider.setValue(mid);
        selectedValueLabel.setText("目前選擇：" + mid);
    }

    public static void main(String[] args) {
        launch(args);
    }
}