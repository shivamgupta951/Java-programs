import java.util.Arrays;
import java.util.Scanner;

public class prog54 {
  
    public static int maxProfit(int[] prices) {
        int i = 0;
        int valley = prices[0];
        int peak = prices[0];
        int maxprofit = 0;
        while (i < prices.length - 1) {
            while (i < prices.length - 1 && prices[i] >= prices[i + 1])
                i++;
            valley = prices[i];
            while (i < prices.length - 1 && prices[i] <= prices[i + 1])
                i++;
            peak = prices[i];
            maxprofit += peak - valley;
        }
        return maxprofit;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int []array = new int[number];
        for (int i = 0; i <number; i++) {
            int value = input.nextInt();
            array[i]=value;
        }
        System.out.println(maxProfit(array));
    }
}