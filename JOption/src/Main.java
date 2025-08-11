import javax.swing.*;

public class Main {
    public static void main(String[] args) {


        double area = 0;
        double radius;
        double pi = 3.14;

        JOptionPane.showMessageDialog(null, "Enter the radius of a circle");
        radius =Double.parseDouble(JOptionPane.showInputDialog(null));
        JOptionPane.showMessageDialog(null, "radius of the circle is:" + area);
        double Area = calculateArea(pi, radius);

    }

    public static double calculateArea(double pi, double radius) {
        return ((double) pi * radius * radius);
    }
}
