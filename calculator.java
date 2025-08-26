import java.util.Scanner;

public class calculator {
    public static void main(String args[]) {
        float a, b, c;
        int ch;
        {
            System.out.println("Enter two number");
            Scanner s = new Scanner(System.in);
            a = s.nextFloat();
            b = s.nextFloat();
            System.out.println("1.Addition");
            System.out.println("2.Substraction");
            System.out.println("3.Multiplication");
            System.out.println("4.Division");
            System.out.println("Enter the choice to perform task:  ");
            ch = s.nextInt();
            switch (ch) {
                case 1:
                    c = a + b;
                    System.out.println("The addition is: " + c);
                    break;
                case 2:
                    c = a - b;
                    System.out.println("The substaction is: " + c);
                    break;
                case 3:
                    c = a * b;
                    System.out.println("The multiplication is: " + c);
                    break;
                case 4:
                    c = a / b;
                    System.out.println("The divison is: " + c);
                    break;
                default:
                    System.out.println("Enter the correct choice: ");
            }

        }
    }
}