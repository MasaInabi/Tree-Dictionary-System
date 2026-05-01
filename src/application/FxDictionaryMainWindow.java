package application;
//MASA AHMAD
//1231024
import java.io.File;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class FxDictionaryMainWindow {

    private Stage stage;
    private DictionaryManager manager;

    public FxDictionaryMainWindow(DictionaryManager manager) {

        this.manager = manager;
        stage = new Stage();
        stage.setTitle("Dictionary System");

        Label title = new Label("Dictionary System");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: white;");

        HBox titleBox = new HBox(title);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(25));

        Button add = createButton("Add New Word");
        Button search = createButton("Search Word");
        Button update = createButton("Update / Delete Word");
        Button translate = createButton("Translate Text");
        Button random = createButton("Generate Random Sentences");
        Button load = createButton("Load From File");
        Button save = createButton("Save To File");
        Button statistics = createButton("Statistics & Reports");

        statistics.setOnAction(e ->
        new FxStatisticsWindow(manager).show()
);

        add.setOnAction(e -> new FxAddWordWindow(manager).show());
        search.setOnAction(e -> new FxSearchWordWindow(manager).show());
        update.setOnAction(e -> new FxUpdateDeleteWindow(manager).show());
        translate.setOnAction(e -> new FxTranslateWindow(manager).show());
        random.setOnAction(e -> new FxRandomSentenceWindow(manager).show());

        load.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            File file = fc.showOpenDialog(null);
            if (file != null) {
                int count = manager.loadFromFile(file);
                System.out.println(count + " words loaded");
            }
        });

        save.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            File file = fc.showSaveDialog(null);
            if (file != null) {
                manager.saveToFile(file);
                System.out.println("Dictionary saved");
            }
        });

        VBox center = new VBox(
                18,
                add,
                search,
                update,
                translate,
                statistics,
                random,
                load,
                save
        );
        center.setAlignment(Pos.CENTER);

        BorderPane root = new BorderPane();
        root.setTop(titleBox);
        root.setCenter(center);
        root.setStyle("-fx-background-color: #111111;");

        stage.setScene(new Scene(root, 600, 600));
    }

    private Button createButton(String text) {
        Button b = new Button(text);
        b.setPrefSize(250, 55);
        b.setStyle("-fx-background-color: #C77DFF; -fx-font-weight: bold;");
        return b;
    }

    public void show() {
        stage.show();
    }
}
