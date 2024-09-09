import java.util.*;
public class prog32 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Input the size of the array-1 below:-");
        System.out.print("Rows: ");
        int row=input.nextInt();
        System.out.print("Columns: ");
        int column=input.nextInt();
        int [][] array = new int[row][column];
        System.out.println();
        System.out.println("Input the elements of array-1 below:-");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                int value = input.nextInt();
                array[i][j]=value;
            }
        }
        System.out.println();
        System.out.println("Input the size of the array-2 below:-");
        System.out.print("Rows: ");
        int row2=input.nextInt();
        System.out.print("Columns: ");
        int column2=input.nextInt();
        int [][] array2 = new int[row2][column2];
        System.out.println();
        System.out.println("Input the elements of array-2 below:-");
        for (int i = 0; i < row2; i++) {
            for (int j = 0; j < column2; j++) {
                int value = input.nextInt();
                array2[i][j]=value;
            }
        }
        System.out.println();
        System.out.println("Printing the elements of array-1 below:-");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                System.out.print(array[i][j]+" ");
            }
            System.out.println("");
        }
        System.out.println();
        System.out.println("Printing the elements of array-2 below:-");
        for (int i = 0; i < row2; i++) {
            for (int j = 0; j < column2; j++) {
                System.out.print(array2[i][j]+" ");
            }
            System.out.println("");
        }
        int[][] array3 = new int[row][column2];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column2; j++) {
                for (int k = 0; k <column; k++) {
                    array3[i][j]=array3[i][j]+(array[i][k]*array2[k][j]);
                }
            }
        }
        System.out.println();
        System.out.println("Printing the multiplication of 2 matrixes below:-");
        System.out.println("");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column2; j++) {
                System.out.print(array3[i][j]+" ");
            }
            System.out.println("");
        }
        input.close();
        System.out.println("");
    }
}
