import java.util.Scanner;
public class prog14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Input the size of the array below-");
        int size = input.nextInt();
        int numbers[]=new int[size];
        System.out.println();
        System.out.println();
        System.out.println("Input "+size+" Numbers below:-");
        for (int i = 0; i < numbers.length; i++) {
            int value = input.nextInt();
            numbers[i]=value;
        }
        for (int i = 0; i < numbers.length-1; i++) {
            for (int j = i+1; j < numbers.length; j++) {
                if (numbers[j]<numbers[i]) {
                    int temp = numbers[j];
                    numbers[j]=numbers[i];
                    numbers[i]=temp;
                }
            }
        }
        System.out.println();
        System.out.println();
        System.out.println("Printing the array after sorting it below:-");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]+" ");
        }
        input.close();
    }
}
