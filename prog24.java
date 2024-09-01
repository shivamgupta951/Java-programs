public class prog24 {
        /*Program to transform the matrix into Upper trangular matrix.*/
        public static void main(String[] args) {
            int matrix[][]={{10,20,30,40},{50,60,70,80},{90,10,11,12},{13,14,15,16}};
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix.length; j++) {
                    if (j<i) {
                        matrix[i][j]=0;
                    }
                    else
                    {
                        continue;
                    }
                }
            }   
            System.out.println(" ");
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix.length; j++) {
                    if (matrix[i][j]==0) {
                        System.out.print(matrix[i][j]+"  ");    
                    }
                    else
                    {
                        System.out.print(matrix[i][j]+" ");
                    }
                }
                System.out.println(" ");
            }
            System.out.println(" ");
        }
    }
    