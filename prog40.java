public class prog40 {
    /* Program to sort the array using selection sort. */
    public static void main(String[] args) {
        int []array = {50,30,20,70,80,90,60,10};
        System.out.println("");
        System.out.println("printing the array before sorting below:-");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
        for (int i = 0; i < array.length; i++) {
            int min_index=i;
            for (int j = i+1; j < array.length; j++) {
                if (array[j]<array[min_index]) {
                    min_index=j;
                }
            }
            int temp = array[i];
            array[i]=array[min_index];
            array[min_index]=temp;
        }
        System.out.println("");
        System.out.println("");
        System.out.println("printing the array after Selection sort below:-");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
    }
}
