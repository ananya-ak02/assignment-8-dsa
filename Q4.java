class CheckBST {

    static class Node {
        int data;
        Node left, right;

        Node(int d) {
            data = d;
        }
    }

    
    static boolean isBST(Node root, int min, int max) {
        if (root == null) return true;
        if (root.data <= min || root.data >= max) return false;
        return isBST(root.left, min, root.data) &&
               isBST(root.right, root.data, max);
    }

    public static void main(String[] args) {
       
        Node root1 = new Node(20);
        root1.left = new Node(10);
        root1.right = new Node(30);
        root1.left.left = new Node(5);
        root1.left.right = new Node(15);
        root1.right.left = new Node(25);

        
        Node root2 = new Node(20);
        root2.left = new Node(10);
        root2.right = new Node(30);
        root2.left.left = new Node(5);
        root2.left.right = new Node(40); 

        System.out.println("Tree 1 is BST? " +
                isBST(root1, Integer.MIN_VALUE, Integer.MAX_VALUE));

        System.out.println("Tree 2 is BST? " +
                isBST(root2, Integer.MIN_VALUE, Integer.MAX_VALUE));
    }
}

