import java.util.Scanner;

public class Ptn13_Usingfor {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int row = n; row >= 1; row--){

            // left stars
            for(int i = 1; i <= row; i++){
                System.out.print("* ");
            }

            // spaces (correct)
            for(int j = 1; j <= 2*(n - row); j++){
                System.out.print("  ");
            }

            // right stars
            for(int k = 1; k <= row; k++){
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
