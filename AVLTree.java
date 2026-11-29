
import java.util.Vector;

public class AVLTree {
    private AVLNode root;

    public AVLTree() {
        root = null;
    }

    public void insert(int key) {
        root = insert_rec(root, key);
    }

    public void remove(int key) {
        root = remove_rec(root, key);
    }

    public boolean contains(int key) {
        AVLNode current = root;

        while (current != null) {
            if (key == current.key) {
                return true;
            } else if (key < current.key) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return false;
    }

    // Traversia em ordem, usada para obter os nós da árvore em ordem crescente
    public Vector<Integer> inOrder() {
        Vector<Integer> val = new Vector<>();
        inOrderRec(root, val);
        return val;
    }

    public void showTree() {
        System.out.println("--------------------------");
        showTreeRec(root, 0);
        System.out.println("--------------------------");
    }

    private int height(AVLNode N) {
        if (N == null)
            return 0;
        return N.height;
    }

    private AVLNode rightRotate(AVLNode y) {
        AVLNode lChild = y.left;
        AVLNode tmp = lChild.right;

        lChild.right = y;
        y.left = tmp;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        lChild.height = Math.max(height(lChild.left), height(lChild.right)) + 1;

        return lChild;
    }

    private AVLNode leftRotate(AVLNode y) {
        AVLNode rChild = y.right;
        AVLNode tmp = rChild.left;

        rChild.left = y;
        y.right = tmp;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        rChild.height = Math.max(height(rChild.left), height(rChild.right)) + 1;

        return rChild;
    }

    private int balanceFactor(AVLNode N) {
        if (N == null)
            return 0;
        return height(N.left) - height(N.right);
    }

    private AVLNode insert_rec(AVLNode N, int key) {
        if (N == null)
            return new AVLNode(key);

        if (key < N.key)
            N.left = insert_rec(N.left, key);
        else if (key > N.key)
            N.right = insert_rec(N.right, key);
        else
            return N;

        N.height = Math.max(height(N.left), height(N.right)) + 1;

        int balance = balanceFactor(N);

        // Rotações direita e esquerda simples
        if (balance > 1 && key < N.left.key)
            return rightRotate(N);

        if (balance < -1 && key > N.right.key)
            return leftRotate(N);

        // Rotações duplas
        if (balance > 1 && key > N.left.key) {
            N.left = leftRotate(N.left);
            return rightRotate(N);
        }

        if (balance < -1 && key < N.right.key) {
            N.right = rightRotate(N.right);
            return leftRotate(N);
        }

        return N;
    }

    private AVLNode remove_rec(AVLNode N, int key) {
        if (N == null)
            return N;

        if (key < N.key)
            N.left = remove_rec(N.left, key);
        else if (key > N.key)
            N.right = remove_rec(N.right, key);
        else {
            if (N.left == null || N.right == null) {
                AVLNode tmp = (N.left != null) ? N.left : N.right;

                N = tmp;
            } else {
                AVLNode tmp = minValueNode(N.right);

                N.key = tmp.key;

                N.right = remove_rec(N.right, tmp.key);
            }
        }

        if (N == null)
            return N;

        N.height = Math.max(height(N.left), height(N.right)) + 1;

        int balance = balanceFactor(N);

        if (balance > 1 && balanceFactor(N.left) >= 0) {
            return rightRotate(N);
        }

        if (balance > 1 && balanceFactor(N.left) < 0) {
            N.left = leftRotate(N.left);
            return rightRotate(N);
        }

        if (balance < -1 && balanceFactor(N.right) <= 0) {
            return leftRotate(N);
        }

        if (balance < -1 && balanceFactor(N.right) > 0) {
            N.right = rightRotate(N.right);
            return leftRotate(N);
        }

        return N;

    }

    private void inOrderRec(AVLNode N, Vector<Integer> val) {
        if (N == null)
            return;
        inOrderRec(N.left, val);
        val.add(N.key);
        inOrderRec(N.right, val);
    }

    private AVLNode minValueNode(AVLNode N) {
        AVLNode current = N;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    private void showTreeRec(AVLNode N, int depth){
        if (N != null) {
            showTreeRec(N.right, depth + 1);
            
            String indent = "   ".repeat(depth);

            System.out.println(indent + "|-" + N.key);

            showTreeRec(N.left, depth + 1);
        }
    } 

}