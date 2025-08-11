import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double radius;
        double area;
        double pi=3.14;

        System.out.println("Please enter radius of the circle");
        radius = scanner.nextDouble();
        area = Calculatearea(radius, pi);
        System.out.println("Please enter area of the circle" + area);



        }

    public static double Calculatearea(double radius, double pi) {
        return (pi+(radius*radius));
    }
}
