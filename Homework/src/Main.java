import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] Students = new int[10];

        for (int i = 0; i <= Students.length-1; i++) {
           for (int i = 0; i <= Students.length-1; i++) {
            System.out.println("Please enter marks for 10 students");
            Students[i] = scanner.nextInt();
        }
            System.out.println("The mark is: " + Arrays.toString(Students));



        }
    }
