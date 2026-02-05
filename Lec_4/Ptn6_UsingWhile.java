import java.util.Scanner;
public class Ptn6_UsingWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int star = n;
        int space  = 0;
        int row = 1;

        while(row <=n){
            int i =1;
            //while(i <= 2 * space){
            while(i <=space){
                System.out.print("  ");
                i++;
            }
            int j = 1;
            while(j <= star){
                System.out.print("* ");
                j++;
            }
            System.out.println();
            space +=2;
            star --;
            row ++;
        }
    }
    
}
