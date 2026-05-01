package application;
//MASA AHMAD
//1231024
import java.io.File;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class FxTranslateWindow {

    private Stage stage;
    private boolean loaded = false;

    public FxTranslateWindow(DictionaryManager MANAGRDIC) {

        stage = new Stage();
        stage.setTitle("Translate Text");

        Label FILLBL = new Label("No file loaded");

        Button LODFIL = new Button("Load Dictionary File");
        LODFIL.setOnAction(e -> {
            FileChooser FILCHSR = new FileChooser();
            File FILE = FILCHSR.showOpenDialog(null);
            if (FILE != null) {
            	MANAGRDIC.loadFromFile(FILE);
                FILLBL.setText("Loaded: " + FILE.getName());
                loaded = true;
            }
        });

        TextArea INPTTXTAREA = new TextArea();
        INPTTXTAREA.setPromptText("Enter text here...");

        RadioButton engToAr = new RadioButton("English → Arabic");
        RadioButton arToEng = new RadioButton("Arabic → English");

        ToggleGroup tg = new ToggleGroup();
        engToAr.setToggleGroup(tg);
        arToEng.setToggleGroup(tg);
        engToAr.setSelected(true);

        Button translate = new Button("Translate");

        TextArea output = new TextArea();
        output.setEditable(false);

        translate.setOnAction(e -> {
            if (!loaded) {
                alert("Please load dictionary file first");
                return;
            }

            String[] words = INPTTXTAREA.getText().trim().split(" ");
            StringBuilder result = new StringBuilder();

            for (String w : words) {
                WORD word = engToAr.isSelected()? MANAGRDIC.searchEnglish(w) : MANAGRDIC.searchArabic(w);

                result.append(
                        word != null? (engToAr.isSelected()? word.getArabicMeaning(): word.getWord()) : w
                ).append(" ");  
            }
            output.setText(result.toString());
        });

        VBox VBBX = new VBox(10,LODFIL,FILLBL,INPTTXTAREA, engToAr, arToEng,translate,  output
        );

        VBBX.setPadding(new Insets(15));

        Scene scene = new Scene(VBBX, 500, 520);
        stage.setScene(scene);

    }

    private void alert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    }

    public void show() {
        stage.show();
    }
}
