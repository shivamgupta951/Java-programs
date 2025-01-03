public class prog59 {
    public static class single_node {
        int data;
        single_node next;
        single_node(int value)
        {
            this.data=value;
            this.next=null;
        }
    }
    public static class single_linkedlist {
        public static void display(single_node head)
        {
            single_node tail = head;
            while (tail!=null) {
                System.out.print(tail.data+" -> ");
                tail=tail.next;
            }
            System.out.println("END");
        }
        public static single_node insert_at_first (single_node head , int value)
        {
            single_node new_head = new single_node(value);
            new_head.next=head;
            return new_head;
        }
        public static single_node delete_at_any_position(single_node head, int position) {
            if (head == null) {
                return null;
            }
    
            if (position == 0) {
                single_node temp = head;  
                head = head.next;  
                temp = null;       
                return head;       
            }
    
            single_node current = head;
            int count = 0;
    
            while (current != null && count < position - 1) {
                current = current.next;
                count++;
            }
    
            if (current == null || current.next == null) {
                System.out.println("Position out of range.");
                return head;
            }
            single_node temp = current.next;  
            current.next = temp.next;  
            temp = null;  
            return head;
        }
        
    }
    public static void main(String[] args) {
        single_node head = new single_node(5);
        single_node new_head = single_linkedlist.insert_at_first(head, 4);
        new_head = single_linkedlist.insert_at_first(new_head, 3);
        new_head = single_linkedlist.insert_at_first(new_head, 2);
        new_head = single_linkedlist.insert_at_first(new_head, 1);
        new_head = single_linkedlist.insert_at_first(new_head, 0);
        single_linkedlist.display(new_head);
        single_linkedlist.delete_at_any_position(new_head, 2);
        single_linkedlist.display(new_head);
    }
}
