public class ModifyElement {
    public static void main(String[] args) {
        int [] [] matrix = {
            {1 ,2 ,3},
            {4, 5, 6},
            {7, 8, 9}
        };

        matrix [1][2] = 20;
        matrix [2][0] = 12;

        System.out.println(matrix[1][2]);

        for (int row = 0; row < matrix.length; row++){
            for (int col = 0; col < matrix.length; col++){
                System.out.print(matrix[row][col] + "\t");
            }
            System.out.println();
        }
        
        // System.out.print(matrix + "\t");
        // System.out.println(matrix[2][1]);
    }
}