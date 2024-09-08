import java.util.Scanner;
public class prog27 {
     /*Program to delete a element in the present array.*/
    public static void main(String[] args) {
        System.out.println(" ");
        Scanner input = new Scanner(System.in);
        System.out.print("Input the size of the array: ");
        int size = input.nextInt();
        int array[] = new int[size];
        System.out.println(" ");
        System.out.println("Input the elements of array below:-");
        System.out.println(" ");
        int j=1;
        for (int i = 0; i < array.length; i++) {
            System.out.print("Element "+j+" : ");
            int value = input.nextInt();
            array[i]=value;
            j=j+1;
        }
        System.out.println(" ");
        System.out.println(" ");
        System.out.print("Input the position of new element to be deleted in the array : ");
        int position = input.nextInt();
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Printing the array before deleting the element below:-");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
        for (int i = position; i < array.length-1; i++) {
            array[i]=array[i+1];
        }
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Printing the new array after deleting the element below:-");
        for (int i = 0; i < array.length-1; i++) {
            System.out.print(array[i]+" ");
        }
        input.close();
    }    
}

