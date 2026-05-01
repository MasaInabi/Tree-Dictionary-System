package application;
//MASA AHMAD
//1231024
public class LetterNode {

    char letter;
    AVLTree tree;
    LetterNode next;

    public LetterNode(char letter) {
        this.letter = letter;
        this.tree = new AVLTree();
        this.next = null;
    }
}

