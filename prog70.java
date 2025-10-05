import java.util.*;
public class prog70 {
    public static void main (String args[])
    {
        ArrayList<Integer> array = new ArrayList<>();
        int []numbers = {2,7,4,9,67,45,67,88,99,66,33,22,46};
        for(int ele: numbers)
        {
            if(ele%2!=0)
            {
                array.add(ele);
            }
        }
        System.out.println(array);
    }
}
