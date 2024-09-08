import java.util.*;
public class prog29 {
    /*
        ******
        *    *
        *    *
        *    *   
        ******
    Specific Star pattern 
    */
    public static void main(String[] args) {
        int rows;
        System.out.print("Input the number of rows of pattern to be printed below: ");
        Scanner input = new Scanner(System.in);
        rows=input.nextInt();
        int pop=rows+1;
        System.out.println("");
        for (int i = 0; i <rows; i++) {
            for (int j = 0; j <pop; j++) {
                if ((i!=0 && i!=rows-1) && (j!=0 && j!=pop-1)) {
                    System.out.print(" ");
                }
                else
                {
                    System.out.print("*");
                }
            }
            System.out.println("");
        }
        input.close();
    }
}
