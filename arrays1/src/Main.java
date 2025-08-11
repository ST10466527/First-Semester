import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int dep;
        int size = 5;
        String[] Deps ={"Accounting", "Personnel", "Technical", "Customer Services", "Marketing"};


        for (dep = 0; dep < size; dep++) {
            System.out.println(Deps[dep]);

        }
    }
}