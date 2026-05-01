package application;
//MASA AHMAD
//1231024
import java.io.File;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class FxRandomSentenceWindow {

    private Stage stage;

    public FxRandomSentenceWindow(DictionaryManager MNGR) {

        stage = new Stage();
        stage.setTitle("Generate Random Sentences");

        RadioButton ENG = new RadioButton("English");
        RadioButton ARB = new RadioButton("Arabic");

        ToggleGroup TGGLGROP = new ToggleGroup();
        ENG.setToggleGroup(TGGLGROP);
        ARB.setToggleGroup(TGGLGROP);
        ENG.setSelected(true);

        TextField COUNT = new TextField();
        COUNT.setPromptText("Number of sentences");

        Button GENRTE = new Button("Generate");

        TextArea OUTPUT = new TextArea();
        OUTPUT.setEditable(false);

        Button SAVE = new Button("Save To File");

        GENRTE.setOnAction(e -> {
            try {
                int INTGER = Integer.parseInt(COUNT.getText());
                List<String> SNTNCS =
                		MNGR.generateRandomSentences(ENG.isSelected(), INTGER);

                String TXT = "";
                for (String STRG : SNTNCS) {
                	TXT += STRG + "\n";
                }

                OUTPUT.setText(TXT);

            } catch (Exception EXCPTN) {
                new Alert(Alert.AlertType.ERROR, "Enter a valid number").show();
            }
        });


        SAVE.setOnAction(e -> {
            FileChooser FILCHSR = new FileChooser();
            File FILEE = FILCHSR.showSaveDialog(null);
            if (FILEE != null) {
                try {
                    PrintWriter PRNTTR =new PrintWriter(FILEE, StandardCharsets.UTF_8);
                    PRNTTR.print(OUTPUT.getText());
                    PRNTTR.close();
                } catch (Exception EXCPTN) {
                	EXCPTN.printStackTrace();
                }
            }
        });

        VBox root = new VBox(10,ENG, ARB, COUNT,GENRTE,OUTPUT,SAVE);
        root.setPadding(new Insets(15));
        stage.setScene(new Scene(root, 500, 450));
    }

    public void show() {
        stage.show();
    }
}
