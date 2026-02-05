import java.util.Scanner;

public class Ptn6_Usingfor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {

            // spaces
            for (int i = 1; i <= 2*row; i++) {
                System.out.print("  ");
            }

            // stars
            for (int j = 1; j <= n - row; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
