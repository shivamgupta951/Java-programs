public class prog75 {
    public static void main(String args[])
    {
        /* continuos largest subarray sum */
        int[] array = {2,4,6,-2,4,6,-4,6,-10};
        int sum=0;
        int max_sum = Integer.MIN_VALUE;
        for (int i=0 ; i<array.length; i++)
        {
            sum=sum+array[i];
            if (sum>max_sum) {
                max_sum=sum;
            }
            if (sum<0) {
                sum=0;
            }
        }
        System.out.println(max_sum);
    }
}
