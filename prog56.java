public class prog56 {
    public static class double_node {
        int data;
        double_node next;
        double_node previous;
        double_node(int value)
        {
            this.data=value;
            this.next=null;
            this.previous=null;
        }
    }
    public static class double_linklist
    {
        public static void display(double_node head)
        {
            double_node tail = head;
            while (tail!=null) {
                System.out.print(tail.data+" -> ");
                tail=tail.next;
            }
            System.out.println("END");
        }
        public static double_node insert_at_first (double_node head , int value)
        {
            double_node new_head = new double_node(value);
            new_head.next=head;
            head.previous=new_head;
            return new_head;
        }
        public static double_node insert_at_last(double_node head, int value)
        {
            double_node tail = head;
            while (tail.next!=null) {
                tail=tail.next;
            }
            double_node last = new double_node(value);
            tail.next=last;
            last.previous=tail;
            return head;
        }

    }
    public static void main(String[] args) {
        double_node head = new double_node(5);
        System.out.println();
        System.out.println("Double linked list created with double node value 5");
        double_linklist.display(head);
        System.out.println();
        System.out.println("Inserting values at first:-");
        System.out.println();
        System.out.println("Inserting 4 at first.");
        double_node new_head = double_linklist.insert_at_first(head, 4);
        double_linklist.display(new_head);
        System.out.println("Inserting 3 at first.");
        new_head = double_linklist.insert_at_first(new_head, 3);
        double_linklist.display(new_head);
        System.out.println("Inserting 2 at first.");
        new_head = double_linklist.insert_at_first(new_head, 2);
        double_linklist.display(new_head);
        System.out.println("Inserting 1 at first.");
        new_head = double_linklist.insert_at_first(new_head, 1);
        double_linklist.display(new_head);
        System.out.println("Inserting 0 at first.");
        new_head = double_linklist.insert_at_first(new_head, 0);
        double_linklist.display(new_head);
        System.out.println();
        System.out.println();
        double_node head1  = new double_node(10);
        System.out.println("Double linked list created with double node value 10");
        double_linklist.display(head1);
        System.out.println();
        System.out.println("Inserting values at last:-");
        System.out.println();
        double_node new_head1 = double_linklist.insert_at_last(head1, 11);
        System.out.println("Inserting 11 at last.");
        double_linklist.display(new_head1);
        new_head1 = double_linklist.insert_at_last(head1, 12);
        System.out.println("Inserting 12 at last.");
        double_linklist.display(new_head1);
        new_head1 = double_linklist.insert_at_last(head1, 13);
        System.out.println("Inserting 13 at last.");
        double_linklist.display(new_head1);
        new_head1 = double_linklist.insert_at_last(head1, 14);
        System.out.println("Inserting 14 at last.");
        double_linklist.display(new_head1);
        new_head1 = double_linklist.insert_at_last(head1, 15);
        System.out.println("Inserting 15 at last.");
        double_linklist.display(new_head1);
        System.out.println();
        System.out.println();
    }
}
