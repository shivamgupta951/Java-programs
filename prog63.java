public class prog63 {
    static int count = 0;
    public static int Tables(int number)
    {
        count=count+1;
        for (int i = 1; i <= 10; i++) {
            System.out.println(number+" x "+i+" = "+i*number);
        }
        System.out.println(" ");
        System.out.println(" ");
        if (count<3) {
            return Tables(number+1);
        }
        return 0;
    }
    public static void main(String[] args) {
        System.out.println(" ");
        Tables(3);
    }
}
