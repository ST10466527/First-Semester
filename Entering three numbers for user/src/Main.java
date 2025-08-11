import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int value1;
        int value2;
        int value3;
        int temp;

        System.out.println("please enter value1");
        value1 = scanner.nextInt();
        System.out.println("please enter value2");
        value2 = scanner.nextInt();
        System.out.println("please enter value3");
        value3 = scanner.nextInt();

        if (value1 > value2) {
            temp = value1;
        } else {
            temp = value2;
        }
        if (temp > value3) {

            System.out.println("The greater value is;" + temp);
        } else {
            System.out.println("The greater value is;" + value3);


        }
    }
}
