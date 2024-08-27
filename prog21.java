public class prog21 {
    /*Program to find determinant of 3x3 matrix. */
    public static int determinant(int[][] matrix2)
    {
        int det=0;
        det = (matrix2[0][0] * ((matrix2[1][1] * matrix2[2][2]) - (matrix2[2][1] * matrix2[1][2]))) - (matrix2[0][1] * ((matrix2[1][0] * matrix2[2][2]) - (matrix2[2][0] * matrix2[1][2]))) + (matrix2[0][2] * ((matrix2[1][0] * matrix2[2][1]) - (matrix2[2][0] * matrix2[1][1])));
        return det;
    }
    public static void main(String[] args) {
        int matrix[][]={{1,2,3},{0,5,5},{0,0,9}};
        int determinant;
        determinant=determinant(matrix);
        System.out.print("The determinant of matrix : "+determinant);
    }
}
