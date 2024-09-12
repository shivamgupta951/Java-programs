import java.util.*;
public class prog33 {
    /*Program to convert decimal into binary. */
    public static long binary(int number)
    {
        long result=0;
        while (number>0) {
            
        }
        return result;
    }
    public static void main(String[] args) {
        int num;    
        Scanner input = new Scanner(System.in);
        System.out.print("Input the decimal number");
        num=input.nextInt();
        long binary_num=binary(num);
        System.out.println();
        System.out.println("The binary form of "+num+" is "+binary_num);
        input.close();
    }
}
