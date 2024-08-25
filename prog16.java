public class prog16 {
    public static void main(String[] args) {
        int matrix1[][]={{1,1,1},{2,2,2},{3,3,3}};
        int matrix2[][]={{1,1,1},{2,2,2},{3,3,3}};
        int matrix3[][] = new int [3][3];
        for (int i = 0; i < matrix2.length; i++) {
            for (int j = 0; j < matrix2.length; j++) {
                matrix3[i][j]=matrix1[i][j] + matrix2[i][j];
            }
        }
        for (int i = 0; i < matrix2.length; i++) {
            for (int j = 0; j < matrix2.length; j++) {
               System.out.print(matrix3[i][j]+" ");
            }
            System.out.println();
        }
    }
}
