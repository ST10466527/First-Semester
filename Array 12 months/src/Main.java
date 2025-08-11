import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int months;
        int size = 12;
        String[] Months ={"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};


        for (months = 0; months < size; months++) {
            System.out.println(Months[months]);

        }
    }
}