import javafx.application.Application;
import javafx.stage.Stage;

public class InvestmentApp extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage primaryStage) {
        InvestmentFrameJavaFX frame = new InvestmentFrameJavaFX();
        frame.start(primaryStage);
    }
}