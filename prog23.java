public class prog23 {
    /*Program to  transform the matrix to diagonal matrix.*/
    public static void main(String[] args) {
        int matrix[][] = {{1,2,3},{4,5,6},{7,8,9}};
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                if (i==j) {
                    continue;
                }
                else
                {
                    matrix[i][j]=0;
                }
            }
        }
        System.out.println(" ");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println(" ");
        }
        System.out.println(" ");
    }
}
