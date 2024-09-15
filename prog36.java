import java.util.*;
public class prog36 {
    /*program to search the element using linear search by function. */
    public static int index=0;
    public static int count=0;
    public static boolean linear_search(int []array ,int length , int value)
    {
        boolean result=false;
        for (int i = 0; i < length; i++) {
            count=count+1;
            if (array[i]==value) {
                result=true;
                index=i;
                break;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num;
        System.out.print("Input the size of the array: ");
        num=input.nextInt();
        int array[] = new int[num];
        System.out.println("");
        System.out.println("Input the elements of array below:-");
        for (int i = 0; i <num; i++) {
            int j = i+1;
            System.out.print("Element "+j+": ");
            int value = input.nextInt();
            array[i]=value;
        }
        int search;
        System.out.println("");
        System.out.println("Input the element to be searched in the array: ");
        search=input.nextInt();
        boolean result;
        result=linear_search(array, num , search);
        if (result==true) {
            System.out.println("");
            System.out.println("Element has been founded! at index-> "+index);
            System.out.println("Count taken by linear search: "+count);
        }
        else
        {
            System.out.println("");
            System.out.println("Element has been not founded!");
            System.out.println("Count taken by linear search: "+count);
        }
        input.close();
    }
}
