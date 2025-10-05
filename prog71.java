import java.util.*;
public class prog71 {
    public static void main(String args[])
    {
        ArrayList<Integer> array = new ArrayList<>();
        array.add(2);
        array.add(4);
        array.add(56);
        array.add(32);
        array.add(5);
        array.add(66);
        array.add(76);
        array.add(8);
        System.out.println(array);
        System.out.println("After Reversing->");
        int i = 0 , j=array.size()-1;
        while(i<j)
        {
            int temp = array.get(i);
            array.set(i,array.get(j));
            array.set(j,temp);
            i++;
            j--;
        }        
        System.out.println(array);
    }
}
