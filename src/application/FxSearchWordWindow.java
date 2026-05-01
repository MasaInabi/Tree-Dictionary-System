package application;
//MASA AHMAD
//1231024
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class FxSearchWordWindow {

    private Stage stage;

    public FxSearchWordWindow(DictionaryManager manager) {

        stage = new Stage();
        stage.setTitle("Search Word");

        TextField INPT = new TextField();
        INPT.setPromptText("Enter word...");

        RadioButton ENGRADBTN = new RadioButton("English");
        RadioButton ARBRADBTN = new RadioButton("Arabic");

        ToggleGroup TGGLGRB = new ToggleGroup();
        ENGRADBTN.setToggleGroup(TGGLGRB);
        ARBRADBTN.setToggleGroup(TGGLGRB);
        ENGRADBTN.setSelected(true);

        TextArea RSLT = new TextArea();
        RSLT.setEditable(false);

        Button SRCH = new Button("Search");

        SRCH.setOnAction(e -> {
            String text = INPT.getText().trim();
            if (text.isEmpty()) return;

            WORD WRD = ENGRADBTN.isSelected()
                    ? manager.searchEnglish(text)
                    : manager.searchArabic(text);

            if (WRD == null) {
                RSLT.setText(
                		ENGRADBTN.isSelected()
                                ? "Word not found"
                                : "الكلمة غير موجودة"
                );
            } else {
                RSLT.setText( "Word: " + WRD.getWord() + "\nEnglish Meaning: " + WRD.getEnglishMeaning() + "\nArabic Meaning: " + WRD.getArabicMeaning() +"\nExample: " + WRD.getExample() +"\nType: " + WRD.getType()
                );
            }
        });

        VBox root = new VBox(10, INPT, ENGRADBTN, ARBRADBTN, SRCH, RSLT);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 450, 400);
        stage.setScene(scene);
        }

    public void show() {
        stage.show();
    }
}
