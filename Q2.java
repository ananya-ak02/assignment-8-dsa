class BSTFunctions {

    static class Node {
        int data;
        Node left, right;

        Node(int d) {
            data = d;
            left = right = null;
        }
    }

    static Node insert(Node root, int key) {
        if (root == null) return new Node(key);
        if (key < root.data)
            root.left = insert(root.left, key);
        else if (key > root.data)
            root.right = insert(root.right, key);
        
        return root;
    }

    
    static Node searchRecursive(Node root, int key) {
        if (root == null || root.data == key) return root;
        if (key < root.data)
            return searchRecursive(root.left, key);
        else
            return searchRecursive(root.right, key);
    }

    
    static Node searchIterative(Node root, int key) {
        Node curr = root;
        while (curr != null) {
            if (key == curr.data) return curr;
            if (key < curr.data) curr = curr.left;
            else curr = curr.right;
        }
        return null;
    }

    
    static Node maxNode(Node root) {
        if (root == null) return null;
        while (root.right != null)
            root = root.right;
        return root;
    }

    
    static Node minNode(Node root) {
        if (root == null) return null;
        while (root.left != null)
            root = root.left;
        return root;
    }

    
    static Node inorderSuccessor(Node root, int key) {
        Node curr = searchIterative(root, key);
        if (curr == null) return null;

        
        if (curr.right != null) {
            return minNode(curr.right);
        }

        
        Node succ = null;
        Node ancestor = root;
        while (ancestor != curr) {
            if (curr.data < ancestor.data) {
                succ = ancestor;
                ancestor = ancestor.left;
            } else {
                ancestor = ancestor.right;
            }
        }
        return succ;
    }

    
    static Node inorderPredecessor(Node root, int key) {
        Node curr = searchIterative(root, key);
        if (curr == null) return null;

        
        if (curr.left != null) {
            return maxNode(curr.left);
        }

        
        Node pred = null;
        Node ancestor = root;
        while (ancestor != curr) {
            if (curr.data > ancestor.data) {
                pred = ancestor;
                ancestor = ancestor.right;
            } else {
                ancestor = ancestor.left;
            }
        }
        return pred;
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

        System.out.print("In-order (BST): ");
        inorderPrint(root);
        System.out.println();

        int x = 15;
        System.out.println("Search recursive " + x + ": " +
                (searchRecursive(root, x) != null ? "Found" : "Not Found"));
        System.out.println("Search iterative " + x + ": " +
                (searchIterative(root, x) != null ? "Found" : "Not Found"));

        System.out.println("Minimum element: " + minNode(root).data);
        System.out.println("Maximum element: " + maxNode(root).data);

        Node succ = inorderSuccessor(root, x);
        System.out.println("In-order successor of " + x + ": " +
                (succ != null ? succ.data : "None"));

        Node pred = inorderPredecessor(root, x);
        System.out.println("In-order predecessor of " + x + ": " +
                (pred != null ? pred.data : "None"));
    }
}
