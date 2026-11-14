package LinkedList;

public class ReversePairsOfaLinkedList
{
    public static void main(String[] args)
    {
        LinkedListReversePairs obj = new LinkedListReversePairs();
        obj.add(10);
        obj.add(20);
        obj.add(30);
        obj.add(40);

        obj.reversePairs();

        obj.display();
    }
}
class Node3 {
    int data;
    Node3 next;
    Node3(int data)
    {
        this.data = data;
    }
}
class LinkedListReversePairs
{
    Node3 head = null;
    void add(int val)
    {
        Node3 nn = new Node3(val);
        if(head == null)
        {
            head = nn;
            return;
        }
        Node3 curr = head;
        while(curr.next != null)
        {
            curr = curr.next;
        }
        curr.next = nn;
    }
    Node3 reversePairs()  //in progress
    {
        Node3 dummy = new Node3(0);
        Node3 prev = dummy;
        dummy.next = head;

        //we need two nodes for swap pairs
        while(prev.next != null && prev.next.next != null)
        {
            Node3 first = prev.next;
            Node3 second = prev.next.next;

            first.next = second.next;
            second.next = first;
            prev.next = second;

            prev = first;

            head = dummy.next;  //change the head
        }
       return head;
    }
    void display()
    {
        Node3 curr = head;
        while(curr != null)
        {
            System.out.print(curr.data + " ");
            curr= curr.next;
        }
    }
}
