class BSTOperations {

    static class Node {
        int data;
        Node left, right;

        Node(int d) {
            data = d;
        }
    }

    
    static Node insert(Node root, int key) {
        if (root == null) return new Node(key);
        if (key < root.data)
            root.left = insert(root.left, key);
        else if (key > root.data)
            root.right = insert(root.right, key);
        // ignore equal (no duplicates)
        return root;
    }

    
    static Node minNode(Node root) {
        while (root.left != null)
            root = root.left;
        return root;
    }

   
    static Node delete(Node root, int key) {
        if (root == null) return null;

        if (key < root.data)
            root.left = delete(root.left, key);
        else if (key > root.data)
            root.right = delete(root.right, key);
        else {
            // node found
            if (root.left == null && root.right == null) {
                return null; // no child
            } else if (root.left == null) {
                return root.right; // one child
            } else if (root.right == null) {
                return root.left; // one child
            } else {
                // two children
                Node succ = minNode(root.right);
                root.data = succ.data;
                root.right = delete(root.right, succ.data);
            }
        }
        return root;
    }

    
    static int maxDepth(Node root) {
        if (root == null) return 0;
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        return 1 + Math.max(left, right);
    }

    
    static int minDepth(Node root) {
        if (root == null) return 0;
        if (root.left == null && root.right == null) return 1;
        if (root.left == null) return 1 + minDepth(root.right);
        if (root.right == null) return 1 + minDepth(root.left);
        return 1 + Math.min(minDepth(root.left), minDepth(root.right));
    }

    static void inorderPrint(Node root) {
        if (root == null) return;
        inorderPrint(root.left);
        System.out.print(root.data + " ");
        inorderPrint(root.right);
    }

    public static void main(String[] args) {
        int[] keys = {20, 10, 30, 5, 15, 25, 35};
        Node root = null;
        for (int k : keys) root = insert(root, k);

        System.out.print("In-order before delete: ");
        inorderPrint(root);
        System.out.println();

        root = delete(root, 10);

        System.out.print("In-order after delete 10: ");
        inorderPrint(root);
        System.out.println();

        System.out.println("Maximum depth of BST: " + maxDepth(root));
        System.out.println("Minimum depth of BST: " + minDepth(root));
    }
}

