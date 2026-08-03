import java.util.Scanner;

public class OneDArrwithScanner{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];

        int i;
        for(i = 0; i < numbers.length; i++){
            System.out.print("Enter number: ");
            numbers[i] = input.nextInt();
        }

        System.out.println("\n Numbers entered: ");
        for(i = 0; i < numbers.length; i++){
            System.out.println(numbers[i]);
        }
        input.close();
    }
}