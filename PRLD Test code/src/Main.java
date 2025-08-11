import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int majorRadius;
        int minorRadius;
        double pi = 3.14;


        System.out.println("Please enter majorRadius");
        majorRadius = scanner.nextInt();
        System.out.println("Please enter minorRadius");
        minorRadius = scanner.nextInt();


        System.out.println("The area of an Ellipse is:" + calculateAreaOfEllipse(majorRadius,minorRadius));


        }

    public static double calculateAreaOfEllipse(int majorRadius, int minorRadius) {
        return 3.14 * majorRadius * minorRadius;

    }
}
