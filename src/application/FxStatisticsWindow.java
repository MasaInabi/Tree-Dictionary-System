package application;
//MASA AHMAD
//1231024
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class FxStatisticsWindow {

    private Stage stage;

    public FxStatisticsWindow(DictionaryManager MANAGDIC) {

        stage = new Stage();
        stage.setTitle("Statistics & Reports");

        TextArea OUTPUT = new TextArea();
        OUTPUT.setEditable(false);
        

        TextField letterField = new TextField();
        letterField.setPromptText("Enter Letter (A-Z)");
        letterField.setMaxWidth(150);

        Button COUNTLETTR = new Button("1) Count Words In Each Letter");
        Button COUNTTYPE = new Button("2) Count Word Types");
        Button PRNT = new Button("3) Print Words For One Letter");
        Button PRNTALL = new Button("4) Print All Words");
        Button HEIGHT = new Button("5) Tree Height");

        COUNTLETTR.setOnAction(e -> {
            String TXTSTRG = "";
            int TOTAL = 0;

            LetterNode NODELETT = MANAGDIC.getLetters().getFront();
            while (NODELETT != null) {
                int CUNTT = countNodes(NODELETT.tree.root);
                TXTSTRG += "Letter " + NODELETT.letter + ": " + CUNTT + " words\n";
                TOTAL += CUNTT;
                NODELETT = NODELETT.next;
            }

            TXTSTRG += "\nTotal: " + TOTAL + " words";
            OUTPUT.setText(TXTSTRG);
        });

        COUNTTYPE.setOnAction(e -> {

            int nouns = 0;
            int verbs = 0;
            int adjectives = 0;
            int others = 0;

            LetterNode NODELETT = MANAGDIC.getLetters().getFront();
            while (NODELETT != null) {
                int[] result = countTypesRec(NODELETT.tree.root);
                nouns += result[0];
                verbs += result[1];
                adjectives += result[2];
                others += result[3];
                NODELETT = NODELETT.next;
            }

            String TXTSTRG = "";
            TXTSTRG += "Nouns: " + nouns + "\n";
            TXTSTRG += "Verbs: " + verbs + "\n";
            TXTSTRG += "Adjectives: " + adjectives + "\n";
            TXTSTRG += "Others: " + others + "\n";

            OUTPUT.setText(TXTSTRG);
        });

        PRNT.setOnAction(e -> {

            String SRG = letterField.getText();

            if (SRG == null || SRG.isEmpty()) {
                OUTPUT.setText("Please enter a letter (A-Z).");
                return;
            }

            char CHARC = Character.toUpperCase(SRG.charAt(0));
            LetterNode node = MANAGDIC.getLetters().getLetterNode(CHARC);

            if (node == null || node.tree.root == null) {
                OUTPUT.setText("No words for letter " + CHARC);
            } else {
                String TXTSTRG = "";
                TXTSTRG = printTreeRec(node.tree.root, TXTSTRG);
                OUTPUT.setText(TXTSTRG);
            }
        });

        PRNTALL.setOnAction(e -> {
            String TXTSTRG = "";
            LetterNode node = MANAGDIC.getLetters().getFront();
            while (node != null) {
            	TXTSTRG = printTreeRec(node.tree.root, TXTSTRG);
                node = node.next;
            }
            OUTPUT.setText(TXTSTRG);
        });

        HEIGHT.setOnAction(e -> {
            String TXTSTG = "";
            LetterNode node = MANAGDIC.getLetters().getFront();
            while (node != null) {
            	TXTSTG += "Letter " + node.letter +" Tree Height: " + node.tree.getHeight() + "\n";
                node = node.next;
            }
            OUTPUT.setText(TXTSTG);
        });

        VBox BOTTNS = new VBox(10,letterField, PRNT, COUNTLETTR, COUNTTYPE, PRNTALL, HEIGHT );
        BOTTNS.setAlignment(Pos.CENTER_LEFT);

        HBox HBXBTNOUT = new HBox(15, BOTTNS, OUTPUT);
        HBXBTNOUT.setPadding(new Insets(15));

        Scene scene = new Scene(HBXBTNOUT, 750, 450);
        stage.setScene(scene);
    }


    private int countNodes(AVLTreeNode TRECONTNDE) {
        if (TRECONTNDE == null) return 0;
        return 1 + countNodes(TRECONTNDE.left) + countNodes(TRECONTNDE.right);
    }

    private int[] countTypesRec(AVLTreeNode t) {
        int[] ARR = new int[4];
        if (t == null)
        	return ARR;

        int[] LFT = countTypesRec(t.left);
        int[] right = countTypesRec(t.right);

        for (int i = 0; i < 4; i++)
        	ARR[i] = LFT[i] + right[i];

        String type = t.element.getType().toLowerCase();
        if (type.equals("noun"))
        	ARR[0]++;
        else if (type.equals("verb"))
        	ARR[1]++;
        else if (type.equals("adjective"))
        	ARR[2]++;
        else
        	ARR[3]++;

        return ARR;
    }

    private String printTreeRec(AVLTreeNode TREPRNT, String TXT) {
        if (TREPRNT == null)
        	return TXT;

        TXT = printTreeRec(TREPRNT.left, TXT);
        TXT += TREPRNT.element.getWord() + " - " +
        		TREPRNT.element.getEnglishMeaning() + " - " +
        		TREPRNT.element.getArabicMeaning() + "\n";
        TXT = printTreeRec(TREPRNT.right, TXT);

        return TXT;
    }

    public void show() {
        stage.show();
    }
}
