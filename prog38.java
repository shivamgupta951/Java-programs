import java.util.*;
public class prog38 {
    /*program to search the element using Binary search by function. */
    public static int index=0;
    public static int count=0;
    public static boolean Binary_search(int []array ,int length , int value)
    {
        boolean result=false;
        int start = 0;
        int end = length-1;
        while (start<=end) {
            int mid = (start+end)/2;
            count=count+1;
            if (array[mid]==value) {
                result=true;
                index=mid;
                break;
            }
            else if (array[mid]>value) {
                end=mid-1;
            }
            else if (array[mid]<value) {
                start=mid+1;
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
        System.out.println("Input the elements of Sorted array below:-");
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
        result=Binary_search(array, num , search);
        if (result==true) {
            System.out.println("");
            System.out.println("Element has been founded! at index-> "+index);
            System.out.println("Count taken by Binary search: "+count);
        }
        else
        {
            System.out.println("");
            System.out.println("Element has been not founded!");
            System.out.println("Count taken by Binary search: "+count);
        }
        input.close();
    }
}
