package application;
//MASA AHMAD
//1231024
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class DictionaryManager {

    private LetterLinkedList LETTERS = new LetterLinkedList();
    private File CURRENTFILD;

    public LetterLinkedList getLetters() {
        return LETTERS;
    }

    public boolean addWord(WORD WORDTOADD) {
        char CHARC = Character.toUpperCase(WORDTOADD.getWord().charAt(0));
        LetterNode NODELET = LETTERS.getLetterNode(CHARC);

        if (NODELET.tree.search(WORDTOADD.getWord()) != null)
            return false;

        NODELET.tree.insert(WORDTOADD);
        return true;
    }

    public boolean addWordAndSave(WORD WORDTOADDANDSAVE) {
        boolean ADDWORD = addWord(WORDTOADDANDSAVE);
        if (ADDWORD && CURRENTFILD != null)
            saveToFile(CURRENTFILD);
        return ADDWORD;
    }

    public WORD searchEnglish(String WORDSEARCHENGLSH) {
        if (WORDSEARCHENGLSH == null || WORDSEARCHENGLSH.isEmpty())
        	return null;
        char CHARC = Character.toUpperCase(WORDSEARCHENGLSH.charAt(0));
        LetterNode NODELETT = LETTERS.getLetterNode(CHARC);
        if (NODELETT == null) 
        	return null;
        return NODELETT.tree.search(WORDSEARCHENGLSH);
    }

    public WORD searchArabic(String ARABICSEARCH) {
        LetterNode CURRNT = LETTERS.getFront();
        while (CURRNT != null) {
            WORD WORDTOSERCHARAB = searchArabicRec(CURRNT.tree.root, ARABICSEARCH);
            if (WORDTOSERCHARAB != null) return WORDTOSERCHARAB;
            CURRNT = CURRNT.next;
        }
        return null;
    }

    private WORD searchArabicRec(AVLTreeNode TREEARAB, String ARABSEARCHSTRG) {
        if (TREEARAB == null) return null;

        WORD left = searchArabicRec(TREEARAB.left, ARABSEARCHSTRG);
        if (left != null) return left;

        if (TREEARAB.element.getArabicMeaning().equals(ARABSEARCHSTRG))
            return TREEARAB.element;

        return searchArabicRec(TREEARAB.right, ARABSEARCHSTRG);
    }

    public boolean updateWord(String WORD, String ENG,String ARB, String EX, String TYPE) {

        WORD WORDSEARCHENGLSH = searchEnglish(WORD);
        if (WORDSEARCHENGLSH== null) return false;

        WORDSEARCHENGLSH.setEnglishMeaning(ENG);
        WORDSEARCHENGLSH.setArabicMeaning(ARB);
        WORDSEARCHENGLSH.setExample(EX);
        WORDSEARCHENGLSH.setType(TYPE);

        if (CURRENTFILD != null)
            saveToFile(CURRENTFILD);

        return true;
    }

    public boolean deleteWord(String WORDDLTE) {
        char CHARC = Character.toUpperCase(WORDDLTE.charAt(0));
        LetterNode NODELETTR = LETTERS.getLetterNode(CHARC);

        if (NODELETTR.tree.search(WORDDLTE) == null)
            return false;

        NODELETTR.tree.delete(WORDDLTE);

        if (CURRENTFILD != null)
            saveToFile(CURRENTFILD);

        return true;
    }

    public int loadFromFile(File FILE) {
    	CURRENTFILD = FILE;
        int count = 0;

        try {
            Scanner SCNR = new Scanner( FILE, StandardCharsets.UTF_8);
            while (SCNR.hasNextLine()) {
                String[] STRG = SCNR.nextLine().split(";");
                if (STRG.length == 5) {
                    WORD WORDFILEE = new WORD(
                    		STRG[0].trim(),
                    		STRG[1].trim(),
                    		STRG[2].trim(),
                    		STRG[3].trim(),
                    		STRG[4].trim());
                    
                    if (addWord(WORDFILEE)) 
                    	count++;
                }
            }
            SCNR.close();
        } catch (Exception EXCPN) {
        	EXCPN.printStackTrace();
        }
        return count;
    }

    public void saveToFile(File file) {
        try {
            PrintWriter PRNTWRITR = new PrintWriter(
                    new OutputStreamWriter(
                            new FileOutputStream(file),
                            StandardCharsets.UTF_8
                    )
            );
            saveREC(LETTERS.getFront(), PRNTWRITR);
            PRNTWRITR.close();
        } catch (Exception EXCPTN) {
        	EXCPTN.printStackTrace();
        }
    }

    private void saveREC(LetterNode NODELETT, PrintWriter PRNTWRITR) {
        if (NODELETT == null) return;
        saveTreeRec(NODELETT.tree.root, PRNTWRITR);
        saveREC(NODELETT.next, PRNTWRITR);
    }

    private void saveTreeRec(AVLTreeNode TREAVLNDE, PrintWriter PRNTW) {
        if (TREAVLNDE != null) {
            saveTreeRec(TREAVLNDE.left, PRNTW);
            PRNTW.println(
            		TREAVLNDE.element.getWord() + ";" +
            		TREAVLNDE.element.getEnglishMeaning() + ";" +
            		TREAVLNDE.element.getArabicMeaning() + ";" +
            		TREAVLNDE.element.getExample() + ";" +
            		TREAVLNDE.element.getType()
            );
            saveTreeRec(TREAVLNDE.right, PRNTW);
        }
    }


    private void collectWords(AVLTreeNode TREEAVL,List<WORD> NOUN, List<WORD> VERB) {
        if (TREEAVL == null) 
        	return;

        collectWords(TREEAVL.left, NOUN, VERB);

        if (TREEAVL.element.getType().equalsIgnoreCase("Noun"))
        	NOUN.add(TREEAVL.element);
        else if (TREEAVL.element.getType().equalsIgnoreCase("Verb"))
        	VERB.add(TREEAVL.element);

        collectWords(TREEAVL.right, NOUN, VERB);
    }

    public List<String> generateRandomSentences(boolean ENGLSH, int COUNT) {

        List<WORD> nouns = new ArrayList<>();
        List<WORD> verbs = new ArrayList<>();

        LetterNode CURRNT = LETTERS.getFront();
        while (CURRNT != null) {
            collectWords(CURRNT.tree.root, nouns, verbs);
            CURRNT = CURRNT.next;
        }

        List<String> SENTNCS = new ArrayList<>();
        if (nouns.isEmpty() || verbs.isEmpty())
        	return SENTNCS;

        Random RAND= new Random();

        for (int i = 0; i < COUNT; i++) {
            WORD subject = nouns.get(RAND.nextInt(nouns.size()));
            WORD object  = nouns.get(RAND.nextInt(nouns.size()));
            WORD verb    = verbs.get(RAND.nextInt(verbs.size()));

            if (ENGLSH) {
            	SENTNCS.add(
                        subject.getWord() + " " +
                        verb.getWord() + " " +
                        object.getWord());
            } else {
            	SENTNCS.add( verb.getArabicMeaning() + " " +subject.getArabicMeaning() + " " + object.getArabicMeaning()
                );
            }
        }
        return SENTNCS;
    }
}
