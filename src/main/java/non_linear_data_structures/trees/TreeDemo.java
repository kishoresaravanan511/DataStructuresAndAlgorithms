package non_linear_data_structures.trees;

import java.util.*;
public class TreeDemo
{
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60};
        Tree tree = new Tree();
        Node ans = tree.buildTreeNodes(arr);
        tree.preOrderTraversal(ans);
    }
}
class Node
{
    int data;
    Node left;
    Node right;

    Node(int data)
    {
        this.data = data;
    }
}
class Tree
{
    Node root = null;
    public Node buildTreeNodes(int[] arr)
    {
        root = new Node(arr[0]);
        Queue<Node> q = new ArrayDeque<>();
        q.add(root);
        int i=1;

        while(i < arr.length)
        {
            Node temp = q.poll();
            temp.left = new Node(arr[i]);
            q.add(temp.left);
            i++;

            if(i >= arr.length)
            {
                break;
            }
            temp.right = new Node(arr[i]); // i is incremented above
            q.add(temp.right);
            i++;
        }
        return root;
    }
    public void preOrderTraversal(Node root)
    {
        if(root == null)
            return;
        else {
            System.out.print(root.data + " ");
            preOrderTraversal(root.left);
            preOrderTraversal(root.right);
        }
    }
}

