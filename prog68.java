public class prog68 {
    public static void main(String args[])
    {
        int []array = {7,2,39,2,45,5,10};
        int i=0 , j=array.length-1;
        while(i<j)
        {
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
            i++;
            j--;
        }
        for(int ele : array)
        {
            System.out.print(ele+" ");
        }
    }
}
