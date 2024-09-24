public class prog39 {
    /* Program to sort the array using bubble sort. */
    public static void main(String[] args) {
        int []array = {50,30,20,70,80,90,60,10};
        System.out.println("");
        System.out.println("printing the array before sorting below:-");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
        for (int i = 0; i < array.length-1; i++) {
            for (int j = i+1; j < array.length; j++) {
                if (array[j]<array[i]) {
                    int temp = array[j];
                    array[j]=array[i];
                    array[i]=temp;
                }
            }
        }   
        System.out.println("");
        System.out.println("");
        System.out.println("printing the array after Bubble sort below:-");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
    }    
}
