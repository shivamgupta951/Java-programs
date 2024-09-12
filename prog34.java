import java.util.*;
public class prog34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float f1 = 5.5f;
        float f2 = 3.3f;
        int n1 = (int) f1;
        int n2 = (int) f2;
        int result1 = n1&n2;
        int result2 = n1|n2;
        int result3 = n1^n2;
        int result4 = ~(n1&n2);
        System.out.println("Bitwise AND result: "+result1);
        System.out.println("Bitwise OR result: "+result2);
        System.out.println("Bitwise XOR result: "+result3);
        System.out.println("Bitwise NOT and AND result: "+result4);
        sc.close();
    }
}