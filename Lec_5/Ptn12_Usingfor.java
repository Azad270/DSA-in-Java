import java.util.Scanner;

public class Ptn12_Usingfor {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        

        for(int row = 1; row <= n; row++){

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
