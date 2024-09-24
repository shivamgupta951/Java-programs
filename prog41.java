import java.util.*;
public class prog41 {
    /* Guvi program */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int []array = new int [2];
        int count=0;
        int i=0;
        while(count!=2)
        {
            int value = scanner.nextInt();
            if(value==-1)
            {
                count=count+1;
            }
            else
            {
                array[i]=value;
                i=i+1;
            }
        }
        boolean leap_year = false;
        if (array[1]%4==0) {
            if (array[1]%100==0) {
                if (array[1]%400==0) {
                    leap_year=true;
                }
                else
                {
                    leap_year=false;
                }
            }
            else
            {
                leap_year=true;
            }
        }
        else
        {
            leap_year=false;
        }
        if (array[0]==1) {
            System.out.println("31");
        }
        else if (array[0]==2) {
            if (leap_year==true) {
                System.out.println("29");
            }
            else
            {
                System.out.println("28");
            }
        }
        else if (array[0]==3) {
            System.out.println("31");
        }
        else if (array[0]==4) {
            System.out.println("30");
        }
        else if (array[0]==5) {
            System.out.println("31");
        }
        else if (array[0]==6) {
            System.out.println("30");
        }
        else if (array[0]==7) {
            System.out.println("31");
        }
        else if (array[0]==8) {
            System.out.println("31");
        }
        else if (array[0]==9) {
            System.out.println("30");
        }
        else if (array[0]==10) {
            System.out.println("31");
        }
        else if (array[0]==11) {
            System.out.println("30");
        }
        else if (array[0]==12) {
            System.out.println("31");
        }
        scanner.close();
    }
}
