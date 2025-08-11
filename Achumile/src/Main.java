import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int num;
        int total = 0;

        while (total < 100) {
            System.out.println("Please enter number");
            num = scanner.nextInt();
            total = total+ num;
            System.out.println("total:" + total);
        }
        System.out.println("You have reached 100:" + total);


        }

    }