import java.util.*;;
public class prog50 {
    /* Linked list concept in java using classes and single linked list */
    public static class node {
        int data;
        node next;
        node(int value)
        {
            this.data=value;
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        node value = new node(4);
        node value1 = new node(5);
        node value2 = new node(6);
        value.next=value1;
        value1.next=value2;
        System.out.print(value.data+" ");
        System.out.print(value1.data+" ");
        System.out.print(value2.data+" ");
        /* Accessing through pointer type */
        System.out.println(" ");        
        System.out.println(" ");        
        System.out.print(value.data+" ");        
        System.out.print(value.next.data+" ");        
        System.out.print(value.next.next.data+" ");        
        /* Adress of nodes */
        System.out.println(" ");        
        System.out.println(" ");        
        System.out.print(value.next+" ");
        System.out.print(value1.next+" ");
        System.out.print(value2.next+" ");
        /* printing data using for loop. */
        node temp = value;
        System.out.println(" ");
        System.out.println(" ");
        for (int i = 0; i <3; i++) {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        /* printing data using while loop. */
        node temp1 = value;
        System.out.println(" ");
        System.out.println(" ");
        while (temp1!=null) {
            System.out.print(temp1.data+" ");
            temp1=temp1.next;
        }
    }
}
