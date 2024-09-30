public class prog45 {
    /* Program on recursion to print the numbers upto n. */
    public static void printing(int value)
    {
        System.out.print(value+" ");
    }
    public static void print_numbers(int N)
    {
        if (N>=0) {
           print_numbers(N-1);
           printing(N);
        }
        else
        {
            return;
        }
    }
    public static void main(String[] args) {
        int number = 30;
        print_numbers(number);
    }
}
