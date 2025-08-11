import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] numbers = new int[3][3];
        for (int i = 0; i <= numbers.length; i++) {
            System.out.println("Please enter numbers");
            numbers[i][i] = scanner.nextInt();
        }
        System.out.println("please enter 9 numbers");
        for (int i = 0; i <= numbers.length; i++) {
            if (numbers[i][i] %2 ==0 );
            System.out.println("9 numbers are:" + numbers[i]);




        }
    }
}
