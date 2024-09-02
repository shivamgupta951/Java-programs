import java.util.Scanner;
public class prog25 {
    /*Program to find the sum of the elements of the array.*/
    public static void main(String[] args) {
        System.err.println("");
        Scanner input = new Scanner(System.in);
        System.out.println("Input the size of the array below:-");
        System.out.print("Rows: ");
        int rows = input.nextInt();
        System.out.print("Columns: ");
        int columns = input.nextInt();
        int matrix[][] = new int[rows][columns];
        System.out.println(" ");
        System.out.println("Input the elements of matrix below:-");
        System.err.println("");
        int count=1;
        for (int i = 0; i <rows; i++) {
            for (int j = 0; j <columns; j++) {
                System.out.print("Element "+count+" : ");
                int value = input.nextInt();
                matrix[i][j]=value;
                count=count+1;
            }
        }
        int sum = 0;
        for (int i = 0; i <rows; i++) {
            for (int j = 0; j <columns; j++) {
                sum=sum+matrix[i][j];
            }
        }
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("The sum of the elements of matrix is "+sum);
        System.err.println("");
        input.close();
    }
}
