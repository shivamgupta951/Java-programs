import java.util.Scanner;
public class prog26 {
     /*Program to insert a element in the given array by the user.*/
    public static void main(String[] args) {
        System.out.println(" ");
        Scanner input = new Scanner(System.in);
        System.out.print("Input the size of the array: ");
        int size = input.nextInt();
        int array[] = new int[size+1];
        System.out.println(" ");
        System.out.println("Input the elements of array below:-");
        System.out.println(" ");
        int j=1;
        for (int i = 0; i < array.length-1; i++) {
            System.out.print("Element "+j+" : ");
            int value = input.nextInt();
            array[i]=value;
            j=j+1;
        }
        System.out.println(" ");
        System.out.print("Input the new element of array : ");
        int new_element = input.nextInt();
        System.out.println(" ");
        System.out.print("Input the position of new element in the array : ");
        int position = input.nextInt();
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Printing the array before inserting below:-");
        for (int i = 0; i < array.length-1; i++) {
            System.out.print(array[i]+" ");
        }
        for (int i = position; i < array.length-1; i++) {
            if (i==array.length-3)
            {
                int present=array[i+1];
                array[i+1]=array[i];
                array[i+2]=present;
                break;
            }
            array[i+1]=array[i];
        }
        array[position]=new_element;
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Printing the new array after inserting below:-");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
        input.close();
    }    
}

