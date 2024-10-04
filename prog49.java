public class prog49 {
    /* Write your own quick and merge sort algo in 1 program and also calculate the number of swaps taken in both algorithims. */
    public static int partition(int []array1 , int low , int high)
    {
        int pivot = array1[high];
        int i = low-1;
        int x=low;
        while (x<=high) {
            if (array1[x]<pivot) {
                i++;
                int temp = array1[x];
                array1[x]=array1[i];
                array1[i]=temp;
            }
            x++;
        }
        i++;
        int temp = array1[high];
        array1[high]=array1[i];
        array1[i]=temp;
        return i;
    }
    public static void quicksort(int []array1 , int low , int high)
    {
        if (low>=high) {
            return;
        }
        int pivot=partition( array1, low, high);
        quicksort(array1, low, pivot-1);
        quicksort(array1, pivot+1, high);
    }
    public static void mergesort(int []array,int si , int ei)
    {
        if (si>=ei) {
            return;
        }
        int mid=si+(ei-si)/2;
        mergesort(array, si, mid);
        mergesort(array, mid+1, ei);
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
        int []array2={23,41,14,6,32,22,0};
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Printing the unsorted array below:-");
        for (int i = 0; i < array1.length; i++) {
            System.out.print(array1[i]+" ");
        }
        mergesort(array1, 0, array1.length-1);
        quicksort(array2, 0, array1.length-1);
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Printing the sorted array using Merge sort below:-");
        for (int i = 0; i < array1.length; i++) {
            System.out.print(array1[i]+" ");
        }
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Printing the sorted array using Quick sort below:-");
        for (int i = 0; i < array2.length; i++) {
            System.out.print(array2[i]+" ");
        }
    }
}
