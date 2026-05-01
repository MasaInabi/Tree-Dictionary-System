package application;
//MASA AHMAD
//1231024
public class LetterLinkedList {

    private LetterNode front;

    public LetterLinkedList() {
        front = new LetterNode('A');
        LetterNode current = front;

        for (char c = 'B'; c <= 'Z'; c++) {
            current.next = new LetterNode(c);
            current = current.next;
        }
    }

    public LetterNode getLetterNode(char c) {
        LetterNode current = front;
        while (current != null) {
            if (current.letter == c)
                return current;
            current = current.next;
        }
        return null;
    }
   


    public LetterNode getFront() {
        return front;
    }

    public boolean isEmpty() {
        return front == null;
    }
}
