import java.util.Scanner;

public class Ptn9_Usingfor{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for( int row = 1; row <= n; row++){
            for(int j = 1; j <= row - 1; j++){
                System.out.print("  ");
            } 
            for(int i = 1; i <= 2*(n-row) + 1; i++){
                System.out.print("* ");                
            }

            System.out.println();
        }
    }
}