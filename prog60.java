import java.util.*;
// Class containing left and right child
// of current node and key value
class Node {
    int data;
    Node left;
    Node right;
    public Node(int item)
    {
        data = item;
        left = null;
        right = null;
    }
}
public class prog60 {
    public static void preorder_traversal(Node tree)
    {
        if (tree==null) {
            return;
        }
        preorder_traversal(tree.left);
        System.out.print(tree.data+" ");
        preorder_traversal(tree.right);
    }
    public static void main(String[] args) {
        Node trees = new Node(2);
        trees.left= new Node(1);
        trees.left.left= new Node(6);
        trees.left.right= new Node(7);
        trees.right= new Node(3);
        trees.right.left= new Node(4);
        trees.right.right= new Node(5);
        preorder_traversal(trees);
        int array[] = {1,2,3,-1,4,-1,5,6};
    }
}
