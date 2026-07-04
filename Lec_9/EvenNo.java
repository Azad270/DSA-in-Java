
import java.util.Scanner;
public class EvenNo {
    public static void print(int n){
        for( int i = 1; i <= n; i++){
            if(i % 2 == 0){
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        print(n);
    }
    
}
