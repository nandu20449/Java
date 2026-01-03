import java.util.Scanner;
public class PerimeterOfRectangle{
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
            System.out.println("enter the length of the rectangle");
            double length = sc.nextDouble();
            System.out.println("enter the width of the rectangle");
            double width = sc.nextDouble();
            double perimeter = 2 * ( length + width);
            System.out.println("perimeter"+perimeter);
        }
    }

