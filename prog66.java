public class prog66 {
    public static int reverse (int num)
    {
        int rev = 0;
        while(num>0)
        {
            int temp = num%10;
            rev=rev*10+temp;
            num=num/10;
        }
        return rev;
    }
    public static void main(String [] args)
    {
        int number = 123456;
        int new_number = reverse(number);
        System.out.println("The Reverse of "+number+" is " +new_number);
    }
}
