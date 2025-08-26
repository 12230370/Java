import java.util.Scanner;

public class pattern2 {
    public static void main(String[] args) {
        int n;
        System.out.println("Enter The Rows Of The Pattern");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = n; j >= i; j--) {
                System.out.print("*");
            }
            System.out.println("");
        }
        sc.close();
    }
}
