public class prog53 {
    /* Proper basic program on single linked list */
    public static class node {
        int data;
        node next;
        node(int value)
        {
            this.data=value;
            this.next=null;
        }
    }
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
        public static double_node array_to_linklist(int []arry)
        {
            double_node head = new double_node(arry[0]);
            double_node tail = head;
            for (int i = 1; i < arry.length; i++) {
                double_node temp = new double_node(arry[i]);
                tail.next=temp;
                temp.previous=tail;
                tail = temp;
            }
            return head;
        }
        public static void display(double_node head)
        {
            double_node tail = head;
            while (tail!=null) {
                System.out.print(tail.data+" -> ");
                tail=tail.next;
            }
            System.out.print("END");
        }
        public static void display_from_back(double_node head)
        {
            double_node tail = head;
            while (tail.next!=null) {
                tail=tail.next;
            }
            while (tail!=null) {
                System.out.print(tail.data+" -> ");
                tail=tail.previous;
            }
            System.out.print("END");
        }
        public static int count(double_node head)
        {
            double_node tail = head;
            int value=0;
            while (tail!=null) {
                value=value+1;
                tail=tail.next;
            }
            return value;
        }
        public static boolean check(double_node head , int data)
        {
            double_node tail = head;
            boolean flag = false;
            while (tail!=null) {
                if (tail.data==data) {
                    flag = true;
                }
                else
                {
                    flag=flag;
                }
                tail=tail.next;
            }
            return flag;
        }
    }
    public static class linklist
    {
        public static int count(node head)
        {
            int count=0;
            node tail = head;
            while (tail!=null) 
            {
                count=count+1;
                tail=tail.next;
            }
            return count;
        }
        public static node array_to_linklist(int []arry)
        {
            node head = new node(arry[0]);
            node tail = head;
            for (int i = 1; i < arry.length; i++) {
                node pop = new node(arry[i]);
                tail.next=pop;
                tail=pop;
            }
            return head;
        }
        public static void display(node head)
        {
            node tail = head;
            while (tail!=null) {
                System.out.print(tail.data+" -> ");
                tail=tail.next;
            }
            System.out.print("END");
        }
        public static boolean check(node head , int data)
        {
            node tail = head;
            boolean flag = false;
            while (tail!=null) {
                if (tail.data==data) {
                    flag = true;
                }
                else
                {
                    flag=flag;
                }
                tail=tail.next;
            }
            return flag;
        }
        public static void add_at_last(node head , int data)
        {
            node tail = head;
            node member = new node(data);
            while (tail.next!=null) {
                tail=tail.next;
            } 
            tail.next=member;
            tail=member;
        }
        public static node add_at_start(node head , int data)
        {
            node member = new node(data);
            member.next= head;
            return member;
        }
        public static void add_at_anyposition(node head , int data , int position)
        {
            node member = new node(data);
            node temp = head;
            int i = 1;
            while (i<position-1) {
                temp=temp.next;
                i=i+1;
            }
            member.next=temp.next;
            temp.next=member;
        }
    }
    public static void main(String[] args) {
        int []array={1,2,3,4,5,6,7,8};
        node ll_head;
        ll_head = linklist.array_to_linklist(array);
        int length = linklist.count(ll_head);
        System.out.println("");
        System.out.println("Priting the elements in single linked list below:-");
        linklist.display(ll_head);
        System.out.println("");
        System.out.println("");
        System.out.println("The length of new single linked list is "+length);
        System.out.println("");
        System.out.println("");
        System.out.println("Checking the element in the linked list:-");
        int value = 9;
        System.out.println("Value checking - "+value);
        boolean condition = linklist.check(ll_head, value);
        if (condition==true) {
            System.out.println("-> ELEMENT IS PRESENT.");
        }
        else {
            System.out.println("-> ELEMENT IS NOT PRESENT.");
        }
        System.out.println("");
        int value1=9;
        System.out.println("Inserting "+value1 +" in end of the linklist!");
        linklist.add_at_last(ll_head, value1);
        linklist.display(ll_head);
        System.out.println("");
        System.out.println("");
        value1=10;
        System.out.println("Inserting "+value1 +" in end of the linklist!");
        linklist.add_at_last(ll_head, value1);
        linklist.display(ll_head);
        System.out.println("");
        System.out.println("");
        value1=11;
        System.out.println("Inserting "+value1 +" in end of the linklist!");
        linklist.add_at_last(ll_head, value1);
        linklist.display(ll_head);
        System.out.println("");
        System.out.println("");
        System.out.println("Checking the element in the linked list:-");
        value = 9;
        System.out.println("Value checking - "+value);
        condition = linklist.check(ll_head, value);
        if (condition==true) {
            System.out.println("-> ELEMENT IS PRESENT.");
        }
        else {
            System.out.println("-> ELEMENT IS NOT PRESENT.");
        }
        System.out.println("");
        value1 = 0;
        System.out.println("Inserting "+value1 +" in starting of the linklist!");
        node new_head = linklist.add_at_start(ll_head, value1);
        linklist.display(new_head);
        System.out.println(" ");
        System.out.println(" ");
        value1 = 16;
        int index = 3;
        System.out.println("Inserting "+value1 + " at "+index +" position of the linklist!");
        linklist.add_at_anyposition(new_head, value1 , index);
        linklist.display(new_head);
        System.out.println(" ");
        System.out.println(" ");
        int []array1 = {1,2,3,4,5,6,7};
        double_node doublell_head = double_linklist.array_to_linklist(array1);
        double_linklist.display(doublell_head);
        System.out.println(" ");
        System.out.println(" ");
        double_linklist.display_from_back(doublell_head);
        System.out.println(" ");
        System.out.println(" ");
        int count1 = double_linklist.count(doublell_head);
        System.out.println("Size of double linklist : " + count1);
        System.out.println("");
        System.out.println("");
        System.out.println("Checking the element in the double linked list:-");
        value = 8;
        System.out.println("Value checking - "+value);
        condition = double_linklist.check(doublell_head, value);
        if (condition==true) {
            System.out.println("-> ELEMENT IS PRESENT.");
        }
        else {
            System.out.println("-> ELEMENT IS NOT PRESENT.");
        }
        System.out.println("");
    }
}
