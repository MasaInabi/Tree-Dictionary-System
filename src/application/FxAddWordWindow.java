package application;
//MASA AHMAD
//1231024
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class FxAddWordWindow {

    private Stage stage;

    public FxAddWordWindow(DictionaryManager DICMANGR) {

        stage = new Stage();
        stage.setTitle("Add New Word");

        TextField WRD = new TextField();
        TextField ENG = new TextField();
        TextField ARB = new TextField();
        TextField EX = new TextField();

        ComboBox<String> CMBXTYPEE = new ComboBox<>();
        CMBXTYPEE.getItems().addAll("Noun", "Verb", "Adjective");

        Button add = new Button("Add Word");

        add.setOnAction(e -> {
            WORD WRDD = new WORD(
                    WRD.getText().trim(),
                    ENG.getText().trim(),
                    ARB.getText().trim(),
                    EX.getText().trim(),
                    CMBXTYPEE.getValue()
            );

            boolean ok = DICMANGR.addWordAndSave(WRDD);
            alert(ok ? "Word added successfully" : "Word already exists");
        });

        GridPane GRDPNE = new GridPane();
        GRDPNE.setVgap(10);
        GRDPNE.setHgap(10);
        GRDPNE.setPadding(new Insets(20));

        GRDPNE.addRow(0, new Label("Word"), WRD);
        GRDPNE.addRow(1, new Label("English Meaning"), ENG);
        GRDPNE.addRow(2, new Label("Arabic Meaning"), ARB);
        GRDPNE.addRow(3, new Label("Example"), EX);
        GRDPNE.addRow(4, new Label("Type"), CMBXTYPEE);
        GRDPNE.add(add, 1, 5);

        Scene scene = new Scene(GRDPNE, 450, 350);
        stage.setScene(scene);
    }

    private void alert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    }

    public void show() {
        stage.show();
    }
}
