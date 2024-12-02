import java.util.*;
public class prog58 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int task  = input.nextInt();
        input.nextLine();
        String values = input.nextLine();
        String id_test = "";
        int last_index=0;
        for (int i = 0; i <=values.length(); i++) {
            if (values.charAt(i)!=' ') {
                id_test=id_test+values.charAt(i);
            }
            else{
                last_index=i;
                break;
            }
        }
        int id = Integer.parseInt(id_test);
        String name_test = "";
        for (int i = last_index+1; i <=values.length(); i++) {
            if (values.charAt(i)!=' ') {
                name_test=name_test+values.charAt(i);
            }
            else{
                last_index=i;
                break;
            }
        }
        String name = name_test;
        String age_test = "";
        for (int i = last_index+1; i <=values.length(); i++) {
            if (values.charAt(i)!=' ') {
                age_test=age_test+values.charAt(i);
            }
            else{
                last_index=i;
                break;
            }
        }
        int age = Integer.parseInt(age_test);
        String major_test = "";
        for (int i = last_index+1; i <values.length(); i++) {
            major_test=major_test+values.charAt(i);
        }
        String major = major_test;
        System.out.print("Student added: ID: "+id+", Name: ");
        System.out.print(name+", Age: ");
        System.out.print(age+", Major: ");
        System.out.println(major);
    }
}
