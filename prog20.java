public class prog20 {
    public static void main(String[] args) {
        int matrix1[][] = {{1,2,3},{4,5,6},{7,8,9}};
        int matrix2[][] = new int[3][3];
        System.out.println();
        for (int i = 0; i < matrix2.length; i++) {
            for (int j = 0; j < matrix2.length; j++) {
                System.out.print(matrix1[i][j]+" ");
            }
            System.out.println("");
        }
        for (int i = 0; i < matrix2.length; i++) {
            for (int j = 0; j < matrix2.length; j++) {
                matrix2[i][j]=matrix1[j][i];
            }
        }
        System.out.println();
        System.out.println("Printing the transpose of matrix below-");
        System.out.println();
        for (int i = 0; i < matrix2.length; i++) {
            for (int j = 0; j < matrix2.length; j++) {
                System.out.print(matrix2[i][j]+" ");
            }
            System.out.println(" ");
        }
        System.out.println();
    }
}
