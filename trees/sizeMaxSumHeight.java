package trees;

public class sizeMaxSumHeight {

    public static class Node
    {
        int val;
        Node left;
        Node right;

        Node(int val)
        {
            this.val = val;
        }
    }

    //display in preorder
    static void preorder(Node root)
    {
        if(root == null) return;
        System.out.print(root.val+" ");
        preorder(root.left);
        preorder(root.right);
    }

    //size
    static int size(Node root)
    {
        if(root == null) return 0;
        return 1 + size(root.left) + size(root.right);

    }

    //sum
    static int sum(Node root)
    {
        if(root == null) return 0;
        return root.val + sum(root.left) + sum(root.right);
    }

    //product
    static int prod(Node root)
    {
        if(root == null) return 1;
        return root.val * prod(root.left) * prod(root.right);
    }

    static int max(Node root)
    {
        if(root == null) return Integer.MIN_VALUE;
        // int a = root.val;
        // int b = max(root.left);
        // int c = max(root.right);
        // return Math.max(a, Math.max(b, c));
        return Math.max(root.val, Math.max(max(root.left), max(root.right)));
    }

    static int min(Node root)
    {
        if(root == null) return Integer.MAX_VALUE;
        return Math.min(root.val, Math.min(min(root.left), min(root.right)));
    }

    static int height(Node root)
    {
        if(root==null || (root.left == null && root.right == null)) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        Node a = new Node(2);
        Node b = new Node(3);
        root.left = a;
        root.right = b;
        Node c = new Node(4);
        Node d = new Node(5);
        a.left = c;
        a.right = d;
        Node e = new Node(6);
        b.right = e;
        System.out.println(size(root));
        System.out.println("Sum: "+sum(root));
        System.out.println("Product of tree: "+prod(root));
        System.out.println("Max: "+max(root));
        System.out.println("Min: "+min(root));
        System.out.println("Height: "+height(root));
    }
}
