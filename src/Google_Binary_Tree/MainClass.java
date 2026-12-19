package Google_Binary_Tree;

public class MainClass {
    public static void main(String[] args) {

        Node n1 = new Node(1);
        Node n2 = new Node(4);
        Node n3 = new Node(2);
        Node n4 = new Node(3);
        Node n5 = new Node(7);
        Node n6 = new Node(5);

        Node root = n1; // root node

        n1.left = n2;
        n1.right = n3;
        n2.left = n4;
        n2.right = n5;
        n3.left = n6;

        inorder(root);
        System.out.println();
        preorder(root);
        System.out.println();
        postorder(root);
    }

    static void inorder(Node root) {
        // using recursion
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    static void preorder(Node root) {
        // using recursion
        if (root == null) {
            return;
        }
        // Node -> Left -> Right
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    static void postorder(Node root) {
        // using recursion
        if (root == null) {
            return;
        }
        // Left -> Right -> Node
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

}

class Node {
    int data;

    Node left;
    Node right;

    public Node(int  data) {
        this.data = data;
    }
}