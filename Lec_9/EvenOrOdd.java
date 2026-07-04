
import java.util.Scanner;
public class EvenOrOdd {
    /*public static void check(int n){
        if(n%2 == 0 ){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        check(n);

    } */

    public static int check(int n){
        if(n%2 == 0 ){
            return  1;
        }else{
            return 0;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = check(n);
        if(x==1){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
        
    }
    
}
