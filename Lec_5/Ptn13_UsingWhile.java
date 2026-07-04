import java.util.Scanner;

public class Ptn13_UsingWhile {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int space = 0 ;
        int star = n;
        int row = 1;

        while(row <= n){
            int i = 1;
            while(i <= star){
                System.out.print("* ");
                i++;
            }
            int j = 1;
            while( j <= space){
                System.out.print("  ");
                j++;
            }
             if( row == n){
                space--;
            }
            int k = 1;
            while( k <= star){
                System.out.print("* ");
                k++;
            }

            System.out.println();
            star --;
            space += 2;
            row ++;

        }
    }
}