import java.util.*;
public class prog69 {
    public static void main (String args[])
    {
        ArrayList<Integer> array = new ArrayList<>();
        int []normal_array = {1,0,2,4,7,0,0,5,8,9,0};
        int index=-1;
        for(int i=0; i<normal_array.length; i++)
        {
            if(normal_array[i]!=0)
            {
                array.add(normal_array[i]);
                index++;
            }
        }
        while(index<normal_array.length-1)
        {
            array.add(0);
            index++;
        }
        System.out.println(array);
    }
}
