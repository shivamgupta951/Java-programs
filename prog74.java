class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }

    // Static insert method
    public static Node insertAtHead(int data, Node head) {
        Node newHead = new Node(data);
        newHead.next = head;
        return newHead;
    }

    public static Node insertAtLast(int data, Node head) {
        Node temp = head;
        Node tail = new Node(data);
        if (head == null) {
            return tail;
        }

        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = tail;
        return head;
    }

    public static void printNodes(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static int findmid(Node head)
    {
        Node slow = head;
        Node fast = head;
        while(fast.next!=null && fast!=null)
        {
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow.data;
    }
    public static void delete_mid(Node head)
    {
        Node slow = head;
        Node fast = head.next.next;
        while(fast.next!=null && fast!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        slow.next=slow.next.next;
    }
}

public class prog74 {
    public static void main(String args[]) {
        Node head = null; // start with empty list

        head = Node.insertAtHead(5, head);
        head = Node.insertAtHead(4, head);
        head = Node.insertAtHead(3, head);
        int value = Node.findmid(head);
        System.out.println("mid element : "+value);
        Node.printNodes(head);
        Node.delete_mid(head);
        System.out.println("Deleting the mid element!");
        Node.printNodes(head);
    }
}
