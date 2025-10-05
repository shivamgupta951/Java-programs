import java.util.*;
public class prog67 {
    public static void main (String args[])
    {
        int []array1 = {10,6,8,12,4,2};
        int max =  Integer.MIN_VALUE;
        int min =  Integer.MAX_VALUE;
        for(int i=0; i<array1.length; i++)
        {
            if(array1[i]>max)
            {
                max=array1[i];
            }
            else if(array1[i]<min)
            {
                min=array1[i];
            }
        }
        System.out.println("Max: "+max);
        System.out.println("Min: "+min);
    }
}
