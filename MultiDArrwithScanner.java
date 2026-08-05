import java.util.Scanner;

public class MultiDArrwithScanner {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int [][] matrix = new int [4][7];

        for(int row = 0;  row < matrix.length; row++){
            for(int col = 0;  col < matrix[row].length; col++){
                System.out.print("Enter value: ");
                matrix[row][col] = input.nextInt();
            }
        }

        System.out.println("\n Matrix: ");

        for(int row = 0; row < matrix.length; row++){
            for(int col = 0; col < matrix[row].length; col++){
                System.out.print(matrix[row][col] + "\t");
            }
            System.out.println();
        }
        input.close();
        
    }
	
}