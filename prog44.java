public class prog44 {
    /* Program on recursion to print the numbers upto n. */
    public static void printing(int value)
    {
        System.out.print(value+" ");
    }
    public static int print_numbers(int i, int N)
    {
        if (i<=N) {
            printing(i);
            return print_numbers(i+1,N);
        }
        else
        {
            return 0;
        }
    }
    public static void main(String[] args) {
        int number = 10;
        print_numbers(0,number);
    }
}
