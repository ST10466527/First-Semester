import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        String Name;
        String Surname;
        String StudentNo;
        String Email;
        double Mark1, Mark2, AssignmentMark, ExamMark;

        JOptionPane.showMessageDialog(null, "Please enter Name");
        Name = JOptionPane.showInputDialog(null);
        JOptionPane.showMessageDialog(null, "Please enter Surname");
        Surname = JOptionPane.showInputDialog(null);
        JOptionPane.showMessageDialog(null, "Please enter StudentNo");
        StudentNo = JOptionPane.showInputDialog(null);
        JOptionPane.showMessageDialog(null, "Please enter Email");
        Email = JOptionPane.showInputDialog(null);
        Mark1 = Double.parseDouble(JOptionPane.showInputDialog("Enter Mark1"));
        JOptionPane.showMessageDialog(null, "Mark one");
        Mark2 = Double.parseDouble(JOptionPane.showInputDialog("Enter Mark2"));
        JOptionPane.showMessageDialog(null, "Mark two");
        AssignmentMark = Double.parseDouble(JOptionPane.showInputDialog("Enter AssignmentMark"));
        JOptionPane.showMessageDialog(null, "AssignmentMark");
        ExamMark = Double.parseDouble(JOptionPane.showInputDialog("Enter ExamMark"));
        JOptionPane.showMessageDialog(null, "ExamMark");

        double DpMark = calculateDpMark(Mark1, Mark2, AssignmentMark);
        JOptionPane.showMessageDialog(null, "DpMark is" + DpMark);
        double FinalMark = calculateFinalMark(DpMark, ExamMark);
        JOptionPane.showMessageDialog(null, "FinalMark is" + FinalMark);

        if (FinalMark <= 0 && FinalMark >= 46) {
            JOptionPane.showMessageDialog(null, "You failed");
        }else if (FinalMark <= 47 && FinalMark >=49) {
            JOptionPane.showMessageDialog(null, " Exam supp");
        }else if (FinalMark <= 50 && FinalMark >=74) {
            JOptionPane.showMessageDialog(null, " Pass");
        }else {
            JOptionPane.showMessageDialog(null, " Pass with distinction");


        }


    }

    public static double calculateDpMark(double mark1, double mark2, double assignmentMark) {
        return ((double) mark1 + mark2 + assignmentMark)/3;


}

    public static double calculateFinalMark(double DpMark,double ExamMark ) {
        return ((double) (DpMark*0.4)+(ExamMark*0.6));
    }}
