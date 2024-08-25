public class prog19 {
    public static void main(String[] args) {
        int matrix1[][]= {{1,2},{3,4}};
        int matrix2[][]= {{1,2},{3,4}};
        boolean statement = true;
        for (int i = 0; i < matrix2.length; i++) {
            for (int j = 0; j < matrix2.length; j++) {
                if(matrix1[i][j]==matrix2[i][j])
                {
                    continue;
                }
                else
                {
                    statement=false;
                }
            }
        }
        if(statement==true)
        {
            System.out.println("Arrays are equal.");
        }
        else
        {
            System.out.println("Arrays are not equal.");
        }
    }
}
