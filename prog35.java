import java.util.*;
public class prog35 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n=scanner.nextInt();
            int number = 0;
            int []array =  new int[n];
            int i=0;
            while(number!=-1)
            {
                int input = scanner.nextInt();
                if(input==-1)
                {
                    number=-1;
                }
                else
                {
                    array[i]=input;
                    i=i+1;
                }
            }
            int odd=0;
            int even=0;
            for (int j = 0; j <i; j++) {
                if (array[j]%2==0) {
                    even=even+array[j];
                }
                else
                {
                    odd=odd+array[j];
                }
            }
            if (even==odd) {
                System.out.println("Equal");
            }
            else if (even>odd) {
                System.out.println("Even Sum Greater");
            }
            else
            {
                System.out.println("Odd Sum Greater");
            }
        scanner.close();     
    }
}
