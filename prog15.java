public class prog15 {
    /*Binary sort algorithm before this sort the array using bubble sort using base and sub class.*/
    public static class bubble_sort
    {
        public int[] sort(int array[], int length)
        {
            for (int i = 0; i <length-1; i++) {
                for (int j = i+1; j <length; j++) {
                    if (array[j]<array[i]) {
                        int temp = array[i];
                        array[i] = array[j];
                        array[j] = temp;
                    }
                }
            }
            return array;   
        }
    }
    public static class binary_search extends bubble_sort {
        public int count=0;
        public int index=0;
        public boolean checkout(int array[],int imposter)
        {
            int num=0;
            boolean result=false;
            int start = 0;
            int end = array.length-1;
            while (start<=end) {
                int mid = (start+end)/2;
                num=num+1;
                if (array[mid]==imposter) {
                    result=true;
                    index=mid;
                    break;
                }
                else if (array[mid]>imposter) {
                    end=mid-1;
                }
                else if (array[mid]<imposter) {
                    start=mid+1;
                }
            }
            update_count(num);
            return result;
        }
        public void update_count(int number)
        {
            this.count=number;
        }
    }
    public static void main(String[] args) {
        int array1[] = {50,27,89,40,10,48,77};
        System.out.println("");
        binary_search operation = new binary_search();
        int array[] = operation.sort(array1,array1.length);
        System.out.println("Printing the sorted array below:-");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
        System.out.println(" ");
        System.out.println(" ");
        boolean result = operation.checkout(array,48);
        if (result==true) {
            System.out.println("Number is present in the array at "+operation.index);
            System.out.println("Count taken by Binary search : "+operation.count);
        }
        else {
            System.out.println("Number is not present in the array.");
            System.out.println("Count taken by Binary search : "+operation.count);
        }
    }
}
