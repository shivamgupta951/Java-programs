import java.util.*;

public class prog77 {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int X = sc.nextInt();
        int Y = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }


        int count1 = 0;
        int count2 = 0;
        int max1 = 0;
        int max2 = 0;


        for(int i=0; i<n; i++)
        {
            if(i%2==0) 
            {
                if(arr[i]>=X) count1++;
            }
            else{
                if(arr[i]>=Y) count2++;
            }
        }


        max1 = count1;
        max2 = count2;
        count1 = 0;
        count2 = 0;
        
        for(int i=0; i<n; i++)
        {
            if(i%2==0) 
            {
                if(arr[i]>=Y) count1++;
            }
            else{
                if(arr[i]>=X) count2++;
            }
        }

        max1 = Math.max(max1,count1);
        max2 = Math.max(max2,count2);
        System.out.println(Math.max(max1,max2));
    }
}
