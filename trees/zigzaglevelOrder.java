package trees;

public class zigzaglevelOrder {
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
    public static void nthlevel(Node root, int n) //left to right
    {
        if(root == null) return;
        if(n==1) {
            System.out.print(root.val+" ");
            return;
        }
        nthlevel(root.left,n-1);
        nthlevel(root.right,n-1);
    }

    public static void nthlevel2(Node root, int n) //right to left
    {
        if(root == null) return;
        if(n==1) {
            System.out.print(root.val+" ");
            return;
        }
        nthlevel2(root.right,n-1);
        nthlevel2(root.left,n-1);
    }

     static int height(Node root)
    {
        if(root==null || (root.left == null && root.right == null)) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }
    public static void main(String[] args) {
        Node root = new Node(3);
        Node a = new Node(9);
        Node b = new Node(20);
        root.left = a;
        root.right = b;
        Node c = new Node(15);
        Node d = new Node(7);
        a.left = c;
        a.right = d;

        int levels = height(root)+1;
        for(int i=1; i<=levels; i++)
        {
            if(i%2 !=0) nthlevel(root, i);
            else nthlevel2(root, i);
            System.out.println();
        }
    }
}
