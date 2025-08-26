import java.util.Scanner;

public class pattern4 {
    public static void main(String[] args) {
        int n;
        System.out.println("Enter The Rows Of The Pattern");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 2; j <= i; j++) {
                System.out.print(" ");
            }
            for(int k=4;k>=i;k--){
                System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}
