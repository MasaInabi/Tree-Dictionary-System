package application;

// MASA AHMAD
// 1231024
public class AVLTree {

    AVLTreeNode root;

    public AVLTree() {
        root = null;
    }

    private int height(AVLTreeNode TRENDE) {
        return TRENDE == null ? -1 : TRENDE.height;
    }

    public int getHeight() {
        return height(root);
    }


    public void insert(WORD WORDTOINSERT) {
        root = insert(WORDTOINSERT, root);
    }

    private AVLTreeNode insert(WORD WORDTOINSERT, AVLTreeNode TREENDE) {
        if (TREENDE == null)
            return new AVLTreeNode(WORDTOINSERT);

        int cmp = WORDTOINSERT.getWord().compareToIgnoreCase(TREENDE.element.getWord());

        if (cmp < 0)
        	TREENDE.left = insert(WORDTOINSERT, TREENDE.left);
        else if (cmp > 0)
        	TREENDE.right = insert(WORDTOINSERT, TREENDE.right);
        else
            return TREENDE;

        return balANCE(TREENDE);
    }


    public WORD search(String WORDTOSERCH) {
        return search(WORDTOSERCH, root);
    }

    private WORD search(String WORDTOSERCH, AVLTreeNode TREENDE) {
        if (TREENDE == null) 
        	return null;

        int cmp = WORDTOSERCH.compareToIgnoreCase(TREENDE.element.getWord());

        if (cmp < 0)
        	return search(WORDTOSERCH, TREENDE.left);
        if (cmp > 0) 
        	return search(WORDTOSERCH, TREENDE.right);
        return TREENDE.element;
    }


    public void delete(String WORDTODLTE) {
        root = delete(WORDTODLTE, root);
    }

    private AVLTreeNode delete(String WORDTODLTE, AVLTreeNode TREENDE) {
        if (TREENDE == null)
        	return null;

        int cmp = WORDTODLTE.compareToIgnoreCase(TREENDE.element.getWord());

        if (cmp < 0)
        	TREENDE.left = delete(WORDTODLTE, TREENDE.left);
        else if (cmp > 0)
        	TREENDE.right = delete(WORDTODLTE, TREENDE.right);
        else {
            if (TREENDE.left != null && TREENDE.right != null) {
                AVLTreeNode min = findMIN(TREENDE.right);
                TREENDE.element = min.element;
                TREENDE.right = delete(min.element.getWord(), TREENDE.right);
            } else
            	TREENDE = (TREENDE.left != null) ? TREENDE.left : TREENDE.right;
        }
        return balANCE(TREENDE);
    }

    private AVLTreeNode findMIN(AVLTreeNode TREENDE) {
        while (TREENDE.left != null)
        	TREENDE = TREENDE.left;
        return TREENDE;
    }


    private AVLTreeNode balANCE(AVLTreeNode TREENDE) {
        if (TREENDE == null) 
        	return null;

        if (height(TREENDE.left) - height(TREENDE.right) == 2) {
            if (height(TREENDE.left.left) >= height(TREENDE.left.right))
            	TREENDE = rotateWithLeftChild(TREENDE);
            else
            	TREENDE = doubleWithLeftChild(TREENDE);
        } else if (height(TREENDE.right) - height(TREENDE.left) == 2) {
            if (height(TREENDE.right.right) >= height(TREENDE.right.left))
            	TREENDE = rotateWithRightChild(TREENDE);
            else
            	TREENDE = doubleWithRightChild(TREENDE);
        }

        TREENDE.height = Math.max(height(TREENDE.left), height(TREENDE.right)) + 1;
        return TREENDE;
    }

    private AVLTreeNode rotateWithLeftChild(AVLTreeNode k2WITHLFTCHLD) {
        AVLTreeNode k1AVLTreeNode = k2WITHLFTCHLD.left;
        k2WITHLFTCHLD.left = k1AVLTreeNode.right;
        k1AVLTreeNode.right = k2WITHLFTCHLD;
        return k1AVLTreeNode;
    }

    private AVLTreeNode rotateWithRightChild(AVLTreeNode k1RTATWTHRITCHLD) {
        AVLTreeNode k2AVLTreeNDE = k1RTATWTHRITCHLD.right;
        k1RTATWTHRITCHLD.right = k2AVLTreeNDE.left;
        k2AVLTreeNDE.left = k1RTATWTHRITCHLD;
        return k2AVLTreeNDE;
    }

    private AVLTreeNode doubleWithLeftChild(AVLTreeNode k3DUBLWTHLFTCHLD) {
    	k3DUBLWTHLFTCHLD.left = rotateWithRightChild(k3DUBLWTHLFTCHLD.left);
        return rotateWithLeftChild(k3DUBLWTHLFTCHLD);
    }

    private AVLTreeNode doubleWithRightChild(AVLTreeNode k1DUBLWTHLFTCHLD) {
    	k1DUBLWTHLFTCHLD.right = rotateWithLeftChild(k1DUBLWTHLFTCHLD.right);
        return rotateWithRightChild(k1DUBLWTHLFTCHLD);
    }


    public void inorderPRNTT() {
    	inorderPRNT(root);
    }

    private void inorderPRNT(AVLTreeNode TREINORDERPRNT) {
        if (TREINORDERPRNT != null) {
        	inorderPRNT(TREINORDERPRNT.left);
            System.out.println(TREINORDERPRNT.element);
            inorderPRNT(TREINORDERPRNT.right);
        }
    }
}

