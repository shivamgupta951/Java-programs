import java.util.*;
public class prog73 {
    /* Array list methods */
    public static void main(String args[])
    {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(10);
        arr.add(20);
        arr.add(30);
        System.out.println(arr);
        arr.remove(1);
        System.out.println(arr);
        arr.add(40);
        arr.add(50);
        System.out.println(arr.get(0));
        System.out.println(arr);
        arr.add(1,20);
        System.out.println(arr);
        
    }
}
