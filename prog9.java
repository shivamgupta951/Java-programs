public class prog9 {
    public static void main(String[] args) {
        int [][]number = new int[2][2];
        number[0][0]=1;
        number[0][1]=1;
        number[1][0]=1;
        number[1][1]=1;
        for (int i = 0; i < number.length; i++) {
            for (int j = 0; j < number.length; j++) 
            {
                System.out.print(number[i][j]+" ");
            }
            System.out.println();
        }
    }
}
