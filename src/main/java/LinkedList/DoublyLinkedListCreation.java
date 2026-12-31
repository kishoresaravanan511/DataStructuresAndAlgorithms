package LinkedList;

import java.util.*;
public class DoublyLinkedListCreation
{
    public static void main(String[] args)
    {

    }
}
class Node4 extends Node
{
    Node prev;
    Node4(int data)
    {
        super(data);
    }
}
class DoublyLL
{
    Node head;
    public void addAtFirst(int val)
    {
        Node nn = new Node(val);
        if(head==null)
        {
            head = nn;
            return;
        }
        nn.next = head;
        head = nn;
    }
}
