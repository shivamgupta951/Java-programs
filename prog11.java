import java.util.Scanner;
public class prog11 {
    
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       System.out.println("Input your name below:-");
       String name = input.nextLine();
       System.out.println("Username is : "+name);
       input.close();
    }
}
