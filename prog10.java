public class prog10 {
    public static void main(String[] args) {
        int[][] matrix1={{1,1,1},{2,2,2},{3,3,3}};
        int[][] matrix2={{1,1,1},{2,2,2},{3,3,3}};
        int[][] matrix3= new int[3][3];
        for (int i = 0; i < matrix3.length; i++) {
            for (int j = 0; j < matrix3.length; j++) {
                matrix3[i][j]=matrix1[i][j]+matrix2[i][j];
            }
        }
        System.out.println("Printing the sum of two matrix below:-");
        System.out.println(" ");
        for (int i = 0; i < matrix3.length; i++) {
            for (int j = 0; j < matrix3.length; j++) {
                if (i==1 && j==2) {
                    System.out.print(matrix1[i][j]+"  +  ");    
                }  
                else   
                {  
                    System.out.print(matrix1[i][j]+"     ");
                }  
            }  
            for (int j = 0; j < matrix3.length; j++) {  
                if (i==1 && j==2) {  
                    System.out.print(matrix2[i][j]+"  =  ");    
                }  
                else   
                {  
                    System.out.print(matrix2[i][j]+"     ");
                }  
            }  
            for (int j = 0; j < matrix3.length; j++) {  
                if (i==1 && j==2) {  
                    System.out.print(matrix3[i][j]+"     ");    
                }  
                else   
                {  
                    System.out.print(matrix3[i][j]+"     ");
                }
            }
            System.out.println(" ");
        }
    }
}
