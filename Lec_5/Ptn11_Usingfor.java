import java.util.Scanner;

public class Ptn11_Usingfor{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for( int row = 1; row <= n; row++){
            for(int j = 1; j <= n - row; j++){
                System.out.print("  ");
            } 
            for(int i = 1; i <= 2*row - 1; i++){
                if(i%2==1){
                    System.out.print("* ");
                }else{
                    System.out.print("! ");
                }                
            }

            System.out.println();
        }
    }
}