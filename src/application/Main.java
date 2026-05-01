package application;
//MASA AHMAD
//1231024
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        DictionaryManager manager = new DictionaryManager();
        new FxDictionaryMainWindow(manager).show();
    }

    public static void main(String[] args) {
        launch();
    }
}
