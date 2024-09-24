import java.util.Scanner;
public class prog42 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int N=input.nextInt();
        for(int i=1; i<=N; i++)
        {
            for(int j=1; j<=i; j++)
            {
                if(i%2==0)
                {
                    System.out.print("#");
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
