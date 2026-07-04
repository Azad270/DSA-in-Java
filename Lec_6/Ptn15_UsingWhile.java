
import java.util.Scanner;
public class Ptn15_UsingWhile{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int space = n-1;
    int star = 1;
    int row = 1;
        while(row <= (2*n) - 1){
            int i = 1;
            while(i <= space){
                System.out.print("  ");
                i++;
            }

            int k = 1;
            while(k <= star){
                System.out.print("* ");
                k++;
            }
            if(row < n){
                star ++;
                space --;
            }else{
                star --;
                space ++; 
            }

            row ++;
            System.out.println();
        }
    }   

}