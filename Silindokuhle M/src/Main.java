

import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        String StudentNo; 
        String Name;
        String Surname;
        String Email;

        int Mark1;
        int Mark2;
        int AssignmentMark;
        int ExamMark;
        double DpMark;
        double FinalMark;

        StudentNo = JOptionPane.showInputDialog("Please enter Student Name");
        JOptionPane.showMessageDialog( null, StudentNo);
        Name = JOptionPane.showInputDialog("please enter Student name");
        JOptionPane.showMessageDialog( null, Name);
        Surname = JOptionPane.showInputDialog("Please enter Student surname");
        JOptionPane.showMessageDialog(null, Surname);
        Email = JOptionPane.showInputDialog("please enter Student email");
        JOptionPane.showMessageDialog(null, Email);

           Mark1 = Integer.parseInt(JOptionPane.showInputDialog("Please enter mark one:"));
           JOptionPane.showMessageDialog(null, Mark1);
           Mark2 = Integer.parseInt(JOptionPane.showInputDialog("Please enter mark two:"));
           JOptionPane.showMessageDialog(null, Mark2);
           AssignmentMark = Integer.parseInt(JOptionPane.showInputDialog("Please enter Student assignment mark:"));
           JOptionPane.showMessageDialog(null, AssignmentMark);
           ExamMark = Integer.parseInt(JOptionPane.showInputDialog("Please enter ExamMark:"));
           JOptionPane.showMessageDialog(null, AssignmentMark);

           DpMark = (Mark1 + Mark2 + AssignmentMark)/3;
           JOptionPane.showMessageDialog(null, "The Dp mark =" + DpMark);
           FinalMark = ((DpMark*0.4) + (ExamMark*0.6));
           JOptionPane.showMessageDialog(null, "The Final mark =" + FinalMark);








        }
    }
