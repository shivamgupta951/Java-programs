import java.util.Scanner;

public class prog30 {
    /*
        1
        0 1
        1 0 1
        0 1 0 1
        1 0 1 0 1
    Specific pattern 
    */
        public static void main(String[] args) {
        int rows;        
        System.out.print("Input the nint rows[10];mber of rows of pattern to be printed below: ");
        Scanner input = new Scanner(System.in);
        rows=input.nextInt();
        System.out.println("");
        int value;
        for (int i = 1; i <=rows; i++) {
            if (i%2==1) {
                value=1;
            }
            else{
                value=0;
            }
            for (int j = 0; j <i; j++) {
                System.out.print(value+" ");
                if (value==1) {
                    value=value-1;
                }
                else
                {
                    value=value+1;
                }
            }
            System.out.println("");
        }
        input.close();
    }
}
