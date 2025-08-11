 import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String StudentNo;
        String Name;
        String Surname;
        String Email;
        short Mark1;
        short Mark2;
        short AssignmentMark;
        short ExamMark;


        System.out.println("Enter Student Number:");
        StudentNo = scanner.nextLine();
        System.out.println("Enter Name:");
        Name = scanner.nextLine();
        System.out.println("Enter Surname:");
        Surname = scanner.nextLine();
        System.out.println("Enter Email:");
        Email = scanner.nextLine();
        System.out.println("Enter Mak1:");
        Mark1 = scanner.nextShort();
        System.out.println("Enter Mak2:");
        Mark2 = scanner.nextShort();
        System.out.println("Enter AssignmentMark:");
        AssignmentMark = scanner.nextShort();
        System.out.println("Enter ExamMark:");
        ExamMark = scanner.nextShort();

        double DpMark = CalculateDpMark(Mark1 , Mark2,AssignmentMark);
        System.out.println("dpMark:" + DpMark);
        double finalMark = CalculateFinalMark(DpMark,ExamMark);
        System.out.println("Final Mark:" + finalMark);

        if (finalMark>=0 & finalMark<=46){System.out.println("you have failed");}
        else if (finalMark>=47 & finalMark<=49) {System.out.println("you have a supplementary pass");}
        else if (finalMark>=50 & finalMark<=74) {System.out.println("you have passed");}
        else if (finalMark>=75 & finalMark<=100) {System.out.println("you have passed with distinctions" +
                "");}
        else if (finalMark>=101) {System.out.println("you're way too smart to be in this class");}
    }


    public static double CalculateDpMark(short Mark1, short Mark2, short AssignmentMark) {
        return ((double) (Mark1 + Mark2 + AssignmentMark) / 3);

    }

    public static double CalculateFinalMark(double DpMark, short ExamMark) {
        return ((DpMark * 0.4) + (ExamMark * 0.6));

    }
}
























