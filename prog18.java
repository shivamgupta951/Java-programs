public class prog18 {
    public static void main(String[] args) {
        int matrix1[][]={{2,3,4},{5,6,7}};
        int matrix2[][]={{1,2,3},{4,5,4},{7,8,5}};
        int matrix3[][] = new int [3][3];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k <3; k++) {
                    matrix3[i][j]=matrix3[i][j]+(matrix1[i][k]*matrix2[k][j]);
                }
            }
        }
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix3[i][j]+" ");
            }
            System.out.println("");
        }
    }
}
