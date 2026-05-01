package application;
//MASA AHMAD
//1231024
public class AVLTreeNode {

    WORD element;
    AVLTreeNode left;
    AVLTreeNode right;
    int height;

    public AVLTreeNode(WORD element) {
        this.element = element;
        this.left = null;
        this.right = null;
        this.height = 0;
    }
}

