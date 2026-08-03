public class MatrixSum {
    public static void main(String[] args) {
        int [] [] matrix = {
            {1 ,2 ,3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int sum = 0;
        
        for(int row = 0; row < matrix.length; row++){
            for(int col = 0; col < matrix.length; col++){
                sum += matrix[row][col];
            }
        }

        System.out.println("Sum = " + sum);
    }
}