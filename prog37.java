import java.util.*;
public class prog37 {
    static void towerOfHanoi(int n, char l,char m, char r)
    {
        if (n == 0) {
            return;
        }
        else{
            towerOfHanoi(n - 1, l, r, m);
            System.out.println("Move disk " + n + " from rod "    + l + " to rod "+ m);
            towerOfHanoi(n - 1, r, m, l);
        }
    }
    public static void main(String args[])
    {
        Scanner input = new Scanner(System.in);
        int N = input.nextInt();
        towerOfHanoi(N, 'A', 'C', 'B');
        input.close();
    }
}