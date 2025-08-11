import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int SIZE = 3;
        String[] items = {"Pencil", "Rubber", "Paintbrush"};
        String fountIt, item, price = "";
        int[] prices = {3, 5, 10};
        int sub = 0;

        System.out.println("Enter items to search for(Pencil, Rubber, Paintbrush");
        item = scanner.nextLine();

         fountIt = "N";
        while (sub < SIZE)
        {
            if (item.equals(items[sub])) {
                fountIt = "Y";
                price = String.valueOf((prices[sub]));
            }
            sub++;
        }
        if (fountIt.equals("Y"))
        {
            System.out.println("the price is:" + price);
        }
        else
        {
            System.out.println("item not found");


        }
    }
}
