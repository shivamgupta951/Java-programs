import java.util.*;
public class prog61 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        System.out.println("");
        System.out.println("");
        for (int i = 1; i <=number; i++) {
            if (number%i==0) {
                System.out.print(i+" ");
            }
        }
    }
}
