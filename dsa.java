public class dsa{
    public static void main(String[] args) {
        int [][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        matrix[2][2] = 3;
        for(int row = 0; row < matrix.length; row++){
            for(int col = 0; col < matrix.length; row++){
                System.out.print(matrix[row][col]);
            }
            
        }

        System.out.println();
        
    }
}