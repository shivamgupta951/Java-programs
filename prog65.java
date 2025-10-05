import java.util.Scanner;
public class prog65 {
    public static int fibnacci_series(int num)
    {
        if (num==0 || num==1) {
            return num;
        }
        return fibnacci_series(num-1)+fibnacci_series(num-2);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Input the number of terms to print in fibnacci series-");
        int number = input.nextInt();
        System.out.println(" ");
        System.out.println("Printing the fibnacci series upto "+number+" terms below-");
        for (int i = 0; i <number; i++) {
            System.out.print(fibnacci_series(i)+" ");
        }
        input.close();
    }
}
