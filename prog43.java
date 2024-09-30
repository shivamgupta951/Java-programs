import java.util.*;
public class prog43 {
    /* Program on insertion sort. */
    static int[] insertion_sort(int []array)
    {
        for (int i = 1; i < array.length; i++) {
            int j=i-1;
            int key = array[i];
            while (j>=0 && array[j]>key) {
                array[j+1]=array[j];
                j=j-1;
            }
            array[j+1]=key;
            System.out.print("-> ");
            for (int k = 0; k < array.length; k++) {
                System.out.print(array[k]+" ");
            }
            System.out.println(" ");
        }
        return array;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" ");
        System.out.println("Input the size of the array below:-");
        int size = input.nextInt();
        int []numbers = new int[size];
        System.out.println(" ");
        System.out.println("Input the elements of array below:-");
        for (int i = 0; i < numbers.length; i++) {
            int value = input.nextInt();
            numbers[i]=value;
        }
        System.out.println(" ");
        System.out.println(" ");
        int []array2=insertion_sort(numbers);
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Printing the sorted array below:-");
        for (int i = 0; i < array2.length; i++) {
            System.out.print(array2[i]+" ");
        }
        System.out.println(" ");
        input.close();
    }
}