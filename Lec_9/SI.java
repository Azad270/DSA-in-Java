
import java.util.Scanner;
public class SI {
    public static void interest(int p, int r, int t){
        int s1 = (p*r*t)/100;
        System.out.println(s1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        int r = sc.nextInt();
        int t = sc.nextInt();

        interest(p,r,t);
    }
    
}
