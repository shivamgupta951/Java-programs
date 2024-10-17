public class prog52 {
    /* Circular linked list */
    public static class node{
        int data;
        node next;
        node previous;
        node(int value)
        {
            this.data=value;
        }
    }
    public static void main(String[] args) {
        node a = new node(5);
        node b = new node(10);
        node c = new node(15) :-
        node d = new node(20);
        node e = new node(25);
        node f = new node(30);
        a.previous=f;
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
        b.previous=a;
        c.previous=b;
        d.previous=c;
        e.previous=d;
        f.previous=e;
        f.next=a;
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("First Node Values:-");
        System.out.print(a.next+"  ");
        System.out.print(a.data+"  ");
        System.out.print(a.previous+"  ");
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Second Node Values:-");
        System.out.print(b.next+"  ");
        System.out.print(b.data+"  ");
        System.out.print(b.previous+"  ");
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Third Node Values:-");
        System.out.print(c.next+"  ");
        System.out.print(c.data+"  ");
        System.out.print(c.previous+"  ");
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Fourth Node Values:-");
        System.out.print(d.next+"  ");
        System.out.print(d.data+"  ");
        System.out.print(d.previous+"  ");
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Fifth Node Values:-");
        System.out.print(e.next+"  ");
        System.out.print(e.data+"  ");
        System.out.print(e.previous+"  ");
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Sixth Node Values:-");
        System.out.print(f.next+"  ");
        System.out.print(f.data+"  ");
        System.out.print(f.previous+"  ");
        /* using loops to print. */
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Priting the values from head to tail of circular linked list for 3 times :-");
        node temp = a;
        int pop = 0;
        boolean track = true;
        System.out.print("//  ");
        while (track!=false) {
            System.out.print(temp.data+" ");
            temp=temp.next;
            if (temp==a) {
                pop=pop+1;
                System.out.print(" //  ");
            }
            else
            {
                pop=pop;
            }
            if (pop==3)
            {
                track=false;
            }
        }
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Priting the values from tail to head of circular linked list for 3 times :-");
        node temp1 = f;
        pop = 0;
        track = true;
        System.out.print("//  ");
        while (track!=false) {
            System.out.print(temp1.data+" ");
            temp1=temp1.previous;
            if (temp1==f) {
                pop=pop+1;
                System.out.print(" //  ");
            }
            else
            {
                pop=pop;
            }
            if (pop==3)
            {
                track=false;
            }
        }
    }
}
