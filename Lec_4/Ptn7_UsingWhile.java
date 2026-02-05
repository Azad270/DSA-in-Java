import java.util.Scanner;
public class Ptn7_UsingWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int star = n;
        int space  = 0;
        int i = 1;
       
        while(i <=n){
             int j = 1;
            while(j<=n){
            
            if( i==1 || j==1 || i==n || j==n){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
                j++;
            }
            
            System.out.println();
            i++;
            
        }
    }
    
}
