public class prog49 {
    /* Write your own quick and merge sort algo in 1 program and also calculate the number of swaps taken in both algorithims. */
    public static void devide(int []array,int si , int ei)
    {
        if (si>=ei) {
            return;
        }
        int mid=si+(ei-si)/2;
        devide(array, si, mid);
        devide(array, mid+1, ei);
        conquer(array,si,mid,ei);
    }
    public static void conquer(int []array2 , int si , int mid , int ei)
    {
        int []merged = new int[ei-si+1];
        int index1=si;
        int index2=mid+1;
        int x=0;
        while (index1<=mid && index2<=ei) {
            if (array2[index1]<=array2[index2]) {
                merged[x++]=array2[index1++];
            }
            else if (array2[index1]>array2[index2]) {
                merged[x++]=array2[index2++];
            }
        }
        while (index1<=mid) {
            merged[x++]=array2[index1++];
        }
        while (index2<=ei) {
            merged[x++]=array2[index2++];
        }
        for(int i=0, j=si; i<merged.length; i++,j++){
            array2[j] = merged [i];
        }
    }
    public static void main(String[] args) {
        int []array1={23,41,14,6,32,22,0};
        devide(array1, 0, array1.length-1);
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Printing the sorted array using merge sort below:-");
        for (int i = 0; i < array1.length; i++) {
            System.out.print(array1[i]+" ");
        }
    }
}
