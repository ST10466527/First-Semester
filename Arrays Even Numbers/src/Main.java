import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[10];

        int i;
        for (i = 0; i <= numbers.length - 1; i++) {
            System.out.println("Enter numbers");
            numbers[i] = scanner.nextInt();
        }

        System.out.print("Display even numbers");
        for (i = 0; i <= numbers.length - 1; i++) {
            if (numbers[i] % 2 == 0) ;
            {
                System.out.println("even numbers are:" + numbers[i]);


            }

        }
    }
}
