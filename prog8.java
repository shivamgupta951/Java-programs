public class prog8 {
    public static void main(String[] args) 
    {
        int marks[][]= {{10,20,50},{20,40,70},{12,60,40}};
        System.out.println("Marks in the 2-D array:-");
        for(int i=0;i<marks.length;i++)
        {
            for(int j=0;j<marks.length;j++)
            {
                System.out.print(marks[i][j]+" ");
            }
            System.out.println();
        }
    }
}