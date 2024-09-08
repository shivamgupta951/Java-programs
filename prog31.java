import java.util.*;
public class prog31 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Input the size of the array below:-");
        System.out.print("Rows: ");
        int row=input.nextInt();
        System.out.print("Columns: ");
        int column=input.nextInt();
        int [][] array = new int[row][column];
        System.out.println();
        System.out.println("Input the elements of array below:-");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                int value = input.nextInt();
                array[i][j]=value;
            }
        }
        System.out.println();
        System.out.println("Printing the elements of array below:-");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                System.out.print(array[i][j]+" ");
            }
            System.out.println("");
        }
        input.close();
    }
}
