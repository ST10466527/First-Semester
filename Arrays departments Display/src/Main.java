import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int deps;
        int size = 5;

        String[] Deps = new String[5];

        for (int i = 0; i <= size - 1; i++) {
            System.out.println("please enter departments");
            Deps[i] = scanner.nextLine();

            System.out.println("deps are:" + Arrays.toString(Deps));


        }
    }
}

