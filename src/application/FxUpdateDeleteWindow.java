package application;
//MASA AHMAD
//1231024
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class FxUpdateDeleteWindow {

    private Stage stage;

    public FxUpdateDeleteWindow(DictionaryManager manager) {

        stage = new Stage();
        stage.setTitle("Update / Delete Word");

        TextField WRD = new TextField();
        TextField ENG = new TextField();
        TextField ARB = new TextField();
        TextField EX = new TextField();
        TextField TYP = new TextField();

        Button LOD = new Button("Load");
        Button UBDT = new Button("Update");
        Button DLTE = new Button("Delete");

        LOD.setOnAction(e -> {
            WORD w = manager.searchEnglish(WRD.getText().trim());
            if (w == null) {
                alert("Word not found");
                return;
            }
            ENG.setText(w.getEnglishMeaning());
            ARB.setText(w.getArabicMeaning());
            EX.setText(w.getExample());
            TYP.setText(w.getType());
        });

        UBDT.setOnAction(e -> {
            boolean UPDATOK = manager.updateWord(
                    WRD.getText().trim(),
                    ENG.getText(),
                    ARB.getText(),
                    EX.getText(),
                    TYP.getText()
            );
            alert(UPDATOK ? "Word updated successfully" : "Word not found");
        });

        DLTE.setOnAction(e -> {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                    "Are you sure you want to delete this word?",
                    ButtonType.YES, ButtonType.NO);

            confirm.showAndWait();

            if (confirm.getResult() == ButtonType.YES) {
                boolean ok = manager.deleteWord(WRD.getText().trim());
                alert(ok ? "Word deleted" : "Word not found");
            }
        });

        GridPane GRDPNE = new GridPane();
        GRDPNE.setVgap(10);
        GRDPNE.setHgap(10);
        GRDPNE.setPadding(new Insets(20));

        GRDPNE.addRow(0, new Label("Word (English)"), WRD);
        GRDPNE.addRow(1, new Label("English Meaning"), ENG);
        GRDPNE.addRow(2, new Label("Arabic Meaning"), ARB);
        GRDPNE.addRow(3, new Label("Example"), EX);
        GRDPNE.addRow(4, new Label("Type"), TYP);
        GRDPNE.addRow(5, LOD, UBDT, DLTE);

        Scene scene = new Scene(GRDPNE, 460, 320);
        stage.setScene(scene);
    }

    private void alert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    }

    public void show() {
        stage.show();
    }
}
