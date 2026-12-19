package Google_Binary_Tree;

public class BinaryTreeMin {

    public static void main(String[] args) {
        Node n1 = new Node(10);
        Node n2 = new Node(4);
        Node n3 = new Node(20);
        Node n4 = new Node(3);
        Node n5 = new Node(7);
        Node n6 = new Node(5);

        // assign the root node -> n1
        Node root = n1;
        n1.left = n2;
        n1.right = n3;
        n2.left = n4;
        n2.right = n5;
        n3.left = n6;

        System.out.println(minimumInTree(root));
    }

    static int minimumInTree(Node root) {
        if (root == null) {
            return Integer.MAX_VALUE;
        }
        int minFromLeft = minimumInTree(root.left);
        int minFromRight = minimumInTree(root.right);
        return Math.min(Math.min(minFromLeft, minFromRight), root.data);
    }


}


