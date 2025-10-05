import java.util.*;

public class prog64 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int test_cases = input.nextInt();
        int N = input.nextInt();
        int K = input.nextInt();
        int[] array = new int[N];
        int[] output = new int[N];
        int j = 0;
        for(int i=0; i<N; i++)
        {
            int temp = input.nextInt();
            array[i] = temp;
        }
        int amount = K;
        for(int value: array)
        {
            if(value<=amount)
            {
                output[j] = 1;
                amount=amount-value;
                j++;
            }
            else
            {
                output[j] = 0;
                j++;
            }
        }
        for(int item : output)
        {
            System.out.print(item);
        }
    }
}