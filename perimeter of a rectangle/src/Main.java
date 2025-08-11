import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int length;
        int width;
        int perimeter;

        System.out.println("please enter length of a rectangle");
        length = scanner.nextInt();
        System.out.println("please enter width of a rectangle");
        width = scanner.nextInt();

        CalculatePerimeter(length, width);
        System.out.printin("The perimeter of a rectangle is:" + perimeter);

    }

     static void CalculatePerimeter(int length, int width) {


    }
}

