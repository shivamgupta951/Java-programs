import java.lang.Math;
import java.util.Scanner;
public class prog12 {
    public static void main(String[] args) {
        int number = (int)(Math.random()*100);
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Guess The number game..!!");
        System.out.println("Imposter Number has been genarated between 0-100.");
        System.out.println("Kindly Guess the number:-");
        System.out.println("");
        System.out.println("");
        boolean operation=false;
        do {
            int value = input.nextInt();
            if (value==-1) {
                System.out.println("");
                System.out.println("Sorry you lost the Game.");
                System.out.println("The Imposter number was "+number);
                operation=true;
            }
            else if (value==number) {
                System.out.println("");
                System.out.println("Congrats You won the Game");
                System.out.println("The Imposter number was "+number);
                operation=true;
            }
            else if (value<number && value!=-1) {
                System.out.println("");
                System.out.println("The imposter Number is Greater than inputed number.");
                System.out.println("Guess Again!! or enter -1 to Quit the game.");
                operation=false;
            }
            else if (value>number) {
                System.out.println("");
                System.out.println("The imposter Number is lesser than inputed number.");
                System.out.println("Guess Again!! or enter -1 to Quit the game.");
                operation=false;
            }
        } while (operation==false);
        input.close();
    }
}
