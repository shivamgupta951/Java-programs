import java.util.*;
public class prog28 {
    /*
            *
           **
          ***
         ****   
        *****
    Specific Star pattern 
    */
    public static void main(String[] args) {
        int rows;
        System.out.print("Input the number of rows of pattern to be printed below: ");
        Scanner input = new Scanner(System.in);
        rows=input.nextInt();
        System.out.println("");
        for (int i = 1; i <=rows; i++) {
            for (int j = 0; j <rows-i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <i; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        input.close();
    }
}
