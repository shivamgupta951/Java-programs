public class prog46 {
    /* Recursion program to find the factorial of a number. */
    public static int factorial(int number)
    {
        if (number>1) {
            return factorial(number-1)*number;
        }
        else
        {
            return 1;
        }
    }
    public static void main(String[] args) {
        int num = 5;
        int factorial = factorial(num);
        System.out.println(" ");
        System.out.print("Facztorial of "+num+" is "+factorial);
    }
}
